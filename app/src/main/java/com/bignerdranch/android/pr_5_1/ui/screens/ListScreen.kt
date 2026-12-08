package com.bignerdranch.android.pr_5_1.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bignerdranch.android.pr_5_1.data.specialties
import com.bignerdranch.android.pr_5_1.ui.theme.Pr_5_1Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    isDark: Boolean,
    onThemeChange: () -> Unit,
    onSpecialtyClick: (Int) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Специальности") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            BottomAppBar {
                Text("Тёмная тема")
                Spacer(modifier = Modifier.weight(1f))
                Switch(
                    checked = isDark,
                    onCheckedChange = { onThemeChange() }
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(items = specialties, key = { it.id }) { specialty ->
                Card(
                    onClick = { onSpecialtyClick(specialty.id) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = specialty.name,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = specialty.qualification,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Список специальностей")
@Composable
fun ListScreenPreview() {
    Pr_5_1Theme {
        ListScreen(
            isDark = false,
            onThemeChange = {},
            onSpecialtyClick = {}
        )
    }
}
