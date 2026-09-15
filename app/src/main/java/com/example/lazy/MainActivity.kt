package com.example.lazy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lazy.ui.theme.LazyTheme

// 1. Modelo de Datos
data class ItemModel(
    val id: Int,
    val title: String,
    val category: String,
    val description: String
)

// 2. Generación de 20 elementos para superar el límite de pantalla
fun getSampleItems(): List<ItemModel> {
    return List(20) { index ->
        ItemModel(
            id = index + 1,
            title = "Elemento #${index + 1}",
            category = "Categoría ${(index % 4) + 1}",
            description = "Descripción del elemento número ${index + 1} para verificar el desplazamiento sin tirones."
        )
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LazyTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LazyLayoutsScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun LazyLayoutsScreen(modifier: Modifier = Modifier) {
    val itemList = getSampleItems()
    val categories = listOf("Todas", "Categoría 1", "Categoría 2", "Categoría 3", "Categoría 4")

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Sección Horizontal (LazyRow)
        item {
            Text(
                text = "Categorías",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(categories) { category ->
                    CategoryChip(category = category)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Lista Principal",
                style = MaterialTheme.typography.titleMedium
            )
        }

        // Sección Vertical (LazyColumn items)
        items(
            items = itemList,
            key = { item -> item.id }
        ) { item ->
            ItemCard(item = item)
        }
    }
}

@Composable
fun CategoryChip(category: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = category,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun ItemCard(item: ItemModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = item.category,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LazyLayoutsPreview() {
    LazyTheme {
        LazyLayoutsScreen()
    }
}