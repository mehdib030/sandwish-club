package com.u.sandwichclub

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val sandwiches = resources.getStringArray(R.array.sandwich_names)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, sandwiches)

        val listView = findViewById<ListView>(R.id.sandwiches_listview)
        listView.adapter = adapter
        listView.setOnItemClickListener { _, _, position, _ ->
            launchDetailActivity(position)
        }
    }

    private fun launchDetailActivity(position: Int) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_POSITION, position)
        }
        startActivity(intent)
    }
}
