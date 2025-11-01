package com.example.recipes

import RecipeList
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.recipes.ui.theme.RecipesTheme
import com.example.recipes.data.SampleData

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RecipesTheme {
                RecipeList(recipes = SampleData.recipes)
            }
        }
    }
}
