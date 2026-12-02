package com.example.task11.data

import com.example.task11.data.local.AppDetailsEntity
import com.example.task11.domain.AppDetails
import javax.inject.Inject

class AppDetailsEntityMapper @Inject constructor() {

    fun toDomain(entity: AppDetailsEntity): AppDetails = AppDetails(
        id = entity.id,
        name = entity.name,
        developer = entity.developer,
        category = entity.category,
        ageRating = entity.ageRating,
        sizeMb = entity.size,
        iconUrl = entity.iconUrl,
        screenshotUrls = entity.screenshotUrlList,
        description = entity.description,
        isInWishlist = entity.isInWishlist,
    )

    fun toEntity(domain: AppDetails): AppDetailsEntity = AppDetailsEntity(
        id = domain.id,
        name = domain.name,
        developer = domain.developer,
        category = domain.category,
        ageRating = domain.ageRating,
        size = domain.sizeMb,
        iconUrl = domain.iconUrl,
        screenshotUrlList = domain.screenshotUrls,
        description = domain.description,
        isInWishlist = domain.isInWishlist,
    )
}
