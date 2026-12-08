package com.example.util

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.os.Build

data class InstalledTabletApp(
    val packageName: String,
    val appLabel: String,
    val iconBitmap: Bitmap? = null
)

object InstalledAppDiscoveryHelper {

    fun loadLaunchableApps(context: Context): List<InstalledTabletApp> {
        val pm = context.packageManager
        val selfPkg = context.packageName
        val launcherIntent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }
        val resolveInfos = runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                pm.queryIntentActivities(launcherIntent, PackageManager.ResolveInfoFlags.of(0L))
            } else {
                @Suppress("DEPRECATION")
                pm.queryIntentActivities(launcherIntent, 0)
            }
        }.getOrDefault(emptyList())

        val seenPackages = mutableSetOf<String>()
        val results = mutableListOf<InstalledTabletApp>()

        resolveInfos.forEach { info ->
            val pkg = info.activityInfo?.packageName?.trim().orEmpty()
            if (pkg.isBlank() || pkg == selfPkg || !seenPackages.add(pkg)) return@forEach

            val rawLabel = runCatching { info.loadLabel(pm)?.toString().orEmpty() }.getOrDefault("")
            val label = rawLabel.trim().ifBlank { pkg.substringAfterLast('.') }
            val iconBmp = runCatching { drawableToScaledBitmap(info.loadIcon(pm), sizePx = 96) }.getOrNull()

            results.add(
                InstalledTabletApp(
                    packageName = pkg,
                    appLabel = label,
                    iconBitmap = iconBmp
                )
            )
        }

        return results.sortedBy { it.appLabel.lowercase() }
    }

    fun launchInstalledApp(context: Context, packageName: String): Boolean {
        val cleanPkg = packageName.trim()
        if (cleanPkg.isBlank()) return false
        val launchIntent = context.packageManager.getLaunchIntentForPackage(cleanPkg) ?: return false
        launchIntent.addFlags(
            Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        )
        return runCatching {
            context.startActivity(launchIntent)
            true
        }.getOrDefault(false)
    }

    private fun drawableToScaledBitmap(drawable: Drawable?, sizePx: Int): Bitmap? {
        drawable ?: return null
        if (drawable is BitmapDrawable && drawable.bitmap != null) {
            return Bitmap.createScaledBitmap(drawable.bitmap, sizePx, sizePx, true)
        }
        val bmp = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        drawable.setBounds(0, 0, canvas.width, canvas.height)
        drawable.draw(canvas)
        return bmp
    }
}
