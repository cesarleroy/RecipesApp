# App de Recetas 🍽️
Aplicación Android desarrollada con **Jetpack Compose** para la Unidad 4 del curso.

## Características
* **NavHost con rutas selladas**: Configuración de `NavHost` con dos rutas (`home` y `detail/{recetaId}`) usando una `sealed class Rutas` para tipado seguro y navegación predecible.
* **Paso de argumentos en navegación**: Al hacer clic en una receta, se pasa el `recetaId` como argumento de ruta; la pantalla de detalle lo recupera vía `backStackEntry.arguments` y resuelve el objeto completo en el `ViewModel`.
* **ViewModel con StateFlow**: `RecetasViewModel` expone dos flujos: `recetas` (lista completa) y `recetaSeleccionada` (receta activa), permitiendo que ambas pantallas reacten al estado sin acoplamiento directo.
* **Patrón MVVM**: La lógica de selección y resolución de datos vive en el `ViewModel`, manteniendo las pantallas como puras funciones de composición del estado.
* **UI con Material 3**: Tarjetas adaptables con `LazyColumn`, chips de metadatos, lista de ingredientes con bullets y pasos numerados con círculos de color primario.

## 📄 Archivos principales
* [MainActivity.kt](app/src/main/java/com/example/recipeapp/MainActivity.kt) — Punto de entrada, configura el tema y monta el NavHost
* [RecipesViewModel.kt](app/src/main/java/com/example/recipeapp/viewmodel/RecipesViewModel.kt) — Lógica de negocio con StateFlow y selección de receta
* [RecipesNavHost.kt](app/src/main/java/com/example/recipeapp/navigation/RecipesNavHost.kt) — Configuración del NavHost y rutas selladas
* [RecipesListScreen.kt](app/src/main/java/com/example/recipeapp/ui/home/RecipesListScreen.kt) — Pantalla Home con LazyColumn y tarjetas de recetas
* [RecipeDetailScreen.kt](app/src/main/java/com/example/recipeapp/ui/detail/RecipeDetailScreen.kt) — Pantalla de detalle con ingredientes y pasos de preparación
* [Recipe.kt](app/src/main/java/com/example/recipeapp/data/Recipe.kt) — Data class y datos de muestra (6 recetas mexicanas)

## 📄 Aplicación
La aplicación completa (ya compilada) se encuentra en el siguiente archivo:
* [APK](./assets/recipes_app.apk)

## 📸 Vista Previa
> ![Preview](./assets/recipesapp_preview.gif)

## 🛠️ Tecnologías
* Kotlin
* Jetpack Compose (StateFlow, ViewModel, LazyColumn)
* Navigation Compose (NavHost, navArgument)
* Material Design 3
* MVVM

---
*Programación de Dispositivos Móviles 5CV51*

*Carmona González César Leroy - IPN UPIICSA*
