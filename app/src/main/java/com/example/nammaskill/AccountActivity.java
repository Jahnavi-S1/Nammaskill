package com.example.nammaskill;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class AccountActivity extends AppCompatActivity {

    TextView tvEmail, tvUserId;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_account);

        tvEmail = findViewById(R.id.tvEmail);

        tvUserId = findViewById(R.id.tvUserId);

        mAuth = FirebaseAuth.getInstance();

        FirebaseUser user = mAuth.getCurrentUser();

        if (user != null) {

            tvEmail.setText("Email: " + user.getEmail());

            tvUserId.setText("User ID: " + user.getUid());
        }
    }
}