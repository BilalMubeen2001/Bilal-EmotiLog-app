/**
 * LogManager.java
 * Purpose: Manages all emotion log entries for the app.
 * Handles adding logs, retrieving logs, clearing logs,
 * and generating summary counts per emoticon.
 * Design Rationale: Singleton pattern ensures one shared instance
 * across all Activities. Uses SharedPreferences + JSON for persistence
 * so logs survive app restarts.
 * Outstanding Issues: None.
 */
package com.a24100280.emotilog;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class LogManager {

    // Key used to store logs in SharedPreferences
    private static final String PREFS_NAME = "EmotiLogPrefs";
    private static final String LOGS_KEY = "logs";

    // Singleton instance
    private static LogManager instance;

    // In-memory list of all logs
    private List<EmotiLog> logList;

    // Android context needed for SharedPreferences
    private Context context;

    /**
     * Private constructor — prevents direct instantiation.
     * Loads existing logs from SharedPreferences on startup.
     */
    private LogManager(Context context) {
        this.context = context.getApplicationContext();
        this.logList = new ArrayList<>();
        loadLogsFromPrefs(); // Load saved logs when app starts
    }

    /**
     * Returns the single instance of LogManager.
     * Creates it if it doesn't exist yet.
     */
    public static LogManager getInstance(Context context) {
        if (instance == null) {
            instance = new LogManager(context);
        }
        return instance;
    }

    /**
     * Adds a new log entry with the given emoticon name.
     * Automatically records the current timestamp.
     * @param emoticonName - the name of the emoticon that was pressed
     */
    public void addLog(String emoticonName) {
        // Format current time as readable string
        String timestamp = new SimpleDateFormat(
                "yyyy-MM-dd  hh:mm:ss a", Locale.getDefault()
        ).format(new Date());

        // Create new log entry and add to list
        EmotiLog log = new EmotiLog(emoticonName, timestamp);
        logList.add(0, log); // Add at top so newest appears first

        // Save updated list to SharedPreferences
        saveLogsToPrefs();
    }

    /**
     * Returns all log entries (newest first).
     */
    public List<EmotiLog> getAllLogs() {
        return logList;
    }

    /**
     * Returns a summary map of emoticon name → count.
     * Only counts logs from today's date.
     * Uses LinkedHashMap to maintain insertion order.
     */
    public Map<String, Integer> getDailySummary() {
        Map<String, Integer> summary = new LinkedHashMap<>();

        // Get today's date string for comparison
        String today = new SimpleDateFormat(
                "yyyy-MM-dd", Locale.getDefault()
        ).format(new Date());

        for (EmotiLog log : logList) {
            // Check if this log is from today
            if (log.getTimestamp().startsWith(today)) {
                String name = log.getEmoticonName();
                if (summary.containsKey(name)) {
                    summary.put(name, summary.get(name) + 1);
                } else {
                    summary.put(name, 1);
                }
            }
        }
        return summary;
    }

    /**
     * Returns summary of ALL time logs (not just today).
     */
    public Map<String, Integer> getAllTimeSummary() {
        Map<String, Integer> summary = new LinkedHashMap<>();
        for (EmotiLog log : logList) {
            String name = log.getEmoticonName();
            if (summary.containsKey(name)) {
                summary.put(name, summary.get(name) + 1);
            } else {
                summary.put(name, 1);
            }
        }
        return summary;
    }

    /**
     * Clears all logs from memory and SharedPreferences.
     */
    public void clearAllLogs() {
        logList.clear();
        saveLogsToPrefs();
    }

    /**
     * Saves the current log list to SharedPreferences as a JSON string.
     */
    private void saveLogsToPrefs() {
        try {
            JSONArray jsonArray = new JSONArray();
            for (EmotiLog log : logList) {
                JSONObject obj = new JSONObject();
                obj.put("emoticonName", log.getEmoticonName());
                obj.put("timestamp", log.getTimestamp());
                jsonArray.put(obj);
            }
            SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            prefs.edit().putString(LOGS_KEY, jsonArray.toString()).apply();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads logs from SharedPreferences into the in-memory list.
     * Called once when LogManager is first created.
     */
    private void loadLogsFromPrefs() {
        try {
            SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            String json = prefs.getString(LOGS_KEY, "[]");
            JSONArray jsonArray = new JSONArray(json);
            logList.clear();
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                String name = obj.getString("emoticonName");
                String time = obj.getString("timestamp");
                logList.add(new EmotiLog(name, time));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}