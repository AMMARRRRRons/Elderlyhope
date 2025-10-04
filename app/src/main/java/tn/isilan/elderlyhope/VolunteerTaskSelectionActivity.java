package tn.isilan.elderlyhope;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VolunteerTaskSelectionActivity extends AppCompatActivity {

    private Spinner taskSpinner;  // Spinner to show the tasks
    private Button selectTaskButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volunteer_task_selection);

        // Initialize UI elements
        taskSpinner = findViewById(R.id.taskSpinner);
        selectTaskButton = findViewById(R.id.selectTaskButton);

        // Get the house name passed from the previous activity
        Intent intent = getIntent();
        String houseName = intent.getStringExtra("houseName");

        // Button to confirm task selection
        selectTaskButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get the selected task from the spinner
                String selectedTask = taskSpinner.getSelectedItem().toString();

                // Check if a task is selected
                if (selectedTask.equals("Select Task")) {
                    Toast.makeText(VolunteerTaskSelectionActivity.this, "Please select a task", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Get the timing for the task (retrieve it from SharedPreferences)
                SharedPreferences sharedPreferences = getSharedPreferences("StaffPrefs", MODE_PRIVATE);
                String timing = sharedPreferences.getString(houseName + "_timing", "");

                // Check if the timing is empty (it should not be)
                if (timing.isEmpty()) {
                    Toast.makeText(VolunteerTaskSelectionActivity.this, "Timing not available for this house", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Pass data to VolunteerPersonalInfoActivity
                Intent personalInfoIntent = new Intent(VolunteerTaskSelectionActivity.this, VolunteerPersonalInfoActivity.class);
                personalInfoIntent.putExtra("houseName", houseName);  // Pass the house name
                personalInfoIntent.putExtra("selectedTask", selectedTask);  // Pass the selected task
                personalInfoIntent.putExtra("timing", timing);  // Pass the timing
                startActivity(personalInfoIntent);  // Navigate to the personal info activity
            }
        });
    }
}
