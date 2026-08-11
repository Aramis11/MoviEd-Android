package mobile.eltd.android.movied.di

import mobile.eltd.android.movied.presentation.moviedetail.MovieDetailViewModel
import mobile.eltd.android.movied.presentation.movielist.MovieListViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {
    viewModel { MovieListViewModel(get()) }
    viewModel { MovieDetailViewModel(get()) }
}
