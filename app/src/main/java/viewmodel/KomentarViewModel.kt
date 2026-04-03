package viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class CommentItemState(
    val name: String,
    val message: String,
    val isOnline: Boolean
)

data class KomentarUiState(
    val listKomentar: List<CommentItemState> = emptyList(),
    val isLoading: Boolean = false
)

class KomentarViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(KomentarUiState())
    val uiState: StateFlow<KomentarUiState> = _uiState.asStateFlow()

    init {
        loadKomentar()
    }

    fun loadKomentar() {
        _uiState.value = _uiState.value.copy(isLoading = true)
        val sampleComments = listOf(
            CommentItemState("Rahmat Nuril ...", "Permisi Pak ini barangnya sudah siap untuk di produksi Massal ...", true),
            CommentItemState("Shafira ...", "Laporan harian sudah saya kirim ke email Bapak.", false),
            CommentItemState("Budi Santoso", "Stok bahan baku di gudang menipis.", true)
        )
        _uiState.value = _uiState.value.copy(
            listKomentar = sampleComments,
            isLoading = false
        )
    }
}
