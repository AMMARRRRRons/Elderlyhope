package tn.isilan.elderlyhope;

import android.content.Intent;  // Add this import
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ElderlyHouseSelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_elderly_house_selection);

        EditText houseNameEditText = findViewById(R.id.houseNameEditText);
        Button searchButton = findViewById(R.id.searchButton);

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String houseName = houseNameEditText.getText().toString().trim();

                if (houseName.isEmpty()) {
                    Toast.makeText(ElderlyHouseSelectionActivity.this, "Please enter the elderly house name", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Check if the house name exists in SharedPreferences
                SharedPreferences sharedPreferences = getSharedPreferences("StaffPrefs", MODE_PRIVATE);

                if (sharedPreferences.contains(houseName + "_timing")) {
                    // Data exists for the house, proceed to task selection
                    Toast.makeText(ElderlyHouseSelectionActivity.this, "House found, proceeding to task selection", Toast.LENGTH_SHORT).show();
                    // Start the task selection activity
                    Intent intent = new Intent(ElderlyHouseSelectionActivity.this, VolunteerTaskSelectionActivity.class);
                    intent.putExtra("houseName", houseName); // Pass the house name
                    startActivity(intent);
                } else {
                    Toast.makeText(ElderlyHouseSelectionActivity.this, "Elderly house not found", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
