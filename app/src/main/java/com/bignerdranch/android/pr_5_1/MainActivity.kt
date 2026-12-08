package com.bignerdranch.android.pr_5_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.bignerdranch.android.pr_5_1.ui.navigation.NavGraph
import com.bignerdranch.android.pr_5_1.ui.theme.Pr_5_1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Состояние темы: false - светлая, true - тёмная
            var isDark by remember { mutableStateOf(false) }

            Pr_5_1Theme(darkTheme = isDark) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavGraph(
                        isDark = isDark,
                        onThemeChange = { isDark = !isDark }
                    )
                }
            }
        }
    }
}
