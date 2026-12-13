package ru.blood.app

import android.content.Intent
import android.net.Uri
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

private data class BloodRelease(val version: String, val pageUrl: String)

@Composable
internal fun UpdateNotice() {
    val context = LocalContext.current
    var release by remember { mutableStateOf<BloodRelease?>(null) }

    LaunchedEffect(Unit) {
        val installedVersion = context.packageManager
            .getPackageInfo(context.packageName, 0).versionName ?: "1.0.0"
        release = withContext(Dispatchers.IO) {
            findNewRelease(installedVersion)
        }
    }

    release?.let { available ->
        AlertDialog(
            onDismissRequest = { release = null },
            title = { Text("Доступно обновление BLOOD") },
            text = { Text("Найдена версия ${available.version}. Открой страницу релиза, чтобы скачать APK.") },
            confirmButton = {
                TextButton(onClick = {
                    release = null
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(available.pageUrl)))
                }) { Text("Скачать") }
            },
            dismissButton = {
                TextButton(onClick = { release = null }) { Text("Позже") }
            }
        )
    }
}

private fun findNewRelease(installedVersion: String): BloodRelease? {
    val connection = URL("https://api.github.com/repos/stevenquestore-lgtm/blood/releases/latest")
        .openConnection() as HttpURLConnection
    return try {
        connection.connectTimeout = 8000
        connection.readTimeout = 8000
        connection.setRequestProperty("Accept", "application/vnd.github+json")
        connection.setRequestProperty("User-Agent", "BLOOD-Android-App")
        if (connection.responseCode != HttpURLConnection.HTTP_OK) return null

        val json = JSONObject(connection.inputStream.bufferedReader().use { it.readText() })
        if (json.optBoolean("draft", true) || json.optBoolean("prerelease", true)) return null

        val tag = json.optString("tag_name").removePrefix("v")
        val page = json.optString("html_url")
        if (tag.isBlank() || page.isBlank() || compareVersions(tag, installedVersion) <= 0) null
        else BloodRelease(tag, page)
    } catch (_: Exception) {
        null
    } finally {
        connection.disconnect()
    }
}

private fun compareVersions(left: String, right: String): Int {
    val a = left.split(".").map { it.toIntOrNull() ?: 0 }
    val b = right.split(".").map { it.toIntOrNull() ?: 0 }
    for (index in 0 until maxOf(a.size, b.size)) {
        val comparison = a.getOrElse(index) { 0 }.compareTo(b.getOrElse(index) { 0 })
        if (comparison != 0) return comparison
    }
    return 0
}
