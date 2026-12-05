package org.fdroid.install

import android.content.Context

/** Uninstalls apps with the selected install method (root or Shizuku). */
object Uninstaller {

  private val packageNameRegex = Regex("[A-Za-z0-9_.]+")

  fun isPrivileged(context: Context): Boolean =
    ShizukuInstaller.isEnabled(context) || RootInstaller.isEnabled(context)

  /** Returns null on success, otherwise an error message. */
  suspend fun uninstall(context: Context, packageName: String): String? {
    if (!packageNameRegex.matches(packageName)) return "Invalid package name"
    return if (ShizukuInstaller.isEnabled(context)) {
      ShizukuInstaller.uninstall(packageName)
    } else {
      RootInstaller.uninstall(packageName)
    }
  }
}
