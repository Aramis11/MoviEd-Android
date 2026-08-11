package mobile.eltd.android.movied.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import mobile.eltd.android.movied.core.common.Result
import mobile.eltd.android.movied.data.mapper.toDomain
import mobile.eltd.android.movied.data.paging.MoviePagingSource
import mobile.eltd.android.movied.data.remote.TmdbApi
import mobile.eltd.android.movied.domain.model.Movie
import mobile.eltd.android.movied.domain.model.MovieDetail
import mobile.eltd.android.movied.domain.repository.MovieRepository

class MovieRepositoryImpl(
    private val api: TmdbApi,
    private val apiKey: String
) : MovieRepository {

    override fun getPopularMovies(): Flow<PagingData<Movie>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                prefetchDistance = 5,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { MoviePagingSource(api, apiKey) }
        ).flow
    }

    override suspend fun getMovieDetail(movieId: Int): Result<MovieDetail> {
        return try {
            val response = api.getMovieDetail(movieId, apiKey)
            Result.Success(response.toDomain())
        } catch (e: Exception) {
            Result.Error(e.message ?: "Error desconocido")
        }
    }
}