package com.example.recipesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.Toast;

public class CookiesActivity extends AppCompatActivity {

    private SearchView searchView2;

    private ListView listView;

    private ArrayAdapter<String> adapter;

    private String[] cookies = {"Chocolate Chip Cookies","Snickerdoodles","Sugar Cookies","Peanut Butter Cookies","Oatmeal Raisin Cookies","Gingerbread Cookies","Shortbread Cookies","Linzer Cookies","Spritz Cookies","Biscotti","Macarons","Brownies","Crinkle Cookies","Thumbprint Cookies","Snowball Cookies","Pecan Sandies","Chocolate Crinkle Cookies","White Chocolate Macadamia Nut Cookies","M&M Cookies","Double Chocolate Chip Cookies"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cookies);

        searchView2 = findViewById(R.id.searchView2);
        listView = findViewById(R.id.list_view_cookies);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, cookies);
        listView.setAdapter(adapter);

        searchView2.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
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
            String selectedCookies = (String) parent.getItemAtPosition(position);
            Intent intent = new Intent(CookiesActivity.this, cookies_item.class);
            intent.putExtra("selected_cookies", selectedCookies);
            startActivity(intent);
        });
    }

    private void performSearch(String query) {
        Toast.makeText(this, "Searching for: " + query, Toast.LENGTH_SHORT).show();
    }


}