package com.example.lab09.ui.ModuloPosts

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.lab09.model.PostModel
import com.example.lab09.network.PostApiService
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.unit.sp

@Composable
fun ScreenPosts(navController: NavHostController, servicio: PostApiService) {
    // Lista mutable para almacenar los posts
    val listaPosts = remember { mutableStateListOf<PostModel>() }
    // Estado para manejar el loading
    val isLoading = remember { androidx.compose.runtime.mutableStateOf(true) }

    // Ejecutar la llamada a la API una sola vez al entrar en la composición
    LaunchedEffect(Unit) {
        try {
            val listado = servicio.getUserPosts()
            listaPosts.addAll(listado) // Añade todos los elementos a la lista observable
        } catch (e: Exception) {
            Log.e("API_CALL", "Error al obtener posts: ${e.message}")
            // Aquí podrías mostrar un Toast o un mensaje de error en pantalla
        } finally {
            isLoading.value = false
        }
    }

    if (isLoading.value) {
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Center) {
            CircularProgressIndicator(Modifier.padding(32.dp))
        }
    } else if (listaPosts.isEmpty()) {
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Center) {
            Text("No se encontraron posts.", modifier = Modifier.padding(32.dp))
        }
    } else {
        LazyColumn {
            items(listaPosts) { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate("postsVer/${item.id}") } // Hace que toda la fila sea clickeable
                        .padding(vertical = 12.dp, horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // ID
                    Text(text = item.id.toString(), Modifier.weight(0.1f), textAlign = TextAlign.End, fontSize = 16.sp)
                    Spacer(Modifier.padding(horizontal = 4.dp))
                    // Título
                    Text(text = item.title, Modifier.weight(0.7f), fontSize = 14.sp)
                    // Botón para ver (redundante si la fila es clickeable, pero mantenido según tu lab)
                    IconButton(
                        onClick = {
                            navController.navigate("postsVer/${item.id}")
                            Log.e("POSTS", "ID = ${item.id}")
                        },
                        Modifier.weight(0.1f)
                    ) {
                        Icon(imageVector = Icons.Outlined.Search, contentDescription = "Ver")
                    }
                }
                Divider() // Separador visual entre elementos
            }
        }
    }
}
