package tn.isilan.elderlyhope;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VolunteerPersonalInfoActivity extends AppCompatActivity {

    private EditText cinEditText, placeOfResidenceEditText, firstNameEditText, lastNameEditText, telephoneEditText;
    private Button submitButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volunteer_personal_info);

        // Initialize UI elements
        cinEditText = findViewById(R.id.cinEditText);
        placeOfResidenceEditText = findViewById(R.id.placeOfResidenceEditText);
        firstNameEditText = findViewById(R.id.firstNameEditText);
        lastNameEditText = findViewById(R.id.lastNameEditText);
        telephoneEditText = findViewById(R.id.telephoneEditText);
        submitButton = findViewById(R.id.submitButton);

        // Get the house name passed from the previous activity
        Intent intent = getIntent();
        String houseName = intent.getStringExtra("houseName");

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Get entered data
                String cin = cinEditText.getText().toString().trim();
                String placeOfResidence = placeOfResidenceEditText.getText().toString().trim();
                String firstName = firstNameEditText.getText().toString().trim();
                String lastName = lastNameEditText.getText().toString().trim();
                String telephone = telephoneEditText.getText().toString().trim();

                // Check if any field is empty
                if (cin.isEmpty() || placeOfResidence.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || telephone.isEmpty()) {
                    Toast.makeText(VolunteerPersonalInfoActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Save the data in SharedPreferences
                SharedPreferences sharedPreferences = getSharedPreferences("VolunteerPrefs", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();

                // Save the data using houseName as the key prefix
                editor.putString(houseName + "_cin", cin);
                editor.putString(houseName + "_placeOfResidence", placeOfResidence);
                editor.putString(houseName + "_firstName", firstName);
                editor.putString(houseName + "_lastName", lastName);
                editor.putString(houseName + "_telephone", telephone);
                editor.apply();  // Save the data

                // Show a toast to confirm the submission
                Toast.makeText(VolunteerPersonalInfoActivity.this, "Personal info saved for " + houseName, Toast.LENGTH_SHORT).show();

                // Optionally, redirect to a different activity, for example:
                // Intent nextIntent = new Intent(VolunteerPersonalInfoActivity.this, NextActivity.class);
                // startActivity(nextIntent);
            }
        });
    }
}
