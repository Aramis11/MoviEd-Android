package mobile.eltd.android.movied.domain.repository

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import mobile.eltd.android.movied.domain.model.Movie

interface MovieRepository {
    fun getPopularMovies(): Flow<PagingData<Movie>>
}
