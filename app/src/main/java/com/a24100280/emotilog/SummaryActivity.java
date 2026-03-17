/**
 * SummaryActivity.java
 * Purpose: Displays a summary of emotion logs — both for today
 * and all-time totals. Shows count and frequency per emoticon.
 * Design Rationale: Reads summary data from LogManager without
 * directly accessing raw log data, maintaining information hiding.
 * Outstanding Issues: None.
 */
package com.a24100280.emotilog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Map;

public class SummaryActivity extends AppCompatActivity {

    private TextView tvDailySummary, tvAllTimeSummary;
    private Button btnBackSummary;
    private LogManager logManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        // Initialize LogManager
        logManager = LogManager.getInstance(this);

        // Connect views
        tvDailySummary   = findViewById(R.id.tvDailySummary);
        tvAllTimeSummary = findViewById(R.id.tvAllTimeSummary);
        btnBackSummary   = findViewById(R.id.btnBackSummary);

        // Load and display summaries
        loadSummary();

        // Back button
        btnBackSummary.setOnClickListener(v -> finish());
    }

    /**
     * Loads summary data from LogManager and displays it in TextViews.
     * Builds a formatted string for both daily and all-time summaries.
     */
    private void loadSummary() {
        // --- Daily Summary ---
        Map<String, Integer> dailyMap = logManager.getDailySummary();
        if (dailyMap.isEmpty()) {
            tvDailySummary.setText("No logs recorded today.");
        } else {
            StringBuilder dailyText = new StringBuilder();
            int totalToday = 0;
            for (Map.Entry<String, Integer> entry : dailyMap.entrySet()) {
                dailyText.append(entry.getKey())
                        .append("  →  ")
                        .append(entry.getValue())
                        .append(" time(s)\n\n");
                totalToday += entry.getValue();
            }
            dailyText.append("──────────────────\n");
            dailyText.append("Total today: ").append(totalToday);
            tvDailySummary.setText(dailyText.toString());
        }

        // --- All Time Summary ---
        Map<String, Integer> allTimeMap = logManager.getAllTimeSummary();
        if (allTimeMap.isEmpty()) {
            tvAllTimeSummary.setText("No logs recorded yet.");
        } else {
            StringBuilder allTimeText = new StringBuilder();
            int grandTotal = 0;
            for (Map.Entry<String, Integer> entry : allTimeMap.entrySet()) {
                allTimeText.append(entry.getKey())
                        .append("  →  ")
                        .append(entry.getValue())
                        .append(" time(s)\n\n");
                grandTotal += entry.getValue();
            }
            allTimeText.append("──────────────────\n");
            allTimeText.append("Grand total: ").append(grandTotal);
            tvAllTimeSummary.setText(allTimeText.toString());
        }
    }
}