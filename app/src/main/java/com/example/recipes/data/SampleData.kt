package com.example.recipes.data
import com.example.recipes.R
import androidx.annotation.DrawableRes

data class RecipeTip(
    val day: Int,
    val title: String,
    val shortText: String,
    val longText: String,
    @DrawableRes val imageRes: Int
)

object SampleData {
    val recipes: List<RecipeTip> = (1..30).map { day ->
        val (title, imageRes) = when (day % 6) {
            1 -> "Easy Pasta $day" to R.drawable.pasta
            2 -> "Quick Salad $day" to R.drawable.salad
            3 -> "One-pan Chicken $day" to R.drawable.chicken
            4 -> "Healthy Bowl $day" to R.drawable.bowl
            5 -> "Breakfast Idea $day" to R.drawable.breakfast
            else -> "Dessert Treat $day" to R.drawable.dessert
        }

        RecipeTip(
            day = day,
            title = title,
            shortText = "A quick summary for $title — ready in 20–30 min.",
            longText = "Detailed instructions for $title. Ingredients: ...",
            imageRes = imageRes
        )
    }
}

