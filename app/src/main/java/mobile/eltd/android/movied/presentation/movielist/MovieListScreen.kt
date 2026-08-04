package mobile.eltd.android.movied.presentation.movielist

import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle

import androidx.compose.runtime.getValue
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import org.koin.androidx.compose.koinViewModel

//MVI-> View: es la screen, la unica función es leer el state actual y dibujarlo
@Composable
fun MovieListScreen(
    viewModel: MovieListViewModel = koinViewModel()
){
    // 3. La View solo LEE el State, nunca lo toca
    val state by viewModel.state.collectAsStateWithLifecycle()
    //collectAsStateWithLifecycle -> puente entre StateFlow y Compose
    //StateFlow es un concepto de Kotlin.
    LaunchedEffect(Unit) {
        // 1. La View manda un Intent (nunca llama loadMovies() directo)
        viewModel.onIntent(MovieListIntent.LoadMovies)
    }

    when {
        state.isLoading -> CircularProgressIndicator()
        state.error != null -> Text("Error: ${state.error}")
        else -> LazyVerticalGrid(columns = GridCells.Fixed(2)) {
            items(state.movies) { movie ->
                Text(movie.title)
            }
        }
    }
}

//collectAsStateWithLifecycle = convierte el StateFlow en un State de compose.
//La parte "with lifecycle" esta función además vincula la suscripción al ciclo de vida de la pantalla (Activity/Fragment).
// Si la app pasa a segundo plano, deja de escuchar el StateFlow automáticamente (para no gastar batería/CPU actualizando una UI que nadie ve),
// y se vuelve a suscribir solo cuando la pantalla vuelve a estar visible
//Compose (y StateFlow) detectan cambios comparando referencias/igualdad de objetos por eso usamos el copy