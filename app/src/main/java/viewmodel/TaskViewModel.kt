package viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.codasoaka.ui.task.TaskItem

data class TaskUiState(
    val listTask: List<TaskItem> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class TaskViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    init {
        loadTasks()
    }

    fun loadTasks() {
        _uiState.value = _uiState.value.copy(isLoading = true)
        // Simulasi data dari API atau Database
        val sampleTasks = listOf(
            TaskItem("Penataan Gudang", "Tolong Rapikan Gudang Ke tempat ###...", "Rahmat Nuril Mustofa", "002993888111", "Di Tugaskan..."),
            TaskItem("Penataan Gudang", "Tolong Rapikan Gudang Ke tempat ###...", "Rahmat Nuril Mustofa", "002993888111", "Di Tugaskan..."),
            TaskItem("Penataan Gudang", "Tolong Rapikan Gudang Ke tempat ###...", "Rahmat Nuril Mustofa", "002993888111", "Di Tugaskan..."),
            TaskItem("Penataan Gudang", "Tolong Rapikan Gudang Ke tempat ###...", "Rahmat Nuril Mustofa", "002993888111", "Selesai"),
            TaskItem("Penataan Gudang", "Tolong Rapikan Gudang Ke tempat ###...", "Rahmat Nuril Mustofa", "002993888111", "Di Tugaskan...")
        )
        _uiState.value = _uiState.value.copy(
            listTask = sampleTasks,
            isLoading = false
        )
    }
}
