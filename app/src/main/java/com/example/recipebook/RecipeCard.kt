package com.example.recipebook

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recipebook.ui.theme.RecipeBookTheme

@Composable
fun RecipeCard(recipe: Recipe, modifier: Modifier = Modifier) {
    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(recipe.imageRecipe),
            contentDescription = "Image of the recipe",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        )
        Text(
            text = recipe.name,
            fontWeight = FontWeight.Bold,
            modifier = modifier.padding(10.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RecipeCardPreview(){
    RecipeBookTheme {
        RecipeCard(
            recipe = Recipe(
                name = "Tomato sauce Pasta",
                imageRecipe = R.drawable.tomato_sauce_pasta,
                duration = "30 mins",
                ingredientsList = listOf("Pasta", "Tomato Sauce", "Ground beef"),
                tools = listOf("Pan", "Pot"),
                steps = listOf("Step 1: Boil the pasta","Step 2: Cook the beef and add the sauce", "Step 3: Combine both pasta and the sauce")
            )
        )
    }
}