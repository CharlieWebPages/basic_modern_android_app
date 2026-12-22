package com.firebaseapp.charlieandroidblog.classicapp.presentation_ui.login_screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.firebaseapp.charlieandroidblog.classicapp.data.LoginRepositoryImp
import com.firebaseapp.charlieandroidblog.classicapp.domain.usecases.ValidationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class LoginScreenVM @Inject constructor(
    private val loginUseCase: ValidationUseCase,
    private val loginRepository: LoginRepositoryImp
    ) : ViewModel() {

        //para exponer el estado.
    private val _uiState = MutableStateFlow(LoginUiState()) //Flujo observable, accesible con .value
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()  //.asStateFlow, lo convierte en solo lectura
    // .value para leer y .collect para observer, no permite cambiar el valor

    fun btnLoginClicked(user:String, pass:String){

        val res = loginUseCase.validate(user, pass)
        if (!res) {
            _uiState.value = LoginUiState(false,
                false,
                true,
                "invalid credentials")
//            _uiState.update { it.copy(isLoading = false, resultFailed = true) } //lo mismo pero mas corto
            return
        }
        _uiState.value = LoginUiState(true,null, null)

        viewModelScope.launch {

            _uiState.update { it.copy(isLoading = true) }

            try {
                val res = loginRepository.login(user, pass)

                _uiState.update {
                    it.copy(resultSuccess = res.success, error = res.error)
                }

            } catch (e: IOException) {
                // Timeout, servidor inaccesible, falta de conexión...
                _uiState.update {
                    it.copy(resultSuccess = false, error = e.toString()+">>Error de conexión")
                }

            } catch (e: HttpException) {
                // Respuesta HTTP no exitosa
                _uiState.update {
                    it.copy(resultSuccess = false, error = "HTTP ${e.code()}")
                }

            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

}

data class LoginUiState(
    val isLoading: Boolean = false,
    val resultSuccess: Boolean? = null,
    val resultFailed: Boolean? = null,
    val error: String? = null
)