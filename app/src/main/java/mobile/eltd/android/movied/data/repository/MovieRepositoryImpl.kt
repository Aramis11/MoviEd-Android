package mobile.eltd.android.movied.data.repository

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import mobile.eltd.android.movied.data.remote.TmdbApi
import mobile.eltd.android.movied.domain.model.Movie
import mobile.eltd.android.movied.domain.repository.MovieRepository
import mobile.eltd.android.movied.core.common.Result
import mobile.eltd.android.movied.data.mapper.toDomain

class MovieRepositoryImpl(
    private val api: TmdbApi,
    private val apiKey: String
): MovieRepository {

    override fun getPopularMovies(page: Int): Flow<Result<List<Movie>>>  = flow {
        emit(Result.Loading)
        try {
            val response = api.getPopularMovies(page, apiKey)
            val movies = response.results.map { it.toDomain() }
            emit(Result.Success(movies))
        } catch (e: Exception) {
            Log.e("movied", "error: ${e.message}")
            emit(Result.Error(e.message ?: "Error deconocido"))
        }
    }.flowOn(Dispatchers.IO)
}