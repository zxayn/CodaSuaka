package com.example.codasoaka.ui.employee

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.codasoaka.R
import com.example.codasoaka.ui.theme.Typography
import viewmodel.EmployeeHomeViewModel

class EmployeeHomeFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MaterialTheme(typography = Typography) {
                    Surface(color = Color.White) {
                        EmployeeHomeScreen(
                            onNavigateToCheckIn = {
                                // Implementasi navigasi ke CheckInCustomScreen
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EmployeeHomeScreen(
    onNavigateToCheckIn: () -> Unit,
    viewModel: EmployeeHomeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val profile = uiState.profile

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp) // Jarak pinggir layar diperluas
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        
        // Top Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BadgedBox(
                badge = {
                    Badge(
                        containerColor = Color(0xFFFF6B35),
                        contentColor = Color.White,
                        modifier = Modifier.size(18.dp).offset(x = (-4).dp, y = 4.dp)
                    ) {
                        Text(uiState.notificationCount.toString(), fontSize = 10.sp)
                    }
                }
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.commen_irenk),
                    contentDescription = "Menu",
                    modifier = Modifier.size(36.dp),
                    tint = Color.Unspecified
                )
            }
            
            Icon(
                imageVector = Icons.Default.Notifications,
                contentDescription = "Notifications",
                modifier = Modifier.size(32.dp),
                tint = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Profile Card
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFD9D9D9)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(24.dp)) { // Padding dalam lebih luas
                Row(verticalAlignment = Alignment.Top) {
                    Box(
                        modifier = Modifier
                            .size(110.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFF757575))
                    )
                    Spacer(modifier = Modifier.width(20.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(text = profile.nama, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.Black)
                        Text(text = "UID : ${profile.uid}", style = MaterialTheme.typography.bodyMedium, color = Color.Black)
                        Text(text = "Status : ${profile.status}", style = MaterialTheme.typography.bodyMedium, color = Color.Black)
                        Text(text = "Bagian : ${profile.bagian}", style = MaterialTheme.typography.bodyMedium, color = Color.Black)
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                Text(text = profile.email, style = MaterialTheme.typography.bodyLarge, color = Color.DarkGray)
                Spacer(modifier = Modifier.height(6.dp))
                Text(text = profile.alamat, style = MaterialTheme.typography.bodyLarge, color = Color.DarkGray)
            }
        }

        Spacer(modifier = Modifier.height(64.dp)) // Jarak lega ke tombol aksi

        // Action Buttons Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween // Seimbang kiri-tengah-kanan
        ) {
            ActionButton(
                iconRes = R.drawable.cuti,
                label = "Ajukan\nCuti", // Pindah baris agar rapi
                onClick = { }
            )
            ActionButton(
                iconRes = R.drawable.check_in,
                label = "Check-in",
                onClick = onNavigateToCheckIn,
                hasBadge = true
            )
            ActionButton(
                iconRes = R.drawable.tugas,
                label = "Tugas",
                onClick = { }
            )
        }
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun ActionButton(
    iconRes: Int,
    label: String,
    onClick: () -> Unit,
    hasBadge: Boolean = false
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(90.dp)
    ) {
        Box {
            Button(
                onClick = onClick,
                modifier = Modifier.size(80.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD9D9D9)),
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = label,
                    modifier = Modifier.size(48.dp),
                    tint = Color.Unspecified
                )
            }
            if (hasBadge) {
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .align(Alignment.TopEnd)
                        .offset(x = 4.dp, y = (-4).dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFF6B35))
                )
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = label, 
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
            textAlign = TextAlign.Center,
            color = Color.Black,
            lineHeight = 18.sp
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun EmployeeHomePreview() {
    MaterialTheme(typography = Typography) {
        Surface(color = Color.White) {
            EmployeeHomeScreen(onNavigateToCheckIn = {})
        }
    }
}
