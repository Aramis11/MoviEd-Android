package mobile.eltd.android.movied.di

import mobile.eltd.android.movied.domain.usecase.GetMovieDetailUseCase
import mobile.eltd.android.movied.domain.usecase.GetPopularMoviesUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetPopularMoviesUseCase(get())}
    factory { GetMovieDetailUseCase(get()) }
}

//factory: no tiene estado propio, no tiene sentido compartir una unica estancia compartida durante toda la vida de la app.