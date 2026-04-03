package com.example.codasoaka.ui.checkin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.codasoaka.R
import com.example.codasoaka.ui.theme.Typography
import viewmodel.CheckInItem
import viewmodel.CheckInViewModel
import viewmodel.PerformanceSummary

class CheckInFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MaterialTheme(typography = Typography) {
                    Surface(color = Color.White) {
                        CheckInScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun CheckInScreen(navController: NavController? = null, viewModel: CheckInViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Check-In",
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                color = Color.Black
            )
            Icon(
                painter = painterResource(id = R.drawable.notif),
                contentDescription = "Notifikasi",
                modifier = Modifier.size(24.dp),
                tint = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // List Check-In Items
        uiState.listCheckIn.forEach { item ->
            CheckInItemRow(item)
            Spacer(modifier = Modifier.height(20.dp))
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Ringkasan Kinerja Section
        PerformanceSummaryCard(uiState.summary, onDetailClick = {
            navController?.navigate("performance_detail")
        })
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun CheckInItemRow(item: CheckInItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Profile Circle
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(Color(0xFFD9D9D9))
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.nama,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
                Text(
                    text = item.waktu,
                    fontSize = 14.sp,
                    color = Color.Black
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(width = 25.dp, height = 12.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(item.statusColor))
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = item.status,
                        fontSize = 14.sp,
                        color = Color.Black
                    )
                }
                
                // Stats (e.g., 15 | 01 | 03 | 30)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val parts = item.stats.split("|")
                    parts.forEachIndexed { index, part ->
                        val color = when(index) {
                            0 -> Color(0xFF4CAF50) // Green
                            1 -> Color(0xFFFFA000) // Orange
                            2 -> Color(0xFFF44336) // Red
                            else -> Color.Black
                        }
                        Text(text = part.trim(), color = color, fontSize = 14.sp)
                        if (index < parts.size - 1) {
                            Text(text = " | ", color = Color.Black, fontSize = 14.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PerformanceSummaryCard(summary: PerformanceSummary, onDetailClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFD9D9D9)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Ringkasan Kinerja",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            SummaryRow("Hari : ${summary.hari}")
            SummaryRow("Hadir : ${summary.hadir}")
            SummaryRow("Tidak Hadir : ${summary.tidakHadir}")
            SummaryRow("Sakit : ${summary.sakit}")
            SummaryRow("Tugas selesai : ${summary.tugasSelesai}")

            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Button(
                    onClick = onDetailClick,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF34A6F4)),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                    modifier = Modifier.height(32.dp)
                ) {
                    Text("Detail", fontSize = 12.sp, color = Color.White)
                }
            }
        }
    }
}

@Composable
fun SummaryRow(text: String) {
    Text(
        text = text,
        fontSize = 14.sp,
        color = Color.Black,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CheckInPreview() {
    MaterialTheme(typography = Typography) {
        CheckInScreen()
    }
}
