/**
 * LogAdapter.java
 * Purpose: RecyclerView adapter that binds a list of EmotiLog entries
 * to individual list item views in the LogListActivity.
 * Design Rationale: Separation of concerns — keeps display logic
 * out of the Activity class.
 * Outstanding Issues: None.
 */
package com.a24100280.emotilog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class LogAdapter extends RecyclerView.Adapter<LogAdapter.LogViewHolder> {

    // The list of logs to display
    private List<EmotiLog> logList;

    /**
     * Constructor — takes the list of logs to display.
     */
    public LogAdapter(List<EmotiLog> logList) {
        this.logList = logList;
    }

    /**
     * Called when RecyclerView needs a new ViewHolder.
     * Inflates the item_log.xml layout.
     */
    @NonNull
    @Override
    public LogViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_log, parent, false);
        return new LogViewHolder(view);
    }

    /**
     * Binds data from an EmotiLog entry to the ViewHolder views.
     */
    @Override
    public void onBindViewHolder(@NonNull LogViewHolder holder, int position) {
        EmotiLog log = logList.get(position);
        holder.tvEmoticonName.setText(log.getEmoticonName());
        holder.tvTimestamp.setText(log.getTimestamp());
    }

    /**
     * Returns total number of items in the list.
     */
    @Override
    public int getItemCount() {
        return logList.size();
    }

    /**
     * ViewHolder class — holds references to the views in each list row.
     */
    static class LogViewHolder extends RecyclerView.ViewHolder {
        TextView tvEmoticonName;
        TextView tvTimestamp;

        public LogViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEmoticonName = itemView.findViewById(R.id.tvEmoticonName);
            tvTimestamp    = itemView.findViewById(R.id.tvTimestamp);
        }
    }
}