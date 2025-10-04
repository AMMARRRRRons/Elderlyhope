package tn.isilan.elderlyhope;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class VolunteerLoginActivity extends AppCompatActivity {

    private EditText usernameEditText, passwordEditText;
    private Button loginButton, signupButton;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volunteer_login);

        // Initialize UI elements
        usernameEditText = findViewById(R.id.usernameEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        loginButton = findViewById(R.id.loginButton);
        signupButton = findViewById(R.id.signupButton);

        // Initialize SharedPreferences to check stored user data
        sharedPreferences = getSharedPreferences("VolunteerPrefs", MODE_PRIVATE);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameEditText.getText().toString().trim();
                String password = passwordEditText.getText().toString().trim();

                // Check if the username and password are entered
                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(VolunteerLoginActivity.this, "Please enter both username and password", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Validate user credentials
                if (isValidUser(username, password)) {
                    // Redirect to the Elderly House Selection Activity
                    Intent intent = new Intent(VolunteerLoginActivity.this, ElderlyHouseSelectionActivity.class);
                    startActivity(intent);
                } else {
                    // Show toast if the account doesn't exist or credentials don't match
                    Toast.makeText(VolunteerLoginActivity.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
                }
            }
        });

        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Redirect to the Sign Up Activity
                Intent intent = new Intent(VolunteerLoginActivity.this, VolunteerSignupActivity.class);
                startActivity(intent);
            }
        });
    }

    // Check if the username and password match the stored values
    private boolean isValidUser(String username, String password) {
        // Get stored username and password from SharedPreferences
        String storedUsername = sharedPreferences.getString(username + "_username", "");
        String storedPassword = sharedPreferences.getString(username + "_password", "");

        // Check if the entered username and password match the stored ones
        return username.equals(storedUsername) && password.equals(storedPassword);
    }
}
