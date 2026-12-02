package com.example.task11.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDetailsDao {

    @Query("SELECT * FROM app_details WHERE id = :id")
    fun getAppDetails(id: String): Flow<AppDetailsEntity?>

    @Query("SELECT isInWishlist FROM app_details WHERE id = :id")
    suspend fun getWishlistStatus(id: String): Boolean?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppDetails(entity: AppDetailsEntity)

    @Query("UPDATE app_details SET isInWishlist = :isInWishlist WHERE id = :id")
    suspend fun updateWishlistStatus(id: String, isInWishlist: Boolean)

    // Данные с сервера не должны затирать сохранённый статус вишлиста
    @Transaction
    suspend fun saveAppDetails(entity: AppDetailsEntity) {
        val isInWishlist = getWishlistStatus(entity.id) ?: false
        insertAppDetails(entity.copy(isInWishlist = isInWishlist))
    }
}
