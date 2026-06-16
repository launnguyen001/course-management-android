package com.demo.app.activities.lecturer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.demo.app.activities.MainActivity;
import com.demo.app.managers.SessionManager;
import com.demo.app.models.Lecturer;
import com.demo.app.R;

public class LecturerHomeActivity extends AppCompatActivity {

    TextView txtDepartment;
    TextView txtFullName;
    Button btnLogout;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lecturer_home);

        txtDepartment = findViewById(R.id.txtDepartment);
        txtFullName = findViewById(R.id.txtFullName);
        btnLogout = findViewById(R.id.btnLogout);
        sessionManager = new SessionManager(this);

        Lecturer lecturer =
                (Lecturer)
                        getIntent().getSerializableExtra("lecturer");

        if (lecturer == null) {
            finish();
            return;
        }

        txtDepartment.setText(lecturer.getDepartment_id());
        txtFullName.setText(lecturer.getFullname());

        btnLogout.setOnClickListener(v -> {

            sessionManager.logout();

            Intent intent =
                    new Intent(
                            LecturerHomeActivity.this,
                            MainActivity.class
                    );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK
            );
            startActivity(intent);

        });

    }
}