package com.example.task11.domain

interface AppsRepository {
    suspend fun getApps(): List<AppInfo>
}
