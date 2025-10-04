package tn.isilan.elderlyhope;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class VolunteerSignupActivity extends AppCompatActivity {

    private EditText usernameEditText, passwordEditText;
    private Button signupButton;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volunteer_signup);

        // Initialize UI elements
        usernameEditText = findViewById(R.id.usernameEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        signupButton = findViewById(R.id.signupButton);

        // Initialize SharedPreferences to save user data
        sharedPreferences = getSharedPreferences("VolunteerPrefs", MODE_PRIVATE);

        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameEditText.getText().toString().trim();
                String password = passwordEditText.getText().toString().trim();

                // Check if both fields are filled
                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(VolunteerSignupActivity.this, "Please fill in both username and password", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Save the user's username and password in SharedPreferences
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(username + "_username", username);
                editor.putString(username + "_password", password);
                editor.apply();

                // Show success message
                Toast.makeText(VolunteerSignupActivity.this, "Sign Up Successful!", Toast.LENGTH_SHORT).show();

                // Redirect to the login page
                finish(); // Close the signup activity and go back to login
            }
        });
    }
}
