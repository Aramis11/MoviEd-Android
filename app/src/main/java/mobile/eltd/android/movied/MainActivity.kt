package mobile.eltd.android.movied

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import mobile.eltd.android.movied.presentation.moviedetail.MovieDetailScreen
import mobile.eltd.android.movied.presentation.movielist.MovieListScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "movieList"
                ) {
                    composable("movieList") {
                        MovieListScreen(
                            onMovieClick = { movieId ->
                                navController.navigate("movieDetail/$movieId")
                            }
                        )
                    }

                    composable(
                        route = "movieDetail/{movieId}",
                        arguments = listOf(navArgument("movieId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val movieId = backStackEntry.arguments?.getInt("movieId") ?: return@composable
                        MovieDetailScreen(
                            movieId = movieId,
                            onBackClick = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}