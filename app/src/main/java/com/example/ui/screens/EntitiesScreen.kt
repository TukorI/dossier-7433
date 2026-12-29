package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.ArchiveEntity
import com.example.data.model.EntityKind
import com.example.viewmodel.ArchiveViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntitiesScreen(viewModel: ArchiveViewModel) {
    val context = LocalContext.current
    val entities = viewModel.entities

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "TRUE CRIME DOSSIERS",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFFE85D5D)
                        )
                        Text(
                            text = "Beschuldigte, Zeugen, Orte & Akteure im Fokus",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF2D1114),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE85D5D).copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Warning, contentDescription = null, tint = Color(0xFFE85D5D))
                            Text(
                                text = "Forensischer True-Crime Modus",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFF2F4F8)
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Visuelle Fallstudie im markanten Noir-Stil mit rot eingefärbten Porträts und Beweismittel-Dossiers.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFD4CCBC)
                        )
                    }
                }
            }

            items(entities, key = { it.id }) { entity ->
                TrueCrimeEntityCard(
                    entity = entity,
                    onClick = { viewModel.openEntityDetail(entity) },
                    onOpenUrl = { url -> viewModel.openExternalUrl(context, url) }
                )
            }
        }
    }
}

@Composable
fun TrueCrimeEntityCard(
    entity: ArchiveEntity,
    onClick: () -> Unit,
    onOpenUrl: (String) -> Unit
) {
    val isInspection = LocalInspectionMode.current
    val previewPainter = if (isInspection) painterResource(R.drawable.img_archive_hero) else null

    val imageRes = when (entity.id) {
        "ent_epstein" -> R.drawable.img_suspect_epstein
        "ent_maxwell" -> R.drawable.img_suspect_maxwell
        "ent_prince_andrew" -> R.drawable.img_suspect_andrew
        "ent_giuffre" -> R.drawable.img_suspect_giuffre
        else -> null
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF141214)
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE85D5D).copy(alpha = 0.4f))
    ) {
        Column {
            if (imageRes != null) {
                // Portrait image for persons
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                ) {
                    AsyncImage(
                        model = imageRes,
                        contentDescription = entity.name,
                        placeholder = previewPainter,
                        error = previewPainter,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color(0xFF5A141A).copy(alpha = 0.6f),
                                        Color(0xFF141214)
                                    )
                                )
                            )
                    )

                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp),
                        shape = RoundedCornerShape(6.dp),
                        color = Color(0xFFE85D5D)
                    ) {
                        Text(
                            text = entity.kind.labelDe.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Text(
                            text = entity.roleSummary.uppercase(),
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFFFF8A8A),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = entity.name,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }
                }
            } else {
                // Evidence / Location / Geopolitical dossier header banner for non-persons
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF5A141A),
                                    Color(0xFF2D1114),
                                    Color(0xFF141214)
                                )
                            )
                        )
                ) {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp),
                        shape = RoundedCornerShape(6.dp),
                        color = Color(0xFFE85D5D)
                    ) {
                        Text(
                            text = entity.kind.labelDe.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }

                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                    ) {
                        Text(
                            text = entity.roleSummary.uppercase(),
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFFFF8A8A),
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = entity.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = entity.contextDescription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFE3DDD0)
                )

                if (entity.keyAliasesOrCodes.isNotEmpty()) {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        entity.keyAliasesOrCodes.forEach { alias ->
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = Color(0xFF2E1A1D)
                            ) {
                                Text(
                                    text = alias,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFFFB3B3),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))
                HorizontalDivider(color = Color(0xFF3D2125))
                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "GERICHTSAKTEN VERIFIZIERT",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF9BAAC0),
                        fontFamily = FontFamily.Monospace
                    )
                    if (entity.externalLinks.isNotEmpty()) {
                        TextButton(
                            onClick = { onOpenUrl(entity.externalLinks.first().url) },
                            colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFFE85D5D))
                        ) {
                            Icon(imageVector = Icons.Default.OpenInNew, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "Akte öffnen", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
