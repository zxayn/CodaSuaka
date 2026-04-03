package com.example.codasoaka.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import androidx.navigation.compose.rememberNavController
import viewmodel.DashboardUiState
import viewmodel.DashboardViewModel
import viewmodel.Karyawan

class DashboardFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MaterialTheme {
                    Surface(color = MaterialTheme.colorScheme.background) {

                    }
                }
            }
        }
    }
}

@Composable
fun DashboardScreen(navController: NavController, viewModel: DashboardViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    DashboardScreenContent(navController = navController, uiState = uiState)
}

@Composable
fun DashboardScreenContent(navController: NavController, uiState: DashboardUiState) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("task") },
                containerColor = Color(0xFF2196F3),
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(26.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Beranda",
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Daftar Karyawan dari ViewModel
            uiState.listKaryawan.forEach { karyawan ->
                ItemKaryawan(
                    nama = karyawan.nama,
                    status = karyawan.status,
                    bagian = karyawan.bagian
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Persetujuan Menunggu Card
            PendingApprovalsSection(jumlahCuti = uiState.jumlahPengajuanCuti)
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun ItemKaryawan(nama: String, status: String, bagian: String) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Placeholder Foto Profil
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(Color(0xFFBDBDBD))
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Teks Nama, Status, Bagian
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = nama,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Status : $status",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Bagian : $bagian",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = "Detail",
                tint = Color.Black
            )
        }
    }
}

@Composable
fun PendingApprovalsSection(jumlahCuti: Int) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Persetujuan Menunggu",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "$jumlahCuti Pengajuan Cuti",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(text = "Nama : Rahmat - Tanggal 21 Juni 2026", color = Color.Black, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Nama : Shafira - Tanggal 17 Maret 2026", color = Color.Black, fontSize = 14.sp)

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Button(
                            onClick = { /* Handle Accept */ },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF34A6F4)),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                            modifier = Modifier.height(36.dp)
                        ) {
                            Text("Terima", color = Color.White, fontSize = 12.sp)
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Button(
                            onClick = { /* Handle Reject */ },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD30000)),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                            modifier = Modifier.height(36.dp)
                        ) {
                            Text("Tolak", color = Color.White, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DashboardPreview() {
    MaterialTheme {
        DashboardScreenContent(
            navController = rememberNavController(),
            uiState = DashboardUiState(
                listKaryawan = listOf(
                    Karyawan("Preview Nama", "Status Preview", "Bagian Preview")
                ),
                jumlahPengajuanCuti = 5
            )
        )
    }
}
