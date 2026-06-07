package com.example.apprecetas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFFF9800)
                ) {
                    AppNavegacion()
                }
            }
        }
    }
}

@Composable
fun AppNavegacion(viewModel: RecetasViewModel = viewModel()) {
    // Navigation Controller. El GPS de nuestra app.
    val navController = rememberNavController()

    // NavHost con dos rutas ("Home" y "Detail")
    NavHost(navController = navController, startDestination = "home") {

        // --- RUTA 1: HOME (Lista de Recetas) ---
        composable("home") {
            PantallaHome(viewModel, onRecetaClick = { idReceta ->
                // [RÚBRICA]: Navegar pasando un argumento (el ID)
                navController.navigate("detalle/$idReceta")
            })
        }

        // --- RUTA 2: DETALLE (Receta seleccionada) ---
        composable(
            route = "detalle/{recetaId}",
            arguments = listOf(navArgument("recetaId") { type = NavType.IntType })
        ) { backStackEntry ->
            // Extraemos el ID que nos mandaron por la ruta
            val recetaId = backStackEntry.arguments?.getInt("recetaId") ?: 0
            // Usamos el ViewModel para buscar la receta exacta
            val recetaSeleccionada = viewModel.obtenerReceta(recetaId)

            PantallaDetalle(
                receta = recetaSeleccionada,
                onVolverClick = { navController.popBackStack() } // Botón de regreso
            )
        }
    }
}

@Composable
fun PantallaHome(viewModel: RecetasViewModel, onRecetaClick: (Int) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "¡MENÚ POP!",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Black,
            color = Color.Black,
            modifier = Modifier.padding(top = 16.dp, bottom = 24.dp)
        )

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(viewModel.listaRecetas) { receta ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable { onRecetaClick(receta.id) }, // ¡Click para navegar!
                    shape = RoundedCornerShape(0.dp), // Cuadrado tipo viñeta
                    border = BorderStroke(4.dp, Color.Black), // Borde grueso
                    colors = CardDefaults.cardColors(containerColor = Color(receta.colorFondo)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = receta.nombre,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = receta.descripcionBreve,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PantallaDetalle(receta: Receta?, onVolverClick: () -> Unit) {
    if (receta == null) return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(receta.colorFondo))
            .padding(24.dp)
    ) {
        Button(
            onClick = onVolverClick,
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            border = BorderStroke(3.dp, Color.Black),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("⬅ VOLVER", fontWeight = FontWeight.Black, color = Color.Black)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(0.dp),
            border = BorderStroke(5.dp, Color.Black),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = receta.nombre,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Black,
                    color = Color.Black
                )

                Divider(color = Color.Black, thickness = 3.dp, modifier = Modifier.padding(vertical = 12.dp))

                Text(
                    text = "PREPARACIÓN:",
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = receta.preparacion,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.DarkGray
                )
            }
        }
    }
}