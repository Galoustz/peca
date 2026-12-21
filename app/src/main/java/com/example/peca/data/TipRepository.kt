package com.example.peca.data

import android.content.Context
import com.example.peca.data.network.RetrofitProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

/**
 * Repository that fetches wellness tips from the public API
 * and caches them in Room so they're available offline.
 */
class TipRepository(context: Context) {

    private val db = PecaDatabase.getInstance(context)

    /**
     * Returns the most recently cached tip from Room.
     * Flow emits whenever the cache changes.
     */
    fun getCachedTip(): Flow<WellnessTip?> = db.wellnessTipDao().getLatestTip()

    /**
     * Fetches a fresh tip from the API and stores it in Room.
     * Returns true if the network call succeeded, false otherwise.
     * Caller is responsible for showing cached data if this returns false.
     */
    suspend fun fetchFreshTip(): Boolean = withContext(Dispatchers.IO) {
        try {
            val response = RetrofitProvider.tipApi.getAdvice()
            val advice = response.slip.advice.trim()
            if (advice.isNotBlank()) {
                db.wellnessTipDao().insert(
                    WellnessTip(
                        tipText = advice,
                        cachedAt = System.currentTimeMillis()
                    )
                )
                true
            } else {
                false
            }
        } catch (e: Exception) {
            false
        }
    }
}