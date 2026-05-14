package com.example.recipebook

data class Recipe(val name: String, val imageRecipe: Int, val duration: String, val ingredientsList: List<String>, val tools: List<String>, val steps: List<String>)
