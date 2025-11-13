package com.example.recipesapp;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import com.google.firebase.FirebaseApp;



import androidx.appcompat.app.AppCompatActivity;

public class CreateAccountActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.createaccount);

        FirebaseApp.initializeApp(this);

        EditText nameEditText = findViewById(R.id.name);
        EditText emailEditText = findViewById(R.id.emailEt);
        EditText newPasswordEditText = findViewById(R.id.passEt);
        EditText confirmPasswordEditText = findViewById(R.id.confirmpassEt);
        CheckBox termsCheckBox = findViewById(R.id.checkBox);
        Button createAccountButton = findViewById(R.id.create);
        Button already_have_an_accountButton = findViewById(R.id.already_have_an_account);

        setEditTextBackground(nameEditText);
        setEditTextBackground(emailEditText);
        setEditTextBackground(newPasswordEditText);
        setEditTextBackground(confirmPasswordEditText);

        createAccountButton.setOnClickListener(v -> {
            String name = nameEditText.getText().toString().trim();
            String email = emailEditText.getText().toString().trim();
            String newPassword = newPasswordEditText.getText().toString().trim();
            String confirmPassword = confirmPasswordEditText.getText().toString().trim();
            boolean termsAccepted = termsCheckBox.isChecked();


            if (validateInputs(name, email, newPassword, confirmPassword, termsAccepted)) {
                Intent intent = new Intent(CreateAccountActivity.this, loginActivity.class);
                startActivity(intent);
                finish();
            }
        });

        already_have_an_accountButton.setOnClickListener(v -> {
            Intent intent = new Intent(CreateAccountActivity.this, loginActivity.class);
            startActivity(intent);
        });
    }

    private boolean validateInputs(String name, String email, String newPassword, String confirmPassword, boolean termsAccepted) {
        if (name.isEmpty()) {
            return false;
        }

        if (email.isEmpty()) {
            return false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return false;
        }

        if (newPassword.isEmpty()) {
            return false;
        }

        if (newPassword.length() < 8) {
            return false;
        }
        if (!confirmPassword.equals(newPassword)) {
            return false;
        }

        return termsAccepted;
    }

    private void setEditTextBackground(EditText editText) {
        GradientDrawable shapeDrawable = new GradientDrawable();
        shapeDrawable.setShape(GradientDrawable.RECTANGLE);
        shapeDrawable.setCornerRadius(24); // Set the corner radius here
        shapeDrawable.setStroke(2, Color.parseColor("#BDBDBD"));
        editText.setBackground(shapeDrawable);
    }

}
