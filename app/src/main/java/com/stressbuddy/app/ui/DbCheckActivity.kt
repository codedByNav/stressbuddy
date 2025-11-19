package com.stressbuddy.app.ui

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import com.stressbuddy.app.data.model.User
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.stressbuddy.app.data.dao.UserDao
import android.util.Log

@AndroidEntryPoint
class DbCheckActivity : ComponentActivity() {

    @Inject lateinit var userDao: UserDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this)
        tv.text = "DB check running..."
        setContentView(tv)

        lifecycleScope.launch {
            try {
                val id = userDao.insert(User(name = "DebugUser", email = "debug@local"))
                val u = userDao.getUser(id)
                val line = "Inserted id=$id email=${u?.email}"
                Log.i("DBCHECK", line)
                tv.text = line
            } catch (e: Exception) {
                Log.e("DBCHECK", "DB check failed", e)
                tv.text = "DB check failed: ${e.message}"
            }
        }
    }
}
