package com.example.recipesapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;


public class RecipeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.cardview_recipe);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);


    }

    public void onDishesCardClick(View view) {
        startActivity(new Intent(RecipeActivity.this, DishesActivity.class));
    }

    public void onDrinksCardClick(View view) {
        startActivity(new Intent(RecipeActivity.this, DrinksActivity.class));
    }

    public void onCookiesCardClick(View view) {
        startActivity(new Intent(RecipeActivity.this, CookiesActivity.class));
    }
    public void onCakesCardClick(View view) {
        startActivity(new Intent(RecipeActivity.this, CakesActivity.class));
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_profile) {
            // Navigate to the profile activity
            Intent intent = new Intent(this, profile.class);
            startActivity(intent);
            return true;
        }
        if (id == R.id.add_recipe) {
            // Launch AddRecipeActivity when the "Add Recipe" menu item is clicked
            Intent intent = new Intent(this, AddRecipe.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }



    private void navigateToRecipeActivity() {
        Intent intent = new Intent(RecipeActivity.this, CreateAccountActivity.class);
        startActivity(intent);
        finish();
    }

}
