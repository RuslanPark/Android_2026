package com.example.task11.data

import com.example.task11.data.remote.AppsApi
import com.example.task11.domain.AppInfo
import com.example.task11.domain.AppsRepository
import javax.inject.Inject

class AppsRepositoryImpl @Inject constructor(
    private val api: AppsApi,
    private val mapper: AppsMapper,
) : AppsRepository {

    override suspend fun getApps(): List<AppInfo> =
        api.getCatalog().map(mapper::toDomain)
}
