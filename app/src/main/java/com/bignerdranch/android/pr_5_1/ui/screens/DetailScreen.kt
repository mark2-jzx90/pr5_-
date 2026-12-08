package com.bignerdranch.android.pr_5_1.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bignerdranch.android.pr_5_1.data.Specialty
import com.bignerdranch.android.pr_5_1.data.specialties
import com.bignerdranch.android.pr_5_1.ui.theme.Pr_5_1Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    specialtyId: Int,
    onBack: () -> Unit
) {
    // Находим специальность по id
    val specialty = specialties.find { it.id == specialtyId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Подробнее") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            if (specialty == null) {
                Text(text = "Специальность не найдена")
            } else {
                SpecialtyInfo(specialty)
            }
        }
    }
}

@Composable
private fun SpecialtyInfo(specialty: Specialty) {
    Text(
        text = specialty.name,
        style = MaterialTheme.typography.headlineSmall
    )

    Spacer(modifier = Modifier.height(16.dp))

    InfoCard(title = "Описание", text = specialty.description)
    Spacer(modifier = Modifier.height(8.dp))
    InfoCard(title = "Экзамены (ЕГЭ)", text = specialty.exams)
    Spacer(modifier = Modifier.height(8.dp))
    InfoCard(title = "Проходной балл", text = specialty.score.toString())
    Spacer(modifier = Modifier.height(8.dp))
    InfoCard(title = "Квалификация", text = specialty.qualification)
}

@Composable
private fun InfoCard(title: String, text: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Preview(showBackground = true, name = "Карточка специальности")
@Composable
fun DetailScreenPreview() {
    Pr_5_1Theme {
        DetailScreen(specialtyId = 1, onBack = {})
    }
}
