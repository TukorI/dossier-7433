package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
import com.example.viewmodel.ArchiveViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntityDetailScreen(
    entity: ArchiveEntity,
    viewModel: ArchiveViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val isInspection = LocalInspectionMode.current
    val previewPainter = if (isInspection) painterResource(R.drawable.img_archive_hero) else null

    val imageRes = when (entity.id) {
        "ent_epstein" -> R.drawable.img_suspect_epstein
        "ent_maxwell" -> R.drawable.img_suspect_maxwell
        "ent_prince_andrew" -> R.drawable.img_suspect_andrew
        "ent_giuffre" -> R.drawable.img_suspect_giuffre
        else -> null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = entity.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFF8A8A)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Zurück", tint = Color.White)
                    }
                },
                actions = {
                    val firstUrl = entity.externalLinks.firstOrNull()?.url ?: "https://www.courtlistener.com/"
                    IconButton(onClick = { viewModel.shareLink(context, entity.name, firstUrl) }) {
                        Icon(imageVector = Icons.Default.Share, contentDescription = "Teilen", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF141214))
            )
        },
        containerColor = Color(0xFF0F0E10)
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hero Header Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF141214)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE85D5D).copy(alpha = 0.5f))
                ) {
                    Column {
                        if (imageRes != null) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(280.dp)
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
                                                    Color(0xFF5A141A).copy(alpha = 0.65f),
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
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = entity.name,
                                        style = MaterialTheme.typography.headlineMedium,
                                        fontWeight = FontWeight.Black,
                                        color = Color.White
                                    )
                                }
                            }
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp)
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
                                        style = MaterialTheme.typography.headlineSmall,
                                        fontWeight = FontWeight.Black,
                                        color = Color.White
                                    )
                                }
                            }
                        }

                        // Dossier Details
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "DOSSIER & AKTENANALYSE",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFE85D5D),
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )

                            Text(
                                text = entity.contextDescription,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFFE3DDD0)
                            )

                            if (entity.keyAliasesOrCodes.isNotEmpty()) {
                                Text(
                                    text = "Aliase & Gerichtskennungen:",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color(0xFF9BAAC0),
                                    fontWeight = FontWeight.Bold
                                )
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
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Primary Sources Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF141214)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE85D5D).copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Gavel, contentDescription = null, tint = Color(0xFFE85D5D))
                            Text(
                                text = "Verifizierte Primärquellen & Dockets",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        entity.externalLinks.forEach { link ->
                            OutlinedButton(
                                onClick = { viewModel.openExternalUrl(context, link.url) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = Color(0xFF1D1517),
                                    contentColor = Color.White
                                ),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFE85D5D).copy(alpha = 0.4f))
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = link.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = Color(0xFFFFEFEF),
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = link.publisher,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFFE85D5D)
                                        )
                                    }
                                    Icon(imageVector = Icons.Default.OpenInNew, contentDescription = null, tint = Color(0xFFE85D5D))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
