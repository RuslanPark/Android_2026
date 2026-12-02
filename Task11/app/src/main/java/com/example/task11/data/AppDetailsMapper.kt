package com.example.task11.data

import com.example.task11.data.local.AppDetailsEntity
import com.example.task11.data.remote.dto.AppDetailsDto
import javax.inject.Inject

class AppDetailsMapper @Inject constructor() {

    fun toEntity(dto: AppDetailsDto): AppDetailsEntity = AppDetailsEntity(
        id = dto.id,
        name = dto.name,
        developer = dto.developer,
        category = dto.category,
        ageRating = dto.ageRating,
        size = dto.size,
        iconUrl = dto.iconUrl,
        screenshotUrlList = dto.screenshotUrlList,
        description = dto.description,
    )
}
