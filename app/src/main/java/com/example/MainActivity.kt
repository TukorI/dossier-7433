package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.*
import com.example.ui.theme.EpsteinAktenTheme
import com.example.viewmodel.ArchiveViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EpsteinAktenTheme {
                MainContainer()
            }
        }
    }
}

@Composable
fun MainContainer() {
    val viewModel: ArchiveViewModel = viewModel()
    val selectedTab = viewModel.selectedTab
    val activeDoc = viewModel.activeDocumentDetail
    val activeEntity = viewModel.activeEntityDetail

    when {
        activeDoc != null -> {
            DocumentDetailScreen(
                document = activeDoc,
                viewModel = viewModel,
                onBack = { viewModel.closeDocumentDetail() }
            )
        }
        activeEntity != null -> {
            EntityDetailScreen(
                entity = activeEntity,
                viewModel = viewModel,
                onBack = { viewModel.closeEntityDetail() }
            )
        }
        else -> {
            Scaffold(
                bottomBar = {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        tonalElevation = 8.dp
                    ) {
                        NavigationBarItem(
                            selected = selectedTab == 0,
                            onClick = { viewModel.setSelectedTab(0) },
                            icon = {
                                Icon(
                                    imageVector = if (selectedTab == 0) Icons.Default.Description else Icons.Outlined.Description,
                                    contentDescription = "Archiv"
                                )
                            },
                            label = { Text("Archiv") }
                        )
                        NavigationBarItem(
                            selected = selectedTab == 1,
                            onClick = { viewModel.setSelectedTab(1) },
                            icon = {
                                Icon(
                                    imageVector = if (selectedTab == 1) Icons.Default.People else Icons.Outlined.People,
                                    contentDescription = "Personen"
                                )
                            },
                            label = { Text("Personen") }
                        )
                        NavigationBarItem(
                            selected = selectedTab == 2,
                            onClick = { viewModel.setSelectedTab(2) },
                            icon = {
                                Icon(
                                    imageVector = if (selectedTab == 2) Icons.Default.Timeline else Icons.Outlined.Timeline,
                                    contentDescription = "Zeitstrahl"
                                )
                            },
                            label = { Text("Zeitstrahl") }
                        )
                        NavigationBarItem(
                            selected = selectedTab == 3,
                            onClick = { viewModel.setSelectedTab(3) },
                            icon = {
                                Icon(
                                    imageVector = if (selectedTab == 3) Icons.Default.Source else Icons.Outlined.Source,
                                    contentDescription = "Quellen"
                                )
                            },
                            label = { Text("Quellen") }
                        )
                    }
                }
            ) { innerPadding ->
                Box(modifier = Modifier.padding(innerPadding)) {
                    when (selectedTab) {
                        0 -> ArchiveHomeScreen(viewModel)
                        1 -> EntitiesScreen(viewModel)
                        2 -> TimelineScreen(viewModel)
                        3 -> SourcesScreen(viewModel)
                    }
                }
            }
        }
    }
}
