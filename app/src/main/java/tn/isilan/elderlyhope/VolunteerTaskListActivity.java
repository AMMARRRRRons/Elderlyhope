package tn.isilan.elderlyhope;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class VolunteerTaskListActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volunteer_task_list);

        ListView taskListView = findViewById(R.id.taskListView);
        String[] tasks = {"Reciting Quran", "Cleaning", "Accompanying Elderly", "Playing Music", "Gardening"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, tasks);
        taskListView.setAdapter(adapter);

        taskListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(VolunteerTaskListActivity.this, VolunteerApplyActivity.class);
                intent.putExtra("task", tasks[position]);
                startActivity(intent);
            }
        });
    }
}