package mobile.eltd.android.movied.domain.repository

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import mobile.eltd.android.movied.core.common.Result
import mobile.eltd.android.movied.domain.model.Movie
import mobile.eltd.android.movied.domain.model.MovieDetail

interface MovieRepository {
    fun getPopularMovies(): Flow<PagingData<Movie>>
    suspend fun getMovieDetail(movieId: Int): Result<MovieDetail>
}
