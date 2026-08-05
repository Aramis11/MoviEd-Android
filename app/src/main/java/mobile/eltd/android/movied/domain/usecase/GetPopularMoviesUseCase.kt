package mobile.eltd.android.movied.domain.usecase

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import mobile.eltd.android.movied.domain.model.Movie
import mobile.eltd.android.movied.domain.repository.MovieRepository

class GetPopularMoviesUseCase(private val repository: MovieRepository) {
    operator fun invoke(): Flow<PagingData<Movie>> {
        return repository.getPopularMovies()
    }
}