package com.example.cocktails

sealed class View(val route: String) {
    object CocktailView: View("cocktailView")
    object DrinkDetailView: View("drinkDetailView")
}