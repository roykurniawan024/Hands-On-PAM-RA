package com.itera.pam.p9.ui

import android.Manifest
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun TombolFoto(onFoto: (Bitmap?) -> Unit) {
    val context = LocalContext.current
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

    if (ditolak) {
        Spacer(modifier = Modifier.height(8.dp))
        Text("Tanpa foto, laporan tetap terkirim.")
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(onClick = {
            val intent = Intent(
                Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.fromParts("package", context.packageName, null)
            )
            context.startActivity(intent)
        }) {
            Text("Buka Pengaturan")
        }
    }
}