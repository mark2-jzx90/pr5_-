package com.bignerdranch.android.pr_5_1.data

// Модель одной специальности
data class Specialty(
    val id: Int,
    val name: String,
    val description: String,
    val exams: String,
    val score: Int,
    val qualification: String
)

// Список специальностей для приложения
val specialties = listOf(
    Specialty(
        id = 1,
        name = "Информационные системы и программирование",
        description = "Создание и сопровождение программ, работа с базами данных и сайтами.",
        exams = "Русский язык, Математика, Информатика",
        score = 190,
        qualification = "Программист"
    ),
    Specialty(
        id = 2,
        name = "Разработка веб и мультимедийных приложений",
        description = "Разработка сайтов, веб-сервисов и мультимедийных приложений.",
        exams = "Русский язык, Математика, Информатика",
        score = 175,
        qualification = "Веб-разработчик"
    ),
    Specialty(
        id = 3,
        name = "Сетевое и системное администрирование",
        description = "Настройка компьютеров, серверов и локальных сетей.",
        exams = "Русский язык, Математика, Физика",
        score = 165,
        qualification = "Системный администратор"
    ),
    Specialty(
        id = 4,
        name = "Информационная безопасность",
        description = "Защита данных и компьютерных систем от взлома и утечек.",
        exams = "Русский язык, Математика, Информатика",
        score = 200,
        qualification = "Специалист по информационной безопасности"
    ),
    Specialty(
        id = 5,
        name = "Дизайн (по отраслям)",
        description = "Создание графики, интерфейсов и рекламных материалов.",
        exams = "Русский язык, Литература, Творческое испытание",
        score = 170,
        qualification = "Дизайнер"
    )
)
