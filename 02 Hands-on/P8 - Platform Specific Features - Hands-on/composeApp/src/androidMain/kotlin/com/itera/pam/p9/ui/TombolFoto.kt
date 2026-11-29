package com.itera.pam.p9.ui

import android.Manifest
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun TombolFoto(onFoto: (Bitmap?) -> Unit) {
    var ditolak by remember { mutableStateOf(false) }
    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { onFoto(it) }
    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { boleh ->
        ditolak = !boleh
        if (boleh) kamera.launch(null)
    }
    Button(onClick = { izin.launch(Manifest.permission.CAMERA) }) {
        Text("Ambil foto bukti")
    }
    if (ditolak) Text("Tanpa foto, laporan tetap terkirim.")
}