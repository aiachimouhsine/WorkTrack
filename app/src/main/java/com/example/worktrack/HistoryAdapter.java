package com.example.worktrack;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    Context context;
    List<WorkLog> list;
    DatabaseHelper db;

    public HistoryAdapter(Context context, List<WorkLog> list, DatabaseHelper db) {
        this.context = context;
        this.list = list;
        this.db = db;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_history_log, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        WorkLog log = list.get(position);

        holder.tvDate.setText(log.date);

        if (log.worked == 1) {

            holder.tvDetails.setText(
                    log.start + " - " + log.end + " (" + log.hours + " hrs)");

            holder.tvEarnings.setText(
                    "Earned: " + log.earnings + " DH");

        } else {

            holder.tvDetails.setText("Day Off");
            holder.tvEarnings.setText("Earned: 0 DH");
        }

        // Delete on long press
        holder.itemView.setOnLongClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(context);

            builder.setTitle("Delete Entry");
            builder.setMessage("Are you sure?");
            builder.setPositiveButton("Yes", (dialog, which) -> {

                db.deleteLog(log.id);
                list.remove(position);
                notifyItemRemoved(position);

                Toast.makeText(context,
                        "Deleted",
                        Toast.LENGTH_SHORT).show();
            });

            builder.setNegativeButton("No", null);
            builder.show();

            return true;
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvDate, tvDetails, tvEarnings;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvDate = itemView.findViewById(R.id.tvHistoryDate);
            tvDetails = itemView.findViewById(R.id.tvHistoryDetails);
            tvEarnings = itemView.findViewById(R.id.tvHistoryEarnings);
        }
    }
}