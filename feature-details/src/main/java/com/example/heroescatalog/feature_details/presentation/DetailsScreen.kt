package com.example.heroescatalog.feature_details.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.heroescatalog.domain.model.Powerstats
import com.example.heroescatalog.domain.model.Superhero

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(
    viewModel: DetailsViewModel,
    onBackClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val hero = state.hero

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(hero?.name ?: "Loading...") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (hero != null) {
                        IconButton(onClick = viewModel::onFavoriteClick) {
                            Icon(
                                imageVector = if (hero.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Favorite",
                                tint = if (hero.isFavorite) Color.Red else Color.Gray
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        if (state.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (hero != null) {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                AsyncImage(
                    model = hero.imageUrl,
                    contentDescription = hero.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp),
                    contentScale = ContentScale.Crop
                )

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = hero.name,
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = hero.realName,
                                    fontSize = 18.sp,
                                    color = Color.Gray
                                )
                            }
                            // Reusing simple logic for badge or just text
                            Text(
                                text = hero.publisher,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))
                        Text(text = "Powerstats", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        PowerstatsGrid(hero.powerstats)

                        Spacer(modifier = Modifier.height(24.dp))
                        Text(text = "Biography", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = hero.description)

                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = viewModel::onFavoriteClick,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (hero.isFavorite) Color.Gray else MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Text(if (hero.isFavorite) "Remove from Favorites" else "Add to Favorites")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PowerstatsGrid(stats: Powerstats) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        StatRow("Intelligence", stats.intelligence)
        StatRow("Strength", stats.strength)
        StatRow("Speed", stats.speed)
        StatRow("Durability", stats.durability)
        StatRow("Power", stats.power)
        StatRow("Combat", stats.combat)
    }
}

@Composable
fun StatRow(label: String, value: Int) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(text = label, modifier = Modifier.width(100.dp))
        LinearProgressIndicator(
            progress = value / 100f,
            modifier = Modifier
                .weight(1f)
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = value.toString(), fontWeight = FontWeight.Bold)
    }
}
