package com.example.recipebook

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipebook.ui.theme.RecipeBookTheme

@Composable
fun RecipeListScreen(recipes: List<Recipe>, modifier: Modifier = Modifier){
    Column (modifier = modifier) {
        Text(
            text = "Recipe Book App",
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Cursive,
            fontSize = 30.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
        LazyColumn {
            items(recipes) { recipe ->
                RecipeCard(recipe)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecipeListScreenPreview(){
    RecipeBookTheme {
        RecipeListScreen( recipes = listOf(
            Recipe(
                name = "Tomato sauce Pasta",
                imageRecipe = R.drawable.tomato_sauce_pasta,
                duration = "30 mins",
                ingredientsList = listOf("300g pasta", "400g tomato sauce", "200g ground beef", "1 onion", "2 garlic cloves", "Salt", "Pepper", "Olive oil"),
                tools = listOf("Large pot", "Frying pan", "Wooden spoon", "Colander"),
                steps = listOf(
                    "Step 1: Bring a large pot of salted water to a boil",
                    "Step 2: Cook pasta according to package instructions until al dente",
                    "Step 3: Dice the onion and mince the garlic cloves",
                    "Step 4: Heat olive oil in a frying pan over medium heat",
                    "Step 5: Sauté onion and garlic until softened",
                    "Step 6: Add ground beef and cook until browned",
                    "Step 7: Pour in tomato sauce and season with salt and pepper",
                    "Step 8: Simmer the sauce for 10 minutes",
                    "Step 9: Drain the pasta and combine with the sauce",
                    "Step 10: Serve hot and enjoy"
                )
            ))
        )
    }
}