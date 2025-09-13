package com.eric.githubclone

import android.os.*
import androidx.activity.*
import androidx.activity.compose.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import com.eric.githubclone.ui.theme.*

class MainActivity: ComponentActivity() {
    val fakeList = listOf(
        Issue("Issue 1", "2023-10-01", IssueStatus.OPEN),
        Issue("Issue 2", "2023-10-02", IssueStatus.CLOSED),
        Issue("Issue 3", "2023-10-03", IssueStatus.ALL),
        Issue("Issue 4", "2023-10-04", IssueStatus.OPEN),
        Issue("Issue 5", "2023-10-05", IssueStatus.CLOSED),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GithubCloneTheme {
                IssuesScreen(fakeList)
            }
        }
    }
}

@Composable
fun IssuesScreen(fakeList: List<Issue>) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(fakeList) { issue ->
                    IssueCard(issue = issue)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }

}

@Preview
@Composable
fun IssuesScreenPreview() {
    val fakeList = listOf(
        Issue("Issue 1", "2023-10-01", IssueStatus.OPEN),
        Issue("Issue 2", "2023-10-02", IssueStatus.CLOSED),
        Issue("Issue 3", "2023-10-03", IssueStatus.ALL),
        Issue("Issue 4", "2023-10-04", IssueStatus.OPEN),
        Issue("Issue 5", "2023-10-05", IssueStatus.CLOSED),
    )
    GithubCloneTheme {
        IssuesScreen(fakeList)
    }
}

@Composable fun IssueCard(
    issue: Issue,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.surfaceVariant,
                shape = MaterialTheme.shapes.medium
            ).padding(8.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Icon(
            painter = painterResource(R.drawable.checked),
            tint = MaterialTheme.colorScheme.onSurface,
            contentDescription = null
        )
        Column(
            modifier = Modifier.padding(start = 8.dp)
        ) {
            Text(
                text = issue.name,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "NONE",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = issue.createdAt,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(
            text = issue.status.name,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .align(Alignment.Top)
                .weight(1f)
                .wrapContentWidth(Alignment.End)
        )
    }
}

data class Issue(
    val name: String,
    val createdAt: String,
    val status: IssueStatus,
)

enum class IssueStatus {
    OPEN, CLOSED, ALL
}
