package com.stressbuddy.app.data

import com.stressbuddy.app.data.local.dao.MinuteLedgerDao
import com.stressbuddy.app.data.local.dao.ReferralDao
import com.stressbuddy.app.data.local.dao.SessionDao
import com.stressbuddy.app.data.local.dao.UserDao
import com.stressbuddy.app.data.local.entity.MinuteLedgerEntity
import com.stressbuddy.app.data.local.entity.ReferralRewardEntity
import com.stressbuddy.app.data.local.entity.SessionEntryEntity
import com.stressbuddy.app.data.local.entity.UserEntity
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@Singleton
class StressBuddyRepositoryImpl @Inject constructor(
    private val userDao: UserDao,
    private val minuteLedgerDao: MinuteLedgerDao,
    private val sessionDao: SessionDao,
    private val referralDao: ReferralDao
) : StressBuddyRepository {

    private val scope = CoroutineScope(Dispatchers.IO)

    init {
        scope.launch { refreshSeedData() }
    }

    override suspend fun authenticate(identifier: String, password: String): Boolean {
        val user = userDao.findByIdentifier(identifier)
        return if (user == null) {
            val newUser = UserEntity(
                email = identifier.takeIf { it.contains("@") },
                phone = identifier.takeIf { !it.contains("@") },
                password = password
            )
            userDao.insert(newUser)
            true
        } else {
            user.password == password
        }
    }

    override fun observeLedger(): Flow<MinuteLedgerEntity?> = minuteLedgerDao.observeLedger()

    override fun observeSessions(): Flow<List<SessionEntryEntity>> = sessionDao.observeSessions()

    override fun observeReferralRewards(): Flow<List<ReferralRewardEntity>> = referralDao.observeRewards()

    override suspend fun addSession(transcript: String, reflection: String, mood: String, minutesSpent: Int) {
        sessionDao.insertSession(
            SessionEntryEntity(
                transcript = transcript,
                reflection = reflection,
                moodTag = mood,
                minutesSpent = minutesSpent
            )
        )
    }

    override suspend fun updateLedgerConsumption(minutesSpent: Int) {
        val existing = minuteLedgerDao.getLedger() ?: DEFAULT_LEDGER
        val updatedPaid = (existing.paidMinutes - minutesSpent).coerceAtLeast(0)
        val updatedTrial = if (existing.trialMinutesRemaining > 0) {
            (existing.trialMinutesRemaining - minutesSpent).coerceAtLeast(0)
        } else existing.trialMinutesRemaining
        minuteLedgerDao.insertLedger(
            existing.copy(
                paidMinutes = updatedPaid,
                trialMinutesRemaining = updatedTrial,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    override suspend fun grantReferralMinutes(minutes: Int, code: String) {
        val existing = minuteLedgerDao.getLedger() ?: DEFAULT_LEDGER
        minuteLedgerDao.insertLedger(
            existing.copy(
                referralMinutes = existing.referralMinutes + minutes,
                updatedAt = System.currentTimeMillis()
            )
        )
        referralDao.insertReward(
            ReferralRewardEntity(
                code = code,
                minutesAwarded = minutes,
                redeemed = true
            )
        )
    }

    override suspend fun refreshSeedData() {
        if (userDao.countUsers() == 0) {
            userDao.insert(
                UserEntity(
                    email = "demo@stressbuddy.app",
                    password = "demo123"
                )
            )
        }

        if (minuteLedgerDao.getLedger() == null) {
            minuteLedgerDao.insertLedger(DEFAULT_LEDGER)
        }

        if (sessionDao.observeSessions().first().isEmpty()) {
            sessionDao.insertSession(
                SessionEntryEntity(
                    transcript = "Long day, juggling design reviews and finance decks.",
                    reflection = "You sounded overloaded. Try closing the day with a 2-task focus list.",
                    moodTag = "Overloaded",
                    minutesSpent = 3
                )
            )
            sessionDao.insertSession(
                SessionEntryEntity(
                    transcript = "Excited about the product launch pitch tomorrow!",
                    reflection = "Energy is high. Use that momentum to script your opener.",
                    moodTag = "Motivated",
                    minutesSpent = 2
                )
            )
        }
    }

    override fun getMinutePlans(): List<MinutePlan> = listOf(
        MinutePlan(
            id = "sample",
            label = "Intro Sample",
            minutes = 1,
            priceInInr = 0,
            type = PlanType.SAMPLE,
            description = "1 minute free taste. No login required."
        ),
        MinutePlan(
            id = "starter",
            label = "Starter Vent",
            minutes = 5,
            priceInInr = 25,
            type = PlanType.ONE_TIME,
            description = "One-time only. Perfect for a quick unload."
        ),
        MinutePlan(
            id = "deep",
            label = "Deep Breath",
            minutes = 10,
            priceInInr = 45,
            type = PlanType.ONE_TIME,
            description = "Double the runway, still light on the wallet."
        ),
        MinutePlan(
            id = "unpack",
            label = "Unpack Day",
            minutes = 20,
            priceInInr = 80,
            type = PlanType.ONE_TIME,
            description = "Break the heavy day into clarity."
        ),
        MinutePlan(
            id = "clarity",
            label = "Monthly Clarity",
            minutes = 100,
            priceInInr = 299,
            type = PlanType.SUBSCRIPTION,
            description = "Auto-renewing plan with best per-minute value."
        )
    )

    companion object {
        private val DEFAULT_LEDGER = MinuteLedgerEntity(
            trialMinutesRemaining = 1,
            paidMinutes = 20,
            referralMinutes = 4,
            subscriptionTier = null
        )
    }
}


