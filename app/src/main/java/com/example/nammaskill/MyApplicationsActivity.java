package com.example.nammaskill;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class MyApplicationsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<Course> courseList;
    CourseAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_applications);

        recyclerView = findViewById(R.id.recyclerViewApplications);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        courseList = new ArrayList<>();
        adapter = new CourseAdapter(courseList, true);
        recyclerView.setAdapter(adapter);

        loadApplications();
    }

    private void loadApplications() {

        if (FirebaseAuth.getInstance().getCurrentUser() == null) {
            Toast.makeText(this, "Please login first", Toast.LENGTH_SHORT).show();
            return;
        }

        String email = FirebaseAuth.getInstance()
                .getCurrentUser()
                .getEmail();

        FirebaseFirestore.getInstance()
                .collection("applications")
                .whereEqualTo("email", email)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    courseList.clear();

                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {

                        String id = document.getId();

                        String name = document.getString("name");
                        String duration = document.getString("duration");
                        String category = document.getString("category");
                        String center = document.getString("center");

                        if (center == null || center.isEmpty()) {
                            center = "Nearby Skill Center";
                        }

                        Course course = new Course(
                                id,
                                name,
                                duration,
                                category,
                                center
                        );

                        courseList.add(course);
                    }

                    adapter.notifyDataSetChanged();

                    if (courseList.isEmpty()) {
                        Toast.makeText(this,
                                "No applications found",
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this,
                            "Failed: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
    }
}