package com.example.recipesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Toast;

public class CakesActivity extends AppCompatActivity {

    private SearchView searchView1;

    private ListView listView;

    private ArrayAdapter<String> adapter;

    private String[] cakes ={"Chocolate Cake","Vanilla Cake","Red Velvet Cake","Carrot Cake","Lemon Cake","Strawberry Cake","Coconut Cake","Pineapple Upside-Down Cake","Peanut Butter Cake","Caramel Cake","Cheesecake","Ice Cream Cake","Angel Food Cake","Pound Cake","Genoise Cake","Opera Cake","Black Forest Cake","Tres Leches Cake","Fruit Cake","Coffee Cake"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cakes);
        searchView1 = findViewById(R.id.searchView1);
        listView = findViewById(R.id.list_view_cakes);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, cakes);
        listView.setAdapter(adapter);

        searchView1.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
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
            String selectedCakes = (String) parent.getItemAtPosition(position);
            Intent intent = new Intent(CakesActivity.this, cakes_item.class);
            intent.putExtra("selected_cakes", selectedCakes);
            startActivity(intent);
        });
    }

    private void performSearch(String query) {
        Toast.makeText(this, "Searching for: " + query, Toast.LENGTH_SHORT).show();
    }

}
