package com.example.apprecetas
import androidx.lifecycle.ViewModel

// 1. El Molde de la Receta
// Aquí definimos qué datos lleva cada platillo.
data class Receta(
    val id: Int,
    val nombre: String,
    val descripcionBreve: String,
    val preparacion: String,
    val colorFondo: Long
)

// 2. El Cerebro (ViewModel)
// Este se encarga de guardar la lista y buscar la receta correcta cuando le damos clic a una.
class RecetasViewModel : ViewModel() {

    // Nuestra base de datos simulada
    val listaRecetas = listOf(
        Receta(
            id = 1,
            nombre = "TACOS AL PASTOR",
            descripcionBreve = "Una explosión mexicana 🌮",
            preparacion = "1. Marina la carne con achiote.\n2. Cocina en el trompo.\n3. Sirve con piña, cilantro y cebolla en tortilla de maíz.",
            colorFondo = 0xFFFF4081 // Rosa Chicle
        ),
        Receta(
            id = 2,
            nombre = "PIZZA MARGARITA",
            descripcionBreve = "El clásico italiano 🍕",
            preparacion = "1. Amasa la base.\n2. Unta salsa de tomate fresco.\n3. Agrega mozzarella y hornea.\n4. Decora con albahaca fresca.",
            colorFondo = 0xFF00E5FF // Cian Eléctrico
        ),
        Receta(
            id = 3,
            nombre = "SUSHI ROLL",
            descripcionBreve = "Elegancia japonesa 🍣",
            preparacion = "1. Prepara el arroz con vinagre.\n2. Extiende sobre el alga nori.\n3. Rellena con salmón y aguacate.\n4. Enrolla y corta en 8 piezas.",
            colorFondo = 0xFFFFEB3B // Amarillo Canario
        ),
        Receta(
            id = 4,
            nombre = "HAMBURGUESA RETRO",
            descripcionBreve = "Jugo y sabor clásico 🍔",
            preparacion = "1. Sazona la carne y cocina a la plancha.\n2. Derrite queso cheddar encima.\n3. Tuesta el pan.\n4. Arma con lechuga, tomate y aderezos.",
            colorFondo = 0xFFB2FF59 // Verde Neón
        )
    )

    // Obtener la receta específica pasando el ID
    fun obtenerReceta(id: Int): Receta? {
        return listaRecetas.find { it.id == id }
    }
}