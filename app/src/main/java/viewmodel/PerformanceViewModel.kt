package viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class EmployeeHeader(
    val name: String,
    val role: String,
    val isSelected: Boolean = false
)

data class PerformanceUiState(
    val selectedEmployee: String = "Rahmat Nuril Mustofa",
    val uid: String = "002993888111",
    val status: String = "Karyawan",
    val points: String = "850 pts",
    val department: String = "Kasir",
    val tasksDone: Int = 3,
    val totalTasks: Int = 5,
    val attendance: String = "01 / 30 Hari Hadir",
    val leaveUsed: Int = 4,
    val leaveRemaining: Int = 8,
    val teamTasksDone: Int = 12,
    val teamTasksTotal: Int = 25,
    val teamActive: Int = 4,
    val teamOnLeave: Int = 1,
    val lowStockCount: Int = 3,
    val pendingOrders: Int = 5,
    val damagedItems: Int = 0,
    val dailyRevenue: String = "Rp 1.500.000",
    val employees: List<EmployeeHeader> = listOf(
        EmployeeHeader("Rahmat Nuril M...", "Karyawan", true),
        EmployeeHeader("Andi Kusuma W...", "Karyawan"),
        EmployeeHeader("Arif Firman...", "Karyawan")
    )
)

class PerformanceViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PerformanceUiState())
    val uiState: StateFlow<PerformanceUiState> = _uiState.asStateFlow()
}
