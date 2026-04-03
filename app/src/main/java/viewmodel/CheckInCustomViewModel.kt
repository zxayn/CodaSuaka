package viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class AttendanceStatus {
    HADIR, TIDAK_HADIR, IZIN, BELUM
}

data class CalendarDay(
    val day: String,
    val status: AttendanceStatus = AttendanceStatus.BELUM
)

data class CheckInCustomUiState(
    val currentMonth: String = "April 2026",
    val calendarDays: List<CalendarDay> = emptyList()
)

class CheckInCustomViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CheckInCustomUiState())
    val uiState: StateFlow<CheckInCustomUiState> = _uiState.asStateFlow()

    init {
        loadCalendar()
    }

    private fun loadCalendar() {
        val days = mutableListOf<CalendarDay>()
        // Dummy data corresponding to the image
        days.add(CalendarDay("-", AttendanceStatus.BELUM))
        days.add(CalendarDay("-", AttendanceStatus.BELUM))
        days.add(CalendarDay("1", AttendanceStatus.HADIR))
        days.add(CalendarDay("2", AttendanceStatus.TIDAK_HADIR))
        days.add(CalendarDay("3", AttendanceStatus.IZIN))
        
        for (i in 4..30) {
            days.add(CalendarDay(i.toString(), AttendanceStatus.BELUM))
        }
        
        while (days.size % 7 != 0) {
            days.add(CalendarDay("-", AttendanceStatus.BELUM))
        }

        _uiState.value = CheckInCustomUiState(calendarDays = days)
    }
}
