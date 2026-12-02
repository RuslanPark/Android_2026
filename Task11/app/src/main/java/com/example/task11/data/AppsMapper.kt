package com.example.task11.data

import com.example.task11.data.remote.dto.AppDto
import com.example.task11.domain.AppInfo
import javax.inject.Inject

class AppsMapper @Inject constructor() {

    fun toDomain(dto: AppDto): AppInfo = AppInfo(
        id = dto.id,
        name = dto.name,
        description = dto.description,
        category = dto.category,
        iconUrl = dto.iconUrl,
    )
}
