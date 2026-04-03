package viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class Message(
    val content: String,
    val time: String,
    val isFromMe: Boolean,
    val imageUrl: Int? = null
)

data class ChatUiState(
    val userName: String = "Rahmat N...",
    val userStatus: String = "Sedang Bertugas...",
    val isOnline: Boolean = true,
    val messages: List<Message> = emptyList()
)

class ChatViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    init {
        loadMessages()
    }

    private fun loadMessages() {
        val sampleMessages = listOf(
            Message("Permisi Pak ini barangnya sudah sampai, apakah perlu di rapikan di rak?", "10.00", false),
            Message("Iya rapikan sekalian, dan jangan lupa setelah ini datang ke ####", "10.12", true),
            Message("Baik pak segera saya laksanakan dan terimakasih atas informasinya.", "10.14", false),
            Message("apakah seperti cukup pak?", "10.14", false, imageUrl = com.example.codasoaka.R.drawable.logo_no_bg), // Placeholder image
            Message("Sip", "10.12", true)
        )
        _uiState.value = _uiState.value.copy(messages = sampleMessages)
    }

    fun sendMessage(text: String) {
        if (text.isBlank()) return
        val newMessage = Message(text, "10.15", true)
        _uiState.value = _uiState.value.copy(
            messages = _uiState.value.messages + newMessage
        )
    }
}
