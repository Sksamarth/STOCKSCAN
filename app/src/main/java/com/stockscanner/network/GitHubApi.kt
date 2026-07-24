package com.stockscanner.network

import retrofit2.http.GET

interface GitHubApi {
    @GET("repos/Sksamarth/STOCKSCAN/releases/latest")
    suspend fun getLatestRelease(): GitHubRelease
}

data class GitHubRelease(
    val tag_name: String,
    val html_url: String,
    val assets: List<GitHubAsset>
)

data class GitHubAsset(
    val browser_download_url: String
)
