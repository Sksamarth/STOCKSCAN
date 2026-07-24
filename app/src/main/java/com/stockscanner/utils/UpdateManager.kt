package com.stockscanner.utils

import android.content.Context
import android.content.Intent
import android.net.Uri
import com.stockscanner.BuildConfig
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
            val currentVersion = BuildConfig.VERSION_NAME
            // If the latest tag is not the current version, return the download URL
            if (latest.tag_name != currentVersion) {
                latest.assets.firstOrNull()?.browser_download_url ?: latest.html_url
            } else {
                null
            }
        } catch (e: Exception) {
            android.util.Log.e("UpdateManager", "Check failed: ${e.message}")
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
