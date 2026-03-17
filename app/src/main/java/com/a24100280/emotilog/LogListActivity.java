/**
 * LogListActivity.java
 * Purpose: Displays all logged emotion entries in a scrollable list.
 * Each entry shows the emoticon name and timestamp.
 * Design Rationale: Uses RecyclerView for efficient rendering of
 * potentially large log lists.
 * Outstanding Issues: None.
 */
package com.a24100280.emotilog;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class LogListActivity extends AppCompatActivity {

    private RecyclerView recyclerViewLogs;
    private TextView tvLogCount;
    private Button btnBack, btnClearLogs;
    private LogManager logManager;
    private LogAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log_list);

        // Initialize LogManager
        logManager = LogManager.getInstance(this);

        // Connect views
        recyclerViewLogs = findViewById(R.id.recyclerViewLogs);
        tvLogCount       = findViewById(R.id.tvLogCount);
        btnBack          = findViewById(R.id.btnBack);
        btnClearLogs     = findViewById(R.id.btnClearLogs);

        // Set up RecyclerView with LinearLayoutManager (vertical list)
        recyclerViewLogs.setLayoutManager(new LinearLayoutManager(this));

        // Load logs and set adapter
        loadLogs();

        // Back button goes back to main screen
        btnBack.setOnClickListener(v -> finish());

        // Clear button shows confirmation dialog first
        btnClearLogs.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Clear All Logs")
                    .setMessage("Are you sure you want to delete all logs? This cannot be undone.")
                    .setPositiveButton("Yes, Clear", (dialog, which) -> {
                        logManager.clearAllLogs();
                        loadLogs(); // Refresh the list
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }

    /**
     * Loads all logs from LogManager and refreshes the RecyclerView.
     * Also updates the log count label.
     */
    private void loadLogs() {
        List<EmotiLog> logs = logManager.getAllLogs();
        tvLogCount.setText("Total logs: " + logs.size());
        adapter = new LogAdapter(logs);
        recyclerViewLogs.setAdapter(adapter);
    }
}