package com.example.recipesapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddRecipe extends AppCompatActivity {

    private EditText editRecipeName;
    private EditText editIngredients;
    private EditText editInstructions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_recipe);

        editRecipeName = findViewById(R.id.edit_recipe_name);
        editIngredients = findViewById(R.id.edit_ingredients);
        editInstructions = findViewById(R.id.edit_instructions);

        Button btnSaveRecipe = findViewById(R.id.btn_save_recipe);
        btnSaveRecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveRecipe();
            }
        });
    }

    private void saveRecipe() {
        String recipeName = editRecipeName.getText().toString().trim();
        String ingredients = editIngredients.getText().toString().trim();
        String instructions = editInstructions.getText().toString().trim();

        if (recipeName.isEmpty() || ingredients.isEmpty() || instructions.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        String message = "Recipe saved: " + recipeName;
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

        editRecipeName.setText("");
        editIngredients.setText("");
        editInstructions.setText("");

        Intent intent = new Intent(this, RecipeActivity.class);
        startActivity(intent);
    }
}
