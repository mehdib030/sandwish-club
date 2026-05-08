package com.u.sandwichclub

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.squareup.picasso.Picasso
import com.u.sandwichclub.model.Sandwich
import com.u.sandwichclub.utils.JsonUtils

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_POSITION = "extra_position"
        private const val DEFAULT_POSITION = -1
    }

    private lateinit var mainNameTextView: TextView
    private lateinit var alsoKnownAsTextView: TextView
    private lateinit var descriptionTextView: TextView
    private lateinit var ingredientsTextView: TextView
    private lateinit var placeOfOriginTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val ingredientsIv = findViewById<ImageView>(R.id.image_iv)

        mainNameTextView = findViewById(R.id.main_name_tv)
        descriptionTextView = findViewById(R.id.description_tv)
        ingredientsTextView = findViewById(R.id.ingredients_tv)
        placeOfOriginTextView = findViewById(R.id.origin_tv)
        alsoKnownAsTextView = findViewById(R.id.also_known_tv)

        val intent = intent ?: run {
            closeOnError()
            return
        }

        val position = intent.getIntExtra(EXTRA_POSITION, DEFAULT_POSITION)
        if (position == DEFAULT_POSITION) {
            closeOnError()
            return
        }

        val sandwiches = resources.getStringArray(R.array.sandwich_details)
        val json = sandwiches[position]
        val sandwich: Sandwich? = JsonUtils.parseSandwichJson(json)
        if (sandwich == null) {
            closeOnError()
            return
        }

        populateUI(sandwich)
        Picasso.with(this)
            .load(sandwich.image)
            .into(ingredientsIv)

        title = sandwich.mainName
    }

    private fun closeOnError() {
        finish()
        Toast.makeText(this, R.string.detail_error_message, Toast.LENGTH_SHORT).show()
    }

    private fun populateUI(sandwich: Sandwich) {
        alsoKnownAsTextView.text = sandwich.alsoKnownAs.joinToString(" , ")
        ingredientsTextView.text = sandwich.ingredients.joinToString(" , ")
        placeOfOriginTextView.text = sandwich.placeOfOrigin
        mainNameTextView.text = sandwich.mainName
        descriptionTextView.text = sandwich.description
    }
}
