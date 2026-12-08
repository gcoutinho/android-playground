package com.playground.android.topics.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.playground.android.topics.common.TopicDemoScaffold

/**
 * Interview point: NavHost + rememberNavController own the back stack. Routes can be
 * strings or type-safe (@Serializable). Arguments restore with saved state; system Back
 * pops the graph. Nested inside this topic — the playground Back still exits the topic.
 */
@Composable
fun NavigationComposeScreen() {
    TopicDemoScaffold(
        description = "Mini NavHost. Open detail pushes onto the back stack; Pop removes it. " +
            "Interview topics: nested graphs, SavedStateHandle, launchSingleTop, " +
            "and process-death restoration. Prefer typed routes in production apps.",
    ) {
        val navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.fillMaxWidth(),
        ) {
            composable("home") {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(8.dp),
                ) {
                    Text("Home route", style = MaterialTheme.typography.titleMedium)
                    Button(onClick = { navController.navigate("detail/42") }) {
                        Text("Open detail #42")
                    }
                }
            }
            composable(
                route = "detail/{itemId}",
                arguments = listOf(navArgument("itemId") { type = NavType.StringType }),
            ) { entry ->
                val itemId = entry.arguments?.getString("itemId")
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(8.dp),
                ) {
                    Text(
                        "Detail itemId=$itemId",
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Button(onClick = { navController.popBackStack() }) {
                        Text("Pop back stack")
                    }
                }
            }
        }
    }
}
