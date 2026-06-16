package com.demo.app.activities.student;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.demo.app.activities.MainActivity;
import com.demo.app.managers.SessionManager;
import com.demo.app.models.Cohort;
import com.demo.app.models.Student;
import com.demo.app.services.CohortService;
import com.demo.app.R;

public class ProfileStudentActivity extends AppCompatActivity {

    TextView txtStudentCode, txtFullName, txtCohort;
    Button btnLogout;
    private SessionManager sessionManager;
    private CohortService cohortService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_student);

        txtStudentCode = findViewById(R.id.txtStudentCode);
        txtFullName = findViewById(R.id.txtFullName);
        txtCohort = findViewById(R.id.txtCohort);
        btnLogout = findViewById(R.id.btnLogout);

        sessionManager = new SessionManager(this);
        cohortService = new CohortService(this);

        Student student = (Student) getIntent().getSerializableExtra("student");

        if (student != null) {
            txtStudentCode.setText(student.getStudentcode());
            txtFullName.setText(student.getFullname());
            Cohort cohort = cohortService.getCohortById(student.getCohort_id());
            if (cohort != null) {
                txtCohort.setText(cohort.getCode());
            } else {
                txtCohort.setText("N/A");
            }
        }

        btnLogout.setOnClickListener(v -> {
            sessionManager.logout();
            Intent intent = new Intent(ProfileStudentActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
