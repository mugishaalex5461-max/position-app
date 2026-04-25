package com.chahiseed.schoolmanager.data

data class SchoolModule(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: String,
    val color: Long,
    val detail: String
)

data class StudentRecord(
    val name: String,
    val className: String,
    val status: String
)

data class Announcement(
    val title: String,
    val message: String,
    val timeLabel: String
)

data class StatCard(
    val label: String,
    val value: String,
    val accent: Long
)
