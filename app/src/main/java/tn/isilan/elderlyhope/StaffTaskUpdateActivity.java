package tn.isilan.elderlyhope;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class StaffTaskUpdateActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_staff_task_update);

        // Define UI elements
        EditText houseNameEditText = findViewById(R.id.houseNameEditText);
        CheckBox quranCheckBox = findViewById(R.id.quranCheckBox);
        CheckBox cleaningCheckBox = findViewById(R.id.cleaningCheckBox);
        CheckBox accompanyingCheckBox = findViewById(R.id.accompanyingCheckBox);
        CheckBox musicCheckBox = findViewById(R.id.musicCheckBox);
        CheckBox gardeningCheckBox = findViewById(R.id.gardeningCheckBox);
        EditText timingEditText = findViewById(R.id.timingEditText);
        Button updateButton = findViewById(R.id.updateButton);
        Button viewVolunteersButton = findViewById(R.id.viewVolunteersButton);

        updateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Get the entered data
                String houseName = houseNameEditText.getText().toString().trim();
                String timing = timingEditText.getText().toString().trim();

                if (houseName.isEmpty() || timing.isEmpty()) {
                    Toast.makeText(StaffTaskUpdateActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean isQuranChecked = quranCheckBox.isChecked();
                boolean isCleaningChecked = cleaningCheckBox.isChecked();
                boolean isAccompanyingChecked = accompanyingCheckBox.isChecked();
                boolean isMusicChecked = musicCheckBox.isChecked();
                boolean isGardeningChecked = gardeningCheckBox.isChecked();

                // Use the houseName as the key for the task data
                SharedPreferences sharedPreferences = getSharedPreferences("StaffPrefs", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();

                // Store all tasks and timing under the house name as a primary key
                editor.putString(houseName + "_timing", timing);
                editor.putBoolean(houseName + "_quranTask", isQuranChecked);
                editor.putBoolean(houseName + "_cleaningTask", isCleaningChecked);
                editor.putBoolean(houseName + "_accompanyingTask", isAccompanyingChecked);
                editor.putBoolean(houseName + "_musicTask", isMusicChecked);
                editor.putBoolean(houseName + "_gardeningTask", isGardeningChecked);
                editor.apply(); // Apply changes to SharedPreferences

                // Show a confirmation message
                Toast.makeText(StaffTaskUpdateActivity.this, "Tasks updated for " + houseName, Toast.LENGTH_SHORT).show();
            }
        });

        // Set the listener for the new button
        viewVolunteersButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the new activity to view volunteers
                Intent intent = new Intent(StaffTaskUpdateActivity.this, VolunteerListActivity.class);
                startActivity(intent);
            }
        });
    }
}
