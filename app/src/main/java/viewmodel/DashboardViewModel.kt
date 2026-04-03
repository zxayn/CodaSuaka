package viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class Karyawan(
    val nama: String,
    val status: String,
    val bagian: String
)

data class DashboardUiState(
    val listKaryawan: List<Karyawan> = emptyList(),
    val jumlahPengajuanCuti: Int = 0
)

class DashboardViewModel : ViewModel() {
    
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    private fun loadDashboardData() {
        // Simulasi pengambilan data
        _uiState.value = DashboardUiState(
            listKaryawan = listOf(
                Karyawan("Rahmat Nuril", "Status : Karyawan", "Bagian : Kasir"),
                Karyawan("Andi Kusuma", "Status : Karyawan", "Bagian : Restock Barang")
            ),
            jumlahPengajuanCuti = 2
        )
    }
}
