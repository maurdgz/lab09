package com.example.lab09.ui.ModuloPosts

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.lab09.model.PostModel
import com.example.lab09.network.PostApiService
import androidx.compose.foundation.layout.Box

@Composable
fun ScreenPost(navController: NavHostController, servicio: PostApiService, id: Int) {
    // Estado para un solo post, inicialmente nulo
    var post by remember { mutableStateOf<PostModel?>(null) }
    // Estado para manejar el loading
    val isLoading = remember { mutableStateOf(true) }

    // Ejecutar la llamada a la API para obtener el detalle del post por ID
    LaunchedEffect(Unit) {
        try {
            val xpost = servicio.getUserPostById(id)
            post = xpost
        } catch (e: Exception) {
            // Manejo de error si el post no se encuentra
            post = null
        } finally {
            isLoading.value = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        if (isLoading.value) {
            CircularProgressIndicator()
        } else if (post != null) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text("Detalle del Post", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(16.dp))

                // Campo ID
                OutlinedTextField(
                    value = post!!.id.toString(),
                    onValueChange = {},
                    label = { Text("ID") },
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Campo UserID
                OutlinedTextField(
                    value = post!!.userId.toString(),
                    onValueChange = {},
                    label = { Text("User ID") },
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Campo Título
                OutlinedTextField(
                    value = post!!.title,
                    onValueChange = {},
                    label = { Text("Título") },
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Campo Body
                OutlinedTextField(
                    value = post!!.body,
                    onValueChange = {},
                    label = { Text("Contenido") },
                    readOnly = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )
            }
        } else {
            // Mensaje si no se encuentra el post
            Text("Error: Post con ID $id no encontrado o problema de red.", color = MaterialTheme.colorScheme.error)
        }
    }
}
