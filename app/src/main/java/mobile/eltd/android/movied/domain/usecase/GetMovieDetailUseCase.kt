package mobile.eltd.android.movied.domain.usecase

import mobile.eltd.android.movied.core.common.Result
import mobile.eltd.android.movied.domain.model.MovieDetail
import mobile.eltd.android.movied.domain.repository.MovieRepository

class GetMovieDetailUseCase(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(movieId: Int): Result<MovieDetail> {
        return repository.getMovieDetail(movieId)
    }
}