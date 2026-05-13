package com.example.nammaskill;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CourseDetailsActivity extends AppCompatActivity {

    TextView name, duration, center, category;
    Button apply;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_details);

        name = findViewById(R.id.txtDetailName);
        duration = findViewById(R.id.txtDetailDuration);
        center = findViewById(R.id.txtDetailCenter);
        category = findViewById(R.id.txtDetailCategory);
        apply = findViewById(R.id.btnApplyNow);

        String courseName = getIntent().getStringExtra("name");
        String courseDuration = getIntent().getStringExtra("duration");
        String courseCenter = getIntent().getStringExtra("center");
        String courseCategory = getIntent().getStringExtra("category");

        name.setText(courseName);
        duration.setText("Duration: " + courseDuration);
        center.setText("Center: " + courseCenter);
        category.setText("Category: " + courseCategory);

        apply.setOnClickListener(v -> {

            Course appliedCourse = new Course(
                    "",
                    courseName,
                    courseDuration,
                    courseCategory,
                    courseCenter
            );

            ApplicationManager.appliedCourses.add(appliedCourse);

            Toast.makeText(this, "Application Submitted", Toast.LENGTH_SHORT).show();
        });
    }
}