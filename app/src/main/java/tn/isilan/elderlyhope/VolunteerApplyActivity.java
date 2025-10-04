package tn.isilan.elderlyhope;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class VolunteerApplyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volunteer_apply);

        // Define UI elements
        EditText cinEditText = findViewById(R.id.cinEditText);
        EditText firstNameEditText = findViewById(R.id.firstNameEditText);
        EditText lastNameEditText = findViewById(R.id.lastNameEditText);
        EditText phoneEditText = findViewById(R.id.phoneEditText);
        Button applyButton = findViewById(R.id.applyButton);

        applyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Get the entered data
                String cin = cinEditText.getText().toString().trim();
                String firstName = firstNameEditText.getText().toString().trim();
                String lastName = lastNameEditText.getText().toString().trim();
                String phone = phoneEditText.getText().toString().trim();

                // Check if any field is empty
                if (cin.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || phone.isEmpty()) {
                    Toast.makeText(VolunteerApplyActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Store the data in SharedPreferences
                SharedPreferences sharedPreferences = getSharedPreferences("VolunteerPrefs", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();

                // Here you might want to also store the task, house name, etc., like in your earlier logic
                // For now, we're just storing the personal details.
                editor.putString(cin + "_firstName", firstName);
                editor.putString(cin + "_lastName", lastName);
                editor.putString(cin + "_phone", phone);

                editor.apply(); // Apply the changes

                // Show confirmation message
                Toast.makeText(VolunteerApplyActivity.this, "Application submitted", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
