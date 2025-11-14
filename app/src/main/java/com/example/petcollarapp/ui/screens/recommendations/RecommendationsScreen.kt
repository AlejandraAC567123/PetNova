package com.example.petcollarapp.ui.screens.recommendations

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.petcollarapp.data.local.entities.Recommendation
import com.example.petcollarapp.ui.viewmodels.RecommendationsViewModel

@Composable
fun RecommendationsScreen(vm: RecommendationsViewModel) {
    val recs by vm.recs.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Recomendaciones", style = MaterialTheme.typography.h6)
        Spacer(Modifier.height(8.dp))
        LazyColumn {
            items(recs.size) { idx ->
                val r = recs[idx]
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(r.title, style = MaterialTheme.typography.subtitle1)
                        Spacer(Modifier.height(4.dp))
                        Text(r.content)
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { vm.refresh() }) { Text("Actualizar") }
    }
}
