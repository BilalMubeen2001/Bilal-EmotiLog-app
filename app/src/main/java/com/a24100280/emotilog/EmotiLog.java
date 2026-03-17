/**
 * EmotiLog.java
 * Purpose: Data model representing a single emotion log entry.
 * Stores the emoticon name and the timestamp of when it was logged.
 * Design Rationale: Simple POJO (Plain Old Java Object) to keep data
 * separate from business logic and UI concerns.
 * Outstanding Issues: None.
 */
package com.a24100280.emotilog;

public class EmotiLog {

    // The name of the emoticon (e.g., "Happy", "Sad")
    private String emoticonName;

    // The timestamp when this log was created (formatted as readable string)
    private String timestamp;

    /**
     * Constructor to create a new EmotiLog entry.
     * @param emoticonName - name of the emoticon pressed
     * @param timestamp - time when it was pressed
     */
    public EmotiLog(String emoticonName, String timestamp) {
        this.emoticonName = emoticonName;
        this.timestamp = timestamp;
    }

    // Getter for emoticon name
    public String getEmoticonName() {
        return emoticonName;
    }

    // Getter for timestamp
    public String getTimestamp() {
        return timestamp;
    }

    // Setter for emoticon name
    public void setEmoticonName(String emoticonName) {
        this.emoticonName = emoticonName;
    }

    // Setter for timestamp
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}