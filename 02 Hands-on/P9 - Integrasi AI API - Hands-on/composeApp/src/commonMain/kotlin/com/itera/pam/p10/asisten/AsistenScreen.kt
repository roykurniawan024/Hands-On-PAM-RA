package com.itera.pam.p10.asisten

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

sealed interface KeadaanAsisten {
    data object Diam : KeadaanAsisten
    data object Memuat : KeadaanAsisten
    data class Sukses(val saran: SaranLaporan) : KeadaanAsisten
    data class Gagal(val pesan: String) : KeadaanAsisten
}

@Composable
fun AsistenScreen() {
    //val asisten: Asisten = remember { AsistenPalsu() }
    val asisten: Asisten = remember { AsistenGemini() }
    //val asisten: Asisten = remember { AsistenGagal() }

    var deskripsi by remember {
        mutableStateOf("AC di ruang kelas GKU 1 lantai 2 mati sejak pagi dan ruangan sangat panas.")
    }
    var kategori by remember { mutableStateOf("") }
    var urgensi by remember { mutableStateOf("") }
    var gedung by remember { mutableStateOf("") }
    var statusKirim by remember { mutableStateOf("") }
    var keadaan by remember { mutableStateOf<KeadaanAsisten>(KeadaanAsisten.Diam) }

    val scope = rememberCoroutineScope()

    fun mintaSaran() {
        keadaan = KeadaanAsisten.Memuat
        scope.launch {
            keadaan = asisten.beriSaran(deskripsi).fold(
                onSuccess = { KeadaanAsisten.Sukses(it) },
                onFailure = { KeadaanAsisten.Gagal(it.message ?: "Terjadi kesalahan tidak diketahui") }
            )
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Bagian 3: Asisten AI dan Kartu Saran", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi laporan") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { mintaSaran() },
            enabled = deskripsi.isNotBlank() && keadaan !is KeadaanAsisten.Memuat
        ) {
            Text("Minta Saran AI")
        }

        when (val state = keadaan) {
            KeadaanAsisten.Diam -> {
                Text("Tekan Minta Saran AI untuk mengisi rekomendasi kategori, urgensi, dan gedung.")
            }

            KeadaanAsisten.Memuat -> {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    CircularProgressIndicator()
                    Text("Meminta saran dari asisten...")
                }
            }

            is KeadaanAsisten.Sukses -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text("Saran AI", style = MaterialTheme.typography.titleSmall)
                        Text("Kategori: ${state.saran.kategori}")
                        Text("Urgensi: ${state.saran.urgensi}")
                        Text("Gedung: ${state.saran.gedung}")
                        Text("Alasan: ${state.saran.alasan}")
                        Spacer(Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = {
                                kategori = state.saran.kategori
                                urgensi = state.saran.urgensi
                                gedung = state.saran.gedung
                                statusKirim = "Saran disalin ke form. Semua kolom masih bisa diubah."
                            }) {
                                Text("Pakai")
                            }
                            OutlinedButton(onClick = { keadaan = KeadaanAsisten.Diam }) {
                                Text("Abaikan")
                            }
                        }
                    }
                }
            }

            is KeadaanAsisten.Gagal -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("Gagal memuat saran AI", style = MaterialTheme.typography.titleSmall)
                        Text(state.pesan)
                        OutlinedButton(onClick = { mintaSaran() }) {
                            Text("Coba Lagi")
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(4.dp))
        Text("Form Laporan (tetap bisa diedit manual)", style = MaterialTheme.typography.titleSmall)

        OutlinedTextField(
            value = kategori,
            onValueChange = { kategori = it },
            label = { Text("Kategori") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = urgensi,
            onValueChange = { urgensi = it },
            label = { Text("Urgensi") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = gedung,
            onValueChange = { gedung = it },
            label = { Text("Gedung") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                statusKirim = "Laporan siap dikirim: $kategori | $urgensi | $gedung"
            },
            enabled = kategori.isNotBlank() && urgensi.isNotBlank() && gedung.isNotBlank()
        ) {
            Text("Kirim Laporan")
        }

        if (statusKirim.isNotBlank()) {
            Text(statusKirim)
        }
    }
}