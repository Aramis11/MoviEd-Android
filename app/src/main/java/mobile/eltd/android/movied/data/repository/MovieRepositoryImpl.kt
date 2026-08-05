package mobile.eltd.android.movied.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import mobile.eltd.android.movied.data.paging.MoviePagingSource
import mobile.eltd.android.movied.data.remote.TmdbApi
import mobile.eltd.android.movied.domain.model.Movie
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
}