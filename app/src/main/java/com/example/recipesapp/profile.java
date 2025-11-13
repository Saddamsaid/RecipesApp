package com.example.recipesapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class profile extends AppCompatActivity {

    private static final int EDIT_PROFILE_REQUEST_CODE = 100;

    private ImageView imageViewProfile;
    private TextView textViewName;
    private TextView textViewEmail;
    private TextView textViewPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        imageViewProfile = findViewById(R.id.imageViewProfile);
        textViewName = findViewById(R.id.textViewName);
        textViewEmail = findViewById(R.id.textViewEmail);
        textViewPhone = findViewById(R.id.textViewPhone);
        MaterialButton editProfileButton = findViewById(R.id.editProfile);

        imageViewProfile.setImageResource(R.drawable.icin);
        textViewName.setText("Name: John Doe");
        textViewEmail.setText("Email: john.doe@example.com");
        textViewPhone.setText("Phone: +1234567890");

        editProfileButton.setOnClickListener(v -> {
            Intent intent = new Intent(profile.this, EditProfile.class);
            startActivityForResult(intent, EDIT_PROFILE_REQUEST_CODE);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == EDIT_PROFILE_REQUEST_CODE && resultCode == RESULT_OK) {
            String newName = data.getStringExtra("newName");
            String newEmail = data.getStringExtra("newEmail");
            String newPhone = data.getStringExtra("newPhone");

            textViewName.setText("Name: " + newName);
            textViewEmail.setText("Email: " + newEmail);
            textViewPhone.setText("Phone: " + newPhone);

            String imageUriString = data.getStringExtra("imageUri");
            if (imageUriString != null) {
                Uri imageUri = Uri.parse(imageUriString);
                imageViewProfile.setImageURI(imageUri);
            }
        }
    }
}
