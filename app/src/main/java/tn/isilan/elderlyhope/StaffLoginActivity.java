package tn.isilan.elderlyhope;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class StaffLoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_login);

        Button loginButton = findViewById(R.id.loginButton);
        Button signupButton = findViewById(R.id.signupButton);
        EditText usernameEditText = findViewById(R.id.usernameEditText);
        EditText passwordEditText = findViewById(R.id.passwordEditText);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String enteredUsername = usernameEditText.getText().toString();
                String enteredPassword = passwordEditText.getText().toString();

                // Get the stored username and password from SharedPreferences
                SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                String storedUsername = sharedPreferences.getString("staffUsername", "");
                String storedPassword = sharedPreferences.getString("staffPassword", "");

                // Check if the entered credentials match the stored ones
                if (enteredUsername.equals(storedUsername) && enteredPassword.equals(storedPassword)) {
                    // Login successful
                    Intent intent = new Intent(StaffLoginActivity.this, StaffTaskUpdateActivity.class);
                    startActivity(intent);
                } else {
                    // Account doesn't exist or incorrect credentials
                    Toast.makeText(StaffLoginActivity.this, "Account doesn't exist or incorrect credentials", Toast.LENGTH_SHORT).show();
                }
            }
        });

        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(StaffLoginActivity.this, StaffSignupActivity.class);
                startActivity(intent);
            }
        });
    }
}
