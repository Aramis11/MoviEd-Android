package mobile.eltd.android.movied.domain.repository

import kotlinx.coroutines.flow.Flow
import mobile.eltd.android.movied.domain.model.Movie
import mobile.eltd.android.movied.core.common.Result

interface MovieRepository {
    fun getPopularMovies(page: Int): Flow<Result<List<Movie>>>
}
