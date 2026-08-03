package mobile.eltd.android.movied.core.common

sealed interface Result<out T> {
    data object Loading : Result<Nothing>
    data class  Success<T>(val data: T): Result<T>
    data class Error(val message: String) : Result<Nothing>
}


//Covarianza - el out hace que Result sea covariante.
