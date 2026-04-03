package viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed class LoginResult {
    object Idle : LoginResult()
    object Loading : LoginResult()
    data class Success(val role: UserRole) : LoginResult()
    data class Error(val message: String) : LoginResult()
}

enum class UserRole {
    ATASAN,
    KARYAWAN
}

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val rememberMe: Boolean = false,
    val loginResult: LoginResult = LoginResult.Idle
)

class LoginViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onUsernameChange(username: String) {
        _uiState.value = _uiState.value.copy(username = username)
    }

    fun onPasswordChange(password: String) {
        _uiState.value = _uiState.value.copy(password = password)
    }

    fun onRememberMeChange(rememberMe: Boolean) {
        _uiState.value = _uiState.value.copy(rememberMe = rememberMe)
    }

    fun login() {
        val currentState = _uiState.value
        if (currentState.username.isBlank() || currentState.password.isBlank()) {
            _uiState.value = currentState.copy(loginResult = LoginResult.Error("Username dan Password tidak boleh kosong"))
            return
        }

        _uiState.value = currentState.copy(loginResult = LoginResult.Loading)

        // Simulasi Login (Akan dihubungkan ke Backend nanti)
        // Jika username mengandung "admin", login sebagai ATASAN, selain itu KARYAWAN
        if (currentState.username.contains("admin", ignoreCase = true)) {
            _uiState.value = _uiState.value.copy(loginResult = LoginResult.Success(UserRole.ATASAN))
        } else {
            _uiState.value = _uiState.value.copy(loginResult = LoginResult.Success(UserRole.KARYAWAN))
        }
    }
    
    fun resetLoginResult() {
        _uiState.value = _uiState.value.copy(loginResult = LoginResult.Idle)
    }
}
