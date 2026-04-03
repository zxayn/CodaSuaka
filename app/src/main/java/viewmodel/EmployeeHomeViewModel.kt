package viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class EmployeeProfile(
    val nama: String,
    val uid: String,
    val status: String,
    val bagian: String,
    val email: String,
    val alamat: String
)

data class EmployeeHomeUiState(
    val profile: EmployeeProfile = EmployeeProfile(
        "Rahmat Nuril Mustofa",
        "002993888111",
        "Karyawan",
        "Kasir",
        "tokoanjay78@gmail.com",
        "Jomokerto Jl. Muani\nNo.02 Block M"
    ),
    val notificationCount: Int = 1
)

class EmployeeHomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(EmployeeHomeUiState())
    val uiState: StateFlow<EmployeeHomeUiState> = _uiState.asStateFlow()
}
