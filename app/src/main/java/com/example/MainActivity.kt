package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Source
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.Source
import androidx.compose.material.icons.outlined.Timeline
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.AppLanguage
import com.example.ui.screens.ArchiveHomeScreen
import com.example.ui.screens.DocumentDetailScreen
import com.example.ui.screens.EntitiesScreen
import com.example.ui.screens.EntityDetailScreen
import com.example.ui.screens.SourcesScreen
import com.example.ui.screens.TimelineScreen
import com.example.ui.strings.AppStrings
import com.example.ui.strings.UiStrings
import com.example.ui.theme.EpsteinAktenTheme
import com.example.viewmodel.ArchiveViewModel
import com.example.viewmodel.DetailDestination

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContainer() {
    val context = LocalContext.current
    val viewModel: ArchiveViewModel = viewModel()
    val selectedTab = viewModel.selectedTab
    val currentDetail = viewModel.currentDetail
    val appLanguage by viewModel.appLanguage.collectAsStateWithLifecycle()

    val systemLanguage = LocalConfiguration.current.locales.get(0)?.language ?: "en"
    val isGerman = when (appLanguage) {
        AppLanguage.DE -> true
        AppLanguage.EN -> false
        AppLanguage.SYSTEM -> systemLanguage.equals("de", ignoreCase = true)
    }
    val strings = AppStrings.forLanguage(isGerman)

    if (viewModel.showLanguageDialog) {
        LanguageSelectionDialog(
            currentSelection = appLanguage,
            strings = strings,
            onSelect = { viewModel.setAppLanguage(it) },
            onDismiss = { viewModel.dismissLanguageDialog() }
        )
    }

    if (viewModel.showInfoSheet) {
        ModalBottomSheet(
            onDismissRequest = { viewModel.dismissInfoSheet() },
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ) {
            ArchiveInfoSheetContent(
                viewModel = viewModel,
                strings = strings,
                onShare = {
                    viewModel.shareLink(
                        context = context,
                        title = strings.shareArchiveTitle,
                        urlString = "https://www.courtlistener.com/docket/4355835/giuffre-v-maxwell/",
                        isGerman = isGerman
                    )
                },
                onClose = { viewModel.dismissInfoSheet() }
            )
        }
    }

    Crossfade(
        targetState = currentDetail,
        animationSpec = tween(220),
        label = "detail_transition"
    ) { detail ->
        when (detail) {
            is DetailDestination.Document -> {
                DocumentDetailScreen(
                    document = detail.document,
                    viewModel = viewModel,
                    isGerman = isGerman,
                    onBack = { viewModel.navigateBackDetail() }
                )
            }
            is DetailDestination.Entity -> {
                EntityDetailScreen(
                    entity = detail.entity,
                    viewModel = viewModel,
                    isGerman = isGerman,
                    onBack = { viewModel.navigateBackDetail() }
                )
            }
            null -> {
                Scaffold(
                    bottomBar = {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 0.dp
                        ) {
                            val navItemColors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.onSurface,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            NavigationBarItem(
                                selected = selectedTab == 0,
                                onClick = { viewModel.setSelectedTab(0) },
                                colors = navItemColors,
                                modifier = Modifier.testTag("nav_archive"),
                                icon = {
                                    Icon(
                                        imageVector = if (selectedTab == 0) Icons.Default.Description else Icons.Outlined.Description,
                                        contentDescription = strings.navArchive
                                    )
                                },
                                label = { Text(strings.navArchive) }
                            )
                            NavigationBarItem(
                                selected = selectedTab == 1,
                                onClick = { viewModel.setSelectedTab(1) },
                                colors = navItemColors,
                                modifier = Modifier.testTag("nav_entities"),
                                icon = {
                                    Icon(
                                        imageVector = if (selectedTab == 1) Icons.Default.People else Icons.Outlined.People,
                                        contentDescription = strings.navEntities
                                    )
                                },
                                label = { Text(strings.navEntities) }
                            )
                            NavigationBarItem(
                                selected = selectedTab == 2,
                                onClick = { viewModel.setSelectedTab(2) },
                                colors = navItemColors,
                                modifier = Modifier.testTag("nav_timeline"),
                                icon = {
                                    Icon(
                                        imageVector = if (selectedTab == 2) Icons.Default.Timeline else Icons.Outlined.Timeline,
                                        contentDescription = strings.navTimeline
                                    )
                                },
                                label = { Text(strings.navTimeline) }
                            )
                            NavigationBarItem(
                                selected = selectedTab == 3,
                                onClick = { viewModel.setSelectedTab(3) },
                                colors = navItemColors,
                                modifier = Modifier.testTag("nav_sources"),
                                icon = {
                                    Icon(
                                        imageVector = if (selectedTab == 3) Icons.Default.Source else Icons.Outlined.Source,
                                        contentDescription = strings.navSources
                                    )
                                },
                                label = { Text(strings.navSources) }
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        Crossfade(
                            targetState = selectedTab,
                            animationSpec = tween(180),
                            label = "tab_transition"
                        ) { tab ->
                            when (tab) {
                                0 -> ArchiveHomeScreen(viewModel = viewModel, isGerman = isGerman)
                                1 -> EntitiesScreen(viewModel = viewModel, isGerman = isGerman)
                                2 -> TimelineScreen(viewModel = viewModel, isGerman = isGerman)
                                3 -> SourcesScreen(viewModel = viewModel, isGerman = isGerman)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ArchiveInfoSheetContent(
    viewModel: ArchiveViewModel,
    strings: UiStrings,
    onShare: () -> Unit,
    onClose: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Column {
            Text(
                text = strings.infoSheetTitle,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = strings.infoSheetSubtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        // Archive Overview Stats
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outline)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 14.dp, horizontal = 12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                InfoMetric("${viewModel.totalDocumentsCount}", strings.statsDossiersLabel)
                InfoMetric("${viewModel.totalEntitiesCount}", strings.statsEntitiesLabel)
                InfoMetric("${viewModel.totalTimelineCount}", strings.statsMilestonesLabel)
                InfoMetric("${viewModel.totalPortalsCount}", strings.statsPortalsLabel)
            }
        }

        // Documentary Notice
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = strings.disclaimerTitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = strings.disclaimerBody,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Open Source / Privacy summary
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.VerifiedUser,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = strings.privacyCardTitle,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = strings.privacyCardBody,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onShare,
                modifier = Modifier.weight(1f)
            ) {
                Text(strings.shareCd)
            }
            Button(
                onClick = onClose,
                modifier = Modifier.weight(1f)
            ) {
                Text(strings.closeAction)
            }
        }
    }
}

@Composable
private fun InfoMetric(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun LanguageSelectionDialog(
    currentSelection: AppLanguage,
    strings: UiStrings,
    onSelect: (AppLanguage) -> Unit,
    onDismiss: () -> Unit
) {
    val options = listOf(
        AppLanguage.SYSTEM to strings.languageOptionSystem,
        AppLanguage.DE to strings.languageOptionDe,
        AppLanguage.EN to strings.languageOptionEn
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = strings.languageDialogTitle,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                options.forEach { (option, label) ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelect(option) },
                        shape = RoundedCornerShape(12.dp),
                        color = if (currentSelection == option) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            RadioButton(
                                selected = currentSelection == option,
                                onClick = { onSelect(option) }
                            )
                            Text(
                                text = label,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = if (currentSelection == option) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(strings.closeAction)
            }
        }
    )
}
