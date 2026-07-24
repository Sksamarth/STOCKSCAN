package com.stockscanner.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import com.stockscanner.network.GitHubApi
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UpdateManager @Inject constructor(
    private val api: GitHubApi,
    @ApplicationContext private val context: Context
) {
    suspend fun checkForUpdates(): String? {
        return try {
            val latest = api.getLatestRelease()
            val currentVersion = "1.0" // Hardcoded for now, should use BuildConfig
            if (latest.tag_name != currentVersion) {
                latest.assets.firstOrNull()?.browser_download_url ?: latest.html_url
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    fun openUpdateLink(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }
}
