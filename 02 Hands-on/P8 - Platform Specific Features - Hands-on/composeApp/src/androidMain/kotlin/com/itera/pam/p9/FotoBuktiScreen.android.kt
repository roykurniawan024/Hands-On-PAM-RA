package com.itera.pam.p9

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.ui.TombolFoto

@Composable
actual fun FotoBuktiScreen() {
    var foto by remember { mutableStateOf<Bitmap?>(null) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Foto Bukti Kamera")
        Spacer(modifier = Modifier.height(12.dp))
        TombolFoto(onFoto = { foto = it })
        foto?.let {
            Spacer(modifier = Modifier.height(12.dp))
            Image(
                bitmap = it.asImageBitmap(),
                contentDescription = "Foto bukti",
                modifier = Modifier.size(200.dp)
            )
        }
    }
}