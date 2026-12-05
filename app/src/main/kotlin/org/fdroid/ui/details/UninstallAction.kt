package org.fdroid.ui.details

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import org.fdroid.R
import org.fdroid.install.Uninstaller
import org.fdroid.ui.utils.launchSafe

@Composable
fun rememberUninstallAction(item: LoadedAppDetailsItem): () -> Unit {
  val context = LocalContext.current
  val launcher =
    rememberLauncherForActivityResult(StartActivityForResult()) {
      item.actions.onUninstallResult(it)
    }
  var showConfirm by remember { mutableStateOf(false) }
  val intent = item.actions.uninstallIntent
  if (showConfirm && intent != null) {
    AlertDialog(
      onDismissRequest = { showConfirm = false },
      title = { Text(stringResource(R.string.menu_uninstall)) },
      text = { Text(item.name) },
      confirmButton = {
        TextButton(
          onClick = {
            showConfirm = false
            item.actions.onPrivilegedUninstall { launcher.launchSafe(intent) }
          }
        ) {
          Text(stringResource(R.string.menu_uninstall))
        }
      },
      dismissButton = {
        TextButton(onClick = { showConfirm = false }) { Text(stringResource(R.string.cancel)) }
      },
    )
  }
  return {
    if (intent != null) {
      if (Uninstaller.isPrivileged(context)) showConfirm = true else launcher.launchSafe(intent)
    }
  }
}
