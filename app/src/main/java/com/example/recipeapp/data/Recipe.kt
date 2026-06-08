package com.example.recipeapp.data

data class Recipe(
    val id: Int,
    val name: String,
    val description: String,
    val ingredients: List<String>,
    val steps: List<String>,
    val time: Int,
    val emoji: String
)

val recipesSample = listOf(
    Recipe(
        id = 1,
        name = "Tacos al Pastor",
        description = "Clásico de la cocina callejera mexicana, marinado en achiote y piña.",
        ingredients = listOf(
            "500g carne de cerdo en filetes",
            "3 chiles guajillo",
            "2 chiles ancho",
            "1/4 de piña",
            "Achiote al gusto",
            "Tortillas de maíz",
            "Cebolla y cilantro"
        ),
        steps = listOf(
            "Tostar y remojar los chiles en agua caliente por 20 minutos.",
            "Licuar los chiles con el achiote, vinagre, ajo y sal.",
            "Marinar la carne con la mezcla por al menos 2 horas.",
            "Asar la carne en comal o sartén a fuego alto.",
            "Servir en tortillas con piña, cebolla y cilantro."
        ),
        time = 150,
        emoji = "🌮"
    ),
    Recipe(
        id = 2,
        name = "Pozole Rojo",
        description = "Caldo tradicional mexicano hecho con maíz cacahuazintle.",
        ingredients = listOf(
            "1kg de espinazo o cabeza de cerdo",
            "500g maíz cacahuazintle precocido",
            "4 chiles guajillo",
            "2 chiles ancho",
            "3 dientes de ajo",
            "Orégano, sal al gusto",
            "Tostadas, lechuga, rábanos para acompañar"
        ),
        steps = listOf(
            "Cocer la carne en agua con sal y ajo hasta que esté suave.",
            "Desmenuzar la carne y reservar el caldo.",
            "Tostar los chiles, remojar y licuar con ajo.",
            "Colar la salsa y freírla en una olla con un poco de aceite.",
            "Agregar el caldo, la carne y el maíz. Hervir 20 minutos.",
            "Servir con tostadas, lechuga, rábano y orégano."
        ),
        time = 120,
        emoji = "🍲"
    ),
    Recipe(
        id = 3,
        name = "Chiles en Nogada",
        description = "Chiles rellenos de picadillo, cubierto en nogada y granadas.",
        ingredients = listOf(
            "6 chiles poblanos",
            "300g carne molida mixta",
            "1 durazno picado",
            "1 pera picada",
            "50g pasas",
            "200g nuez de castilla",
            "200ml crema",
            "Perejil y granada para decorar"
        ),
        steps = listOf(
            "Asar los chiles, pelarlos y hacer una abertura para rellenar.",
            "Sofreír la carne con jitomate, cebolla y ajo.",
            "Agregar las frutas y pasas al picadillo, sazonar.",
            "Rellenar los chiles con el picadillo.",
            "Licuar la nuez con la crema y queso de cabra para la nogada.",
            "Servir bañados en nogada con granada y perejil."
        ),
        time = 90,
        emoji = "🫑"
    ),
    Recipe(
        id = 4,
        name = "Enchiladas Verdes",
        description = "Tortillas con pollo desmenuzado bañadas en salsa verde y servidas con crema.",
        ingredients = listOf(
            "12 tortillas de maíz",
            "2 pechugas de pollo cocidas y desmenuzadas",
            "500g tomate verde",
            "2 chiles serrano",
            "1/4 de cebolla",
            "2 dientes de ajo",
            "Crema y queso fresco al gusto"
        ),
        steps = listOf(
            "Cocer los tomates y chiles en agua hasta suavizar.",
            "Licuar con cebolla, ajo y cilantro. Sazonar.",
            "Freír la salsa en aceite caliente 5 minutos.",
            "Pasar las tortillas por aceite caliente.",
            "Rellenar con pollo y doblar.",
            "Bañar con la salsa verde y agregar crema y queso."
        ),
        time = 45,
        emoji = "🌮"
    ),
    Recipe(
        id = 5,
        name = "Tamales de Rajas",
        description = "Masa de maíz suave rellena de rajas con queso y chile poblano.",
        ingredients = listOf(
            "1kg masa para tamales",
            "200g manteca de cerdo",
            "4 chiles poblanos asados y en rajas",
            "200g queso Oaxaca",
            "Hojas de maíz remojadas",
            "Sal y caldo de pollo al gusto"
        ),
        steps = listOf(
            "Batir la manteca hasta que esté esponjosa.",
            "Mezclar con la masa y el caldo poco a poco hasta conseguir consistencia suave.",
            "Extender masa en hojas de maíz.",
            "Poner rajas de chile y queso en el centro.",
            "Cerrar el tamal y doblar la hoja.",
            "Cocer al vapor por 1 hora o hasta que la masa se despegue de la hoja."
        ),
        time = 120,
        emoji = "🫔"
    ),
    Recipe(
        id = 6,
        name = "Sopa de Lima",
        description = "Caldo yucateco con pollo, tortilla frita y un toque de lima.",
        ingredients = listOf(
            "2 pechugas de pollo",
            "2 limas yucatecas (o limones)",
            "1 jitomate",
            "1/4 de cebolla",
            "Chile dulce al gusto",
            "Tortillas en tiras y fritas",
            "Cilantro y sal"
        ),
        steps = listOf(
            "Cocer el pollo con ajo, cebolla, sal y una lima partida.",
            "Desmenuzar el pollo y reservar el caldo.",
            "Sofreír jitomate, cebolla y chile en aceite.",
            "Agregar el caldo y el pollo desmenuzado.",
            "Exprimir el jugo de lima al servir.",
            "Acompañar con tiras de tortilla frita y cilantro."
        ),
        time = 60,
        emoji = "🍋"
    )
)
