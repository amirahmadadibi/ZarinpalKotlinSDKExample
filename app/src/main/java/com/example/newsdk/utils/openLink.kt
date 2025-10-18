package com.example.newsdk.utils

import android.content.Intent
import android.net.Uri

fun openLink(url: String, ctx: android.content.Context) {
    val urlIntent = Intent(
        Intent.ACTION_VIEW,
        Uri.parse(url)
    )
    ctx.startActivity(urlIntent)
}