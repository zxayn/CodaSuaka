package viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class CheckInItem(
    val id: Int,
    val nama: String,
    val status: String,
    val waktu: String,
    val stats: String, // e.g., "15 | 01 | 03 | 30"
    val statusColor: Long // Hex color for the status indicator
)

data class PerformanceSummary(
    val hari: String,
    val hadir: String,
    val tidakHadir: String,
    val sakit: String,
    val tugasSelesai: String
)

data class CheckInUiState(
    val listCheckIn: List<CheckInItem> = emptyList(),
    val summary: PerformanceSummary = PerformanceSummary("", "", "", "", "")
)

class CheckInViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CheckInUiState())
    val uiState: StateFlow<CheckInUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        _uiState.value = CheckInUiState(
            listCheckIn = listOf(
                CheckInItem(1, "Rahmat Nuril Mustofa", "Hadir", "08.23", "15 | 01 | 03 | 30", 0xFF00FF00),
                CheckInItem(2, "Andi Kusuma Wardana", "Hadir", "08.05", "20 | 02 | 00 | 30", 0xFF00FF00),
                CheckInItem(3, "Arif Firman Maulana Sidiq", "Hadir", "08.45", "15 | 00 | 01 | 30", 0xFF00FF00),
                CheckInItem(4, "Aqilla Ziidane Akbar", "Izin Sakit", "08.00", "11 | 02 | 02 | 30", 0xFFE0A040),
                CheckInItem(5, "Shafira Maudhia Ayunda...", "Tidak Hadir", "08.54", "17 | 00 | 00 | 30", 0xFFFF0000)
            ),
            summary = PerformanceSummary(
                hari = "Senin - 23 - 2026",
                hadir = "03 | 05",
                tidakHadir = "01 | 05",
                sakit = "01 | 05",
                tugasSelesai = "03 | 05"
            )
        )
    }
}
