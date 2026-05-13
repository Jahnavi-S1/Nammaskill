package com.example.nammaskill;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EditText etSearch;

    Button btnAll, btnTechnical, btnIT, btnHuman, btnBusiness;
    Button btnMyApplications;

    CourseAdapter adapter;
    ArrayList<Course> courseList;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        recyclerView = findViewById(R.id.recyclerCourses);
        etSearch = findViewById(R.id.etSearch);

        btnAll = findViewById(R.id.btnAll);
        btnTechnical = findViewById(R.id.btnTechnical);
        btnIT = findViewById(R.id.btnIT);
        btnHuman = findViewById(R.id.btnHuman);
        btnBusiness = findViewById(R.id.btnBusiness);

        btnMyApplications = findViewById(R.id.btnMyApplications);

        mAuth = FirebaseAuth.getInstance();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // COURSE LIST
        courseList = new ArrayList<>();

        courseList.add(new Course(
                "",
                "Electrician",
                "3 Months",
                "Technical",
                "Bangalore Skill Center"
        ));

        courseList.add(new Course(
                "",
                "Welding",
                "3 Months",
                "Technical",
                "Mysore Skill Center"
        ));

        courseList.add(new Course(
                "",
                "Web Development",
                "5 Months",
                "IT",
                "Bangalore IT Center"
        ));

        courseList.add(new Course(
                "",
                "Data Entry",
                "2 Months",
                "IT",
                "Hubli Digital Center"
        ));

        courseList.add(new Course(
                "",
                "Tailoring",
                "2 Months",
                "Human Skills",
                "Women Skill Center"
        ));

        courseList.add(new Course(
                "",
                "Digital Marketing",
                "3 Months",
                "Business",
                "Startup Training Center"
        ));

        adapter = new CourseAdapter(courseList, false);
        recyclerView.setAdapter(adapter);

        // SEARCH FUNCTION
        etSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                ArrayList<Course> filteredList = new ArrayList<>();

                for (Course course : courseList) {

                    if (course.getName().toLowerCase()
                            .contains(s.toString().toLowerCase())) {

                        filteredList.add(course);
                    }
                }

                adapter = new CourseAdapter(filteredList, false);
                recyclerView.setAdapter(adapter);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        // CATEGORY FILTERS
        btnTechnical.setOnClickListener(v -> filter("Technical"));

        btnIT.setOnClickListener(v -> filter("IT"));

        btnHuman.setOnClickListener(v -> filter("Human Skills"));

        btnBusiness.setOnClickListener(v -> filter("Business"));

        btnAll.setOnClickListener(v -> {
            adapter = new CourseAdapter(courseList, false);
            recyclerView.setAdapter(adapter);
        });

        // MY APPLICATIONS BUTTON
        btnMyApplications.setOnClickListener(v -> {
            startActivity(new Intent(this, MyApplicationsActivity.class));
        });
    }

    // FILTER METHOD
    private void filter(String category) {

        ArrayList<Course> filtered = new ArrayList<>();

        for (Course c : courseList) {

            if (c.getCategory().equalsIgnoreCase(category)) {
                filtered.add(c);
            }
        }

        adapter = new CourseAdapter(filtered, false);
        recyclerView.setAdapter(adapter);
    }

    // MENU
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.menu_home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuAccount) {

            startActivity(new Intent(this, AccountActivity.class));
        }

        else if (id == R.id.menuMyApplications) {

            startActivity(new Intent(this, MyApplicationsActivity.class));
        }

        else if (id == R.id.menuAbout) {

            startActivity(new Intent(this, AboutActivity.class));
        }

        else if (id == R.id.menuHelp) {

            startActivity(new Intent(this, HelpActivity.class));
        }

        else if (id == R.id.menuLogout) {

            mAuth.signOut();

            startActivity(new Intent(this, MainActivity.class));
            finish();
        }

        else if (id == R.id.menuSuccess) {

            startActivity(new Intent(this, SuccessStoriesActivity.class));
        }

        else if (id == R.id.menuMap) {

            startActivity(new Intent(this, MapActivity.class));
        }

        return super.onOptionsItemSelected(item);
    }
}