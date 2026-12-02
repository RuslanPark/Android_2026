package com.example.task11.data

import com.example.task11.data.local.AppDetailsDao
import com.example.task11.data.remote.AppsApi
import com.example.task11.domain.AppDetails
import com.example.task11.domain.AppDetailsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AppDetailsRepositoryImpl @Inject constructor(
    private val api: AppsApi,
    private val appDetailsDao: AppDetailsDao,
    private val dtoMapper: AppDetailsMapper,
    private val entityMapper: AppDetailsEntityMapper,
) : AppDetailsRepository {

    override fun observeAppDetails(id: String): Flow<AppDetails> {
        return appDetailsDao.getAppDetails(id)
            .filterNotNull()
            .map { entityMapper.toDomain(it) }
    }

    override suspend fun refreshAppDetails(id: String) {
        val entity = dtoMapper.toEntity(api.getAppDetails(id))
        appDetailsDao.saveAppDetails(entity)
    }

    override suspend fun toggleWishlist(id: String) {
        val currentEntity = appDetailsDao.getAppDetails(id).first()
        currentEntity?.let {
            appDetailsDao.updateWishlistStatus(id, !it.isInWishlist)
        }
    }
}
