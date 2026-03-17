/**
 * MainActivity.java
 * Purpose: The main screen of EmotiLog. Displays 9 emoticon buttons
 * that users can press to log their current feelings. Also provides
 * navigation buttons to view logs and summary screens.
 * Design Rationale: Each button click delegates to LogManager to handle
 * data storage, keeping UI logic separate from business logic.
 * Outstanding Issues: None.
 */
package com.a24100280.emotilog;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Emoticon buttons
    private Button btnHappy, btnSad, btnAngry;
    private Button btnExcited, btnGrateful, btnAnxious;
    private Button btnTired, btnLoved, btnNeutral;

    // Navigation buttons
    private Button btnViewLogs, btnViewSummary;

    // LogManager instance for saving logs
    private LogManager logManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize LogManager singleton
        logManager = LogManager.getInstance(this);

        // Connect buttons to their XML ids
        btnHappy    = findViewById(R.id.btnHappy);
        btnSad      = findViewById(R.id.btnSad);
        btnAngry    = findViewById(R.id.btnAngry);
        btnExcited  = findViewById(R.id.btnExcited);
        btnGrateful = findViewById(R.id.btnGrateful);
        btnAnxious  = findViewById(R.id.btnAnxious);
        btnTired    = findViewById(R.id.btnTired);
        btnLoved    = findViewById(R.id.btnLoved);
        btnNeutral  = findViewById(R.id.btnNeutral);
        btnViewLogs    = findViewById(R.id.btnViewLogs);
        btnViewSummary = findViewById(R.id.btnViewSummary);

        // Set click listeners for each emoticon button
        btnHappy.setOnClickListener(v -> logEmotion("😊 Happy"));
        btnSad.setOnClickListener(v -> logEmotion("😢 Sad"));
        btnAngry.setOnClickListener(v -> logEmotion("😡 Angry"));
        btnExcited.setOnClickListener(v -> logEmotion("🎉 Excited"));
        btnGrateful.setOnClickListener(v -> logEmotion("🙏 Grateful"));
        btnAnxious.setOnClickListener(v -> logEmotion("😰 Anxious"));
        btnTired.setOnClickListener(v -> logEmotion("😴 Tired"));
        btnLoved.setOnClickListener(v -> logEmotion("🥰 Loved"));
        btnNeutral.setOnClickListener(v -> logEmotion("😐 Neutral"));

        // Navigate to Log List screen
        btnViewLogs.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LogListActivity.class);
            startActivity(intent);
        });

        // Navigate to Summary screen
        btnViewSummary.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
            startActivity(intent);
        });
    }

    /**
     * Logs the given emotion name using LogManager and shows a toast confirmation.
     * @param emotionName - name of the emotion to log
     */
    private void logEmotion(String emotionName) {
        logManager.addLog(emotionName);
        Toast.makeText(this, emotionName + " logged! ✅", Toast.LENGTH_SHORT).show();
    }
}