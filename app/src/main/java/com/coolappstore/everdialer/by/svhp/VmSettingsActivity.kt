package com.coolappstore.everdialer.by.svhp

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.coolappstore.everdialer.by.svhp.view.theme.Rivo4Theme

class VmSettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Rivo4Theme {
                VmSettingsScreen()
            }
        }
    }
}

@Composable
private fun VmSettingsScreen() {
    val context = LocalContext.current
    var status by remember { mutableStateOf("Virtual environment settings") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Virtual Settings", style = MaterialTheme.typography.headlineMedium)
        HorizontalDivider()

        Button(
            onClick = {
                status = if (VirtualAppManager.launchVirtualApp("com.google.android.gms")) {
                    "Opening MicroG settings"
                } else {
                    "MicroG is not installed in the virtual environment"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("MicroG settings")
        }

        Button(
            onClick = {
                try {
                    context.startActivity(Intent(Settings.ACTION_WIFI_SETTINGS))
                    status = "Opening host Wi-Fi settings"
                } catch (_: ActivityNotFoundException) {
                    status = "Host Wi-Fi settings are unavailable on this device"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Host Wi-Fi settings")
        }

        Button(
            onClick = {
                try {
                    context.startActivity(Intent(Settings.ACTION_DISPLAY_SETTINGS))
                    status = "Opening host display settings"
                } catch (_: ActivityNotFoundException) {
                    status = "Host display settings are unavailable on this device"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Host display settings")
        }

        Button(
            onClick = {
                context.startActivity(Intent(context, AlimsuniActivity::class.java))
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Virtual storage and app manager")
        }

        Text(status)
    }
}
