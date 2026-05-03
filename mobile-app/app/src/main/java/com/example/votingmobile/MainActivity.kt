package com.example.votingmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import com.example.votingmobile.data.storage.SessionStorage
import com.example.votingmobile.navigation.AppNavHost
import com.example.votingmobile.ui.theme.VotingMobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val container = remember {
                AppContainer(
                    sessionStorage = SessionStorage(applicationContext)
                )
            }

            VotingMobileTheme {
                AppNavHost(container = container)
            }
        }
    }
}
