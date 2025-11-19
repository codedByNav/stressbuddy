package com.stressbuddy.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.stressbuddy.app.data.MinutePlan
import com.stressbuddy.app.data.PlanType
import com.stressbuddy.app.ui.viewmodel.ArchiveViewModel
import com.stressbuddy.app.ui.viewmodel.ReferralViewModel
import com.stressbuddy.app.ui.viewmodel.WalletViewModel

@Composable
fun WalletScreen(
    onBack: () -> Unit,
    onOpenReferral: () -> Unit,
    viewModel: WalletViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Surface {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Minutes & Plans",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            state.ledger?.let { ledger ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Trial: ${ledger.trialMinutesRemaining} min")
                        Text("Paid: ${ledger.paidMinutes} min")
                        Text("Referral: ${ledger.referralMinutes} min")
                        Text("Total: ${ledger.totalMinutes} minutes ready")
                    }
                }
            }
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(state.plans) { plan ->
                    PlanCard(plan = plan)
                }
            }
            Button(onClick = onOpenReferral, modifier = Modifier.fillMaxWidth()) {
                Text("Referral minutes")
            }
            Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Back") }
        }
    }
}

@Composable
private fun PlanCard(plan: MinutePlan) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(plan.label, style = MaterialTheme.typography.titleMedium)
            Text("${plan.minutes} minutes • ₹${plan.priceInInr}", fontWeight = FontWeight.SemiBold)
            Text(plan.description, color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (plan.type == PlanType.SUBSCRIPTION) {
                Text(
                    "Best value — auto renews monthly",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}

@Composable
fun ReferralScreen(
    onBack: () -> Unit,
    viewModel: ReferralViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Surface {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Referral minutes", style = MaterialTheme.typography.titleLarge)
            Text("Share the code below. When a friend activates their intro minute you earn +2 min (capped at 10 per day).")
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Your invite code")
                    Text(
                        state.inviteCode,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Text("Recent rewards", style = MaterialTheme.typography.titleMedium)
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.rewards) { reward ->
                    Card {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(reward.code)
                            Text("+${reward.minutesAwarded} min")
                        }
                    }
                }
            }
            Button(onClick = onBack) { Text("Back") }
        }
    }
}

@Composable
fun ArchiveScreen(
    onBack: () -> Unit,
    viewModel: ArchiveViewModel = hiltViewModel()
) {
    val entries by viewModel.entries.collectAsStateWithLifecycle()
    Surface {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Archive", style = MaterialTheme.typography.titleLarge)
            if (entries.isEmpty()) {
                Text("Your reflections will appear here. Everything stays offline.")
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(entries) { entry ->
                        Card {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(entry.moodTag, fontWeight = FontWeight.SemiBold)
                                Text(entry.transcript)
                                Text(
                                    entry.reflection,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
            Button(onClick = onBack) { Text("Back") }
        }
    }
}

@Composable
fun PrivacyScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Privacy & Security")
        Text("Your email/phone and password are stored securely on this device.")
        Text("We do not show your identity while you talk. Sessions are linked only to your local account.")
        Text("When you export or delete data, we respect that choice.")
        Button(onClick = onBack) { Text("Back") }
    }
}


