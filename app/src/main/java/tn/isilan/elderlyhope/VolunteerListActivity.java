package tn.isilan.elderlyhope;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class VolunteerListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volunteer_list);

        // Define ListView to display volunteer list
        ListView volunteerListView = findViewById(R.id.volunteerListView);

        // Get SharedPreferences data
        SharedPreferences sharedPreferences = getSharedPreferences("VolunteerPrefs", MODE_PRIVATE);
        ArrayList<String> volunteerList = new ArrayList<>();

        // Retrieve all volunteer data from SharedPreferences
        for (String key : sharedPreferences.getAll().keySet()) {
            if (key.endsWith("_name")) {
                // Extract volunteer name and associated data
                String volunteerName = sharedPreferences.getString(key, "Unknown");
                String elderlyHouseName = sharedPreferences.getString(key.replace("_name", "_elderlyHouseName"), "Unknown");
                String timing = sharedPreferences.getString(key.replace("_name", "_timing"), "No timing specified");

                // Retrieve task information
                String tasks = "";

                if (sharedPreferences.getBoolean(key.replace("_name", "_quranTask"), false)) {
                    tasks += "Quran, ";
                }
                if (sharedPreferences.getBoolean(key.replace("_name", "_cleaningTask"), false)) {
                    tasks += "Cleaning, ";
                }
                if (sharedPreferences.getBoolean(key.replace("_name", "_accompanyingTask"), false)) {
                    tasks += "Accompanying, ";
                }
                if (sharedPreferences.getBoolean(key.replace("_name", "_musicTask"), false)) {
                    tasks += "Music, ";
                }
                if (sharedPreferences.getBoolean(key.replace("_name", "_gardeningTask"), false)) {
                    tasks += "Gardening, ";
                }

                // Remove trailing comma and space
                if (tasks.endsWith(", ")) {
                    tasks = tasks.substring(0, tasks.length() - 2);
                }

                // Combine data into one string
                String volunteerInfo = "Volunteer: " + volunteerName + "\nElderly House: " + elderlyHouseName +
                        "\nTiming: " + timing + "\nTasks: " + tasks;

                // Add to the list
                volunteerList.add(volunteerInfo);
            }
        }

        // Set the data into ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, volunteerList);
        volunteerListView.setAdapter(adapter);
    }
}
