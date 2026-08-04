package mobile.eltd.android.movied.domain.usecase

import kotlinx.coroutines.flow.Flow
import mobile.eltd.android.movied.domain.model.Movie
import mobile.eltd.android.movied.domain.repository.MovieRepository
import mobile.eltd.android.movied.core.common.Result

class GetPopularMoviesUseCase(private val repository: MovieRepository) {
    operator fun invoke(page: Int): Flow<Result<List<Movie>>> {
        return repository.getPopularMovies(page)
    }
}