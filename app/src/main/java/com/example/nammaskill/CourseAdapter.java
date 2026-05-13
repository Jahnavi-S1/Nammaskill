package com.example.nammaskill;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.HashMap;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.ViewHolder> {

    ArrayList<Course> courseList;
    boolean isMyApplications;

    public CourseAdapter(ArrayList<Course> courseList, boolean isMyApplications) {
        this.courseList = courseList;
        this.isMyApplications = isMyApplications;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.course_item, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Course course = courseList.get(position);

        holder.tvName.setText(course.getName());
        holder.tvDuration.setText("Duration: " + course.getDuration());
        holder.tvCategory.setText("Category: " + course.getCategory());
        holder.tvCenter.setText("Center: " + course.getCenter());

        holder.btnApply.setText("I AM INTERESTED");

        if (isMyApplications) {

            holder.btnApply.setVisibility(View.GONE);
            holder.btnDelete.setVisibility(View.VISIBLE);

            holder.btnDelete.setOnClickListener(v -> {

                if (course.getId() == null || course.getId().isEmpty()) {
                    Toast.makeText(v.getContext(),
                            "Cannot delete: missing document ID",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                FirebaseFirestore.getInstance()
                        .collection("applications")
                        .document(course.getId())
                        .delete()
                        .addOnSuccessListener(unused -> {

                            int currentPosition = holder.getAdapterPosition();

                            if (currentPosition != RecyclerView.NO_POSITION) {
                                courseList.remove(currentPosition);
                                notifyItemRemoved(currentPosition);
                                notifyItemRangeChanged(currentPosition, courseList.size());
                            }

                            Toast.makeText(v.getContext(),
                                    "Application Deleted",
                                    Toast.LENGTH_SHORT).show();
                        })
                        .addOnFailureListener(e -> {
                            Toast.makeText(v.getContext(),
                                    "Delete Failed: " + e.getMessage(),
                                    Toast.LENGTH_LONG).show();
                        });
            });

        } else {

            holder.btnApply.setVisibility(View.VISIBLE);
            holder.btnDelete.setVisibility(View.GONE);

            holder.btnApply.setOnClickListener(v -> {

                FirebaseAuth auth = FirebaseAuth.getInstance();

                if (auth.getCurrentUser() == null) {
                    Toast.makeText(v.getContext(),
                            "Please login first",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                HashMap<String, Object> data = new HashMap<>();

                data.put("name", course.getName());
                data.put("duration", course.getDuration());
                data.put("category", course.getCategory());
                data.put("center", course.getCenter());
                data.put("email", auth.getCurrentUser().getEmail());

                FirebaseFirestore.getInstance()
                        .collection("applications")
                        .add(data)
                        .addOnSuccessListener(documentReference -> {

                            Toast.makeText(v.getContext(),
                                    "Interest Saved",
                                    Toast.LENGTH_SHORT).show();

                            NotificationHelper.showNotification(
                                    v.getContext(),
                                    "NammaSkill",
                                    "Your interest has been saved successfully"
                            );
                        })
                        .addOnFailureListener(e -> {

                            Toast.makeText(v.getContext(),
                                    "Failed: " + e.getMessage(),
                                    Toast.LENGTH_LONG).show();
                        });
            });
        }
    }

    @Override
    public int getItemCount() {
        return courseList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvName, tvDuration, tvCategory, tvCenter;
        Button btnApply, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvName = itemView.findViewById(R.id.tvName);
            tvDuration = itemView.findViewById(R.id.tvDuration);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvCenter = itemView.findViewById(R.id.tvCenter);

            btnApply = itemView.findViewById(R.id.btnApply);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}