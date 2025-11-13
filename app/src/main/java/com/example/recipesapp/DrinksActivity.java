package com.example.recipesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Toast;

public class DrinksActivity extends AppCompatActivity {

    private SearchView searchView4;

    private ListView listView;
    private ArrayAdapter<String> adapter;
    private String[] drinks = {"Sparkling Strawberry-ginger Lemonade","whipped Frozen Lemonade","Cucumber Mint Cooler","watermelon Agua Fresca","Home Made Ale","Iced Hibiscus Tea","Sparkling Mango Lassi","Home-made Horchata","Spiced Apple Cider","Pink Drink","Virgin Piña Colada","Strawberry Banana Smoothie","Green Tea Smoothie","Chocolate Peanut Butter Smoothie","Iced Coffee","Cafe au Lait","Matcha Latte","Golden Milk","Hot Toddy (Mocktail)","Sparkling Cranberry Limeade"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_drinks);

        searchView4 = findViewById(R.id.searchView4);
        listView = findViewById(R.id.list_view_drinks);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, drinks);
        listView.setAdapter(adapter);

        searchView4.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                performSearch(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.getFilter().filter(newText);
                return true;
            }
        });
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String selectedDrink = (String) parent.getItemAtPosition(position);
            Intent intent = new Intent(DrinksActivity.this, drink_item.class);
            intent.putExtra("selected_drink", selectedDrink);
            startActivity(intent);
        });
    }

    private void performSearch(String query) {
        Toast.makeText(this, "Searching for: " + query, Toast.LENGTH_SHORT).show();
    }
}
