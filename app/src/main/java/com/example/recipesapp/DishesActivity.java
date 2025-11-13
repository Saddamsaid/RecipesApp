package com.example.recipesapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Toast;

public class DishesActivity extends Activity {

    private ListView listView;
    private SearchView searchView;
    private ArrayAdapter<String> adapter;

    private String[] dishes = {"Pilau", "Chicken Biryani", "Burger", "Pasta", "Salad", "Sushi", "Steak", "Tacos", "French fries", "Chicken Curry","Chicken Tikka", "Pepperoni Pizza",  "BBQ Chicken Pizza", "Spring Rolls","Burrito","Falafel","Huevos Rancheros"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dishes);

        // Initialize views
        listView = findViewById(R.id.list_view_dishes);
        searchView = findViewById(R.id.searchView3);

        // Populate ListView with dishes
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dishes);
        listView.setAdapter(adapter);

        // Set up search functionality
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                // Here you can perform any action when the user submits the query
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                // Filter the list as the user types
                adapter.getFilter().filter(newText);
                return false;
            }
        });

        // Set item click listener for the ListView
        listView.setOnItemClickListener((parent, view, position, id) -> {
            // Retrieve the selected dish
            String selectedDish = (String) parent.getItemAtPosition(position);

            // Redirect to DishItemActivity with the selected dish
            Intent intent = new Intent(DishesActivity.this, dish_item.class);
            intent.putExtra("selected_dish", selectedDish);
            startActivity(intent);
        });
    }
}
