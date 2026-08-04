package mobile.eltd.android.movied.di

import mobile.eltd.android.movied.domain.usecase.GetPopularMoviesUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { GetPopularMoviesUseCase(get())}
}