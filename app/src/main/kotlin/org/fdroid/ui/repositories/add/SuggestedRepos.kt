package org.fdroid.ui.repositories.add

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class SuggestedRepo(
  val name: String,
  val description: String,
  val url: String,
  val fingerprint: String,
) {
  val fetchUri: String
    get() = "$url?fingerprint=$fingerprint"
}

val suggestedRepos =
  listOf(
    SuggestedRepo(
      name = "IzzyOnDroid",
      description = "Open source apps, with APKs taken from the developers' releases",
      url = "https://apt.izzysoft.de/fdroid/repo",
      fingerprint = "3BF0D6ABFEAE2F401707B6D966BE743BF0EEE49C2561B9BA39073711F628937A",
    ),
    SuggestedRepo(
      name = "Guardian Project",
      description = "Privacy and security apps from the Guardian Project",
      url = "https://guardianproject.info/fdroid/repo",
      fingerprint = "B7C2EEFD8DAC7806AF67DFCD92EB18126BC08312A7F2D6F3862E46013C7A6135",
    ),
    SuggestedRepo(
      name = "NewPipe",
      description = "The official NewPipe repository",
      url = "https://archive.newpipe.net/fdroid/repo/",
      fingerprint = "E2402C78F9B97C6C89E97DB914A2751FDA1D02FE2039CC0897A462BDB57E7501",
    ),
    SuggestedRepo(
      name = "Molly (FOSS)",
      description = "Molly, a hardened Signal fork, FOSS build",
      url = "https://molly.im/fdroid/foss/fdroid/repo",
      fingerprint = "5198DAEF37FC23C14D5EE32305B2AF45787BD7DF2034DE33AD302BDB3446DF74",
    ),
  )

@Composable
fun SuggestedRepos(onClick: (SuggestedRepo) -> Unit) {
  Column(verticalArrangement = spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
    Text(text = "Suggested repositories", style = MaterialTheme.typography.titleMedium)
    suggestedRepos.forEach { repo ->
      Card(modifier = Modifier.fillMaxWidth().clickable { onClick(repo) }) {
        Column(modifier = Modifier.padding(12.dp)) {
          Text(text = repo.name, style = MaterialTheme.typography.titleSmall)
          Text(text = repo.description, style = MaterialTheme.typography.bodySmall)
        }
      }
    }
  }
}
