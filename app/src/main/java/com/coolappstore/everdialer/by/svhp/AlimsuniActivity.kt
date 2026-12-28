package com.coolappstore.everdialer.by.svhp

import android.content.pm.ApplicationInfo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.coolappstore.everdialer.by.svhp.view.theme.Rivo4Theme

class AlimsuniActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Rivo4Theme {
                AlimsuniScreen()
            }
        }
    }
}

@Composable
fun AlimsuniScreen() {
    val context = LocalContext.current
    var status by remember { mutableStateOf("Ready - Virtual Environment") }
    var virtualApps by remember { mutableStateOf(VirtualAppManager.listVirtualApps()) }
    var realApps by remember { mutableStateOf(loadLaunchableApps(context.packageManager)) }
    var gmsInstalled by remember { mutableStateOf(VirtualAppManager.isGmsInstalled()) }

    val apkPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            status = if (VirtualAppManager.installApkIntoVirtual(context, uri)) {
                virtualApps = VirtualAppManager.listVirtualApps()
                "APK installed in the virtual environment"
            } else {
                "APK install failed - check logcat"
            }
        }
    }

    LaunchedEffect(Unit) {
        realApps = realApps.filter { it.packageName != context.packageName }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Alimsuni", style = MaterialTheme.typography.headlineMedium)
        Text("Virtual Environment (NewBlackbox)")
        HorizontalDivider()

        Button(
            onClick = { apkPicker.launch(arrayOf("application/vnd.android.package-archive")) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Install APK in virtual space")
        }

        Button(
            onClick = {
                val success = if (gmsInstalled) {
                    VirtualAppManager.uninstallGms().also { gmsInstalled = false }
                } else {
                    VirtualAppManager.installGms().also { gmsInstalled = it }
                }
                status = if (success) {
                    if (gmsInstalled) "GMS environment enabled" else "GMS environment removed"
                } else {
                    "GMS environment operation failed"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (gmsInstalled) "Disable GMS in virtual space" else "Enable GMS in virtual space")
        }

        Text("Installed apps you can clone", style = MaterialTheme.typography.titleMedium)
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(realApps, key = { it.packageName }) { app ->
                val label = app.loadLabel(context.packageManager).toString()
                Button(
                    onClick = {
                        status = if (VirtualAppManager.cloneExistingApp(app.packageName)) {
                            virtualApps = VirtualAppManager.listVirtualApps()
                            "$label cloned successfully"
                        } else {
                            "Failed to clone $label"
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Clone $label")
                }
            }
        }

        Text("Apps in virtual environment: ${virtualApps.size}", style = MaterialTheme.typography.titleMedium)
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(virtualApps, key = { it.packageName }) { app ->
                val label = app.loadLabel(context.packageManager).toString()
                Button(
                    onClick = {
                        status = if (VirtualAppManager.launchVirtualApp(app.packageName)) {
                            "Launching $label"
                        } else {
                            "Failed to launch $label"
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Launch $label")
                }
            }
        }
        Text(status)
    }
}

@Suppress("DEPRECATION")
private fun loadLaunchableApps(packageManager: android.content.pm.PackageManager): List<ApplicationInfo> =
    packageManager.getInstalledApplications(0)
        .filter { app ->
            packageManager.getLaunchIntentForPackage(app.packageName) != null
        }
