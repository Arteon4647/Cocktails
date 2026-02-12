package com.example.cocktails

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter

@Composable
fun CocktailView(modifier: Modifier = Modifier,
                 viewState: MainViewModel.CocktailState,
                 navigateToDrinkDetailView: (Drink) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        when {
            viewState.error != null -> {
                Text("ERROR")
            }

            else -> {
                DrinksView(viewState.list, navigateToDrinkDetailView)
            }
        }
    }
}

@Composable
fun DrinksView(drinks: List<Drink>, navigateToDrinkDetailView: (Drink) -> Unit) {
    LazyVerticalGrid(
        GridCells.Fixed(3),
        modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()
    ) {
        items(drinks) { drink ->
            OneDrink(drink, navigateToDrinkDetailView)
        }
    }
}

@Composable
fun OneDrink(drink: Drink, navigateToDrinkDetailView:(Drink) -> Unit) {
    Column(
        modifier = Modifier
            .clickable{navigateToDrinkDetailView(drink)}
            .padding(6.dp)
            .border(width = 1.dp, color = Color.Gray, shape = RectangleShape)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = drink.strDrink, color = Color.Black, fontWeight = FontWeight.Bold)
        Image(
            painter = rememberAsyncImagePainter(drink.strDrinkThumb),
            contentDescription = "Drink image",
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
        )
        Text(text = drink.strInstructions,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis)
    }
}