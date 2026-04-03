package com.example.codasoaka.ui.performance

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.codasoaka.ui.theme.Typography
import viewmodel.EmployeeHeader
import viewmodel.PerformanceViewModel

@Composable
fun PerformanceScreen(onBack: () -> Unit, viewModel: PerformanceViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    val horizontalScrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(26.dp))
        
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Kembali", modifier = Modifier.size(32.dp))
            }
            Text(
                text = "Kinerja",
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
                color = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Horizontal Employee Selector
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(horizontalScrollState),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            uiState.employees.forEach { emp ->
                EmployeeHeaderItem(emp)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        
        // Scroll Indicator
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .width(180.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(Color(0xFFD9D9D9))
            ) {
                val scrollPercentage = if (horizontalScrollState.maxValue > 0) {
                    horizontalScrollState.value.toFloat() / horizontalScrollState.maxValue
                } else {
                    0f
                }
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(0.5f) // Half width as per visual
                        .offset(x = (180 * 0.5 * scrollPercentage).dp)
                        .background(Color(0xFF34A6F4))
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Employee Detail Card
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFD9D9D9)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(16.dp)) {
                Box(
                    modifier = Modifier
                        .size(100.dp, 120.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFBDBDBD))
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = "Rahmat Nuril Mustofa", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                    Text(text = "UID : 002993888111", fontSize = 14.sp, color = Color.Gray)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "Status : Karyawan", fontSize = 14.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(modifier = Modifier.size(width = 20.dp, height = 8.dp).clip(CircleShape).background(Color(0xFF00FF00)))
                    }
                    Text(text = "Point Peforma : 850 pts", fontSize = 14.sp, color = Color.Gray)
                    Text(text = "Bagian : Kasir", fontSize = 14.sp, color = Color.Gray)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Detail Kinerja Harian", fontWeight = FontWeight.SemiBold, fontSize = 20.sp, color = Color.Black)
        
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFD9D9D9)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Tugas Hari ini", fontWeight = FontWeight.SemiBold, color = Color.Black)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    LinearProgressIndicator(
                        progress = { 3f / 5f },
                        modifier = Modifier.weight(1f).height(6.dp).clip(CircleShape),
                        color = Color(0xFF00FF00),
                        trackColor = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "3 / 5 Selesai", fontSize = 14.sp, color = Color.Black)
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "Check - in (April 2026)", fontWeight = FontWeight.SemiBold, color = Color.Black)
                Text(text = "01 / 30 Hari Hadir", fontSize = 14.sp, color = Color.Gray)

                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "Jatah Izin Tahunan", fontWeight = FontWeight.SemiBold, color = Color.Black)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Terpakai : 4 | Sisa : 8 hari", fontSize = 14.sp, color = Color.Gray)
                    Button(
                        onClick = { },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF34A6F4)),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                        modifier = Modifier.height(30.dp)
                    ) {
                        Text("Detail", fontSize = 11.sp, color = Color.White)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Ringkasan Toko", fontWeight = FontWeight.SemiBold, fontSize = 20.sp, color = Color.Black)
        
        Spacer(modifier = Modifier.height(8.dp))

        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFD9D9D9)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Status Tim", fontWeight = FontWeight.SemiBold, color = Color.Black)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Total Tugas Tim : 12 / 25 Selesai", fontSize = 14.sp, color = Color.Gray)
                    Text(text = "Status : 4 Aktif - 1 Libur", fontSize = 14.sp, color = Color.Gray)
                }
                HorizontalDivider(color = Color.White, thickness = 2.dp)
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Kondisi Stok & Order", fontWeight = FontWeight.SemiBold, color = Color.Black)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Stok Menipis : 3 Produk (Butuh Restock!)", fontSize = 14.sp, color = Color.Gray)
                    Text(text = "Pesanan Pending : 5 Menunggu Diproses", fontSize = 14.sp, color = Color.Gray)
                    Text(text = "Barang Rusak : 0 Hari Ini (Aman)", fontSize = 14.sp, color = Color.Gray)
                }
                HorizontalDivider(color = Color.White, thickness = 2.dp)
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Keuangan Harian", fontWeight = FontWeight.SemiBold, color = Color.Black)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Omzet Hari Ini : Rp 1.500.000", fontSize = 14.sp, color = Color.Gray)
                }
            }
        }
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun EmployeeHeaderItem(emp: EmployeeHeader) {
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFD9D9D9)),
        modifier = Modifier.width(170.dp).height(65.dp)
    ) {
        Row(modifier = Modifier.padding(8.dp).fillMaxSize(), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(50.dp).clip(CircleShape).background(Color(0xFFBDBDBD)))
            Spacer(modifier = Modifier.width(8.dp))
            Column(verticalArrangement = Arrangement.Center) {
                Text(text = emp.name, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Black, maxLines = 1)
                Text(text = emp.role, fontSize = 11.sp, color = Color.Gray)
            }
        }
    }
}
