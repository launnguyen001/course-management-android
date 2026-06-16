package com.demo.app.activities.student;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.app.adapters.EnrolledResultAdapter;
import com.demo.app.models.EnrollmentListItem;
import com.demo.app.models.Student;
import com.demo.app.services.EnrollmentService;
import com.demo.app.R;
import com.demo.app.activities.student.ProfileStudentActivity;
import com.demo.app.activities.student.EnrollmentActivity;

import java.util.List;

public class StudentHomeActivity extends AppCompatActivity {

    private TextView tvWelcome, txtEmptySchedule;
    private ImageButton btnProfile;
    private Button btnEnrollment, btnRefresh;
    private RecyclerView rvSchedule;
    
    private EnrollmentService enrollmentService;
    private Student currentStudent;
    private EnrolledResultAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_home);

        currentStudent = (Student) getIntent().getSerializableExtra("student");
        if (currentStudent == null) {
            finish();
            return;
        }

        initView();
        initService();
        setupListeners();
        loadSchedule();
    }

    private void initView() {
        tvWelcome = findViewById(R.id.tvWelcome);
        txtEmptySchedule = findViewById(R.id.txtEmptySchedule);
        btnProfile = findViewById(R.id.btnProfile);
        btnEnrollment = findViewById(R.id.btnEnrollment);
        btnRefresh = findViewById(R.id.btnRefresh);
        rvSchedule = findViewById(R.id.rvStudentSchedule);
        
        tvWelcome.setText("Chào mừng, " + currentStudent.getFullname() + "!");
        rvSchedule.setLayoutManager(new LinearLayoutManager(this));
    }

    private void initService() {
        enrollmentService = new EnrollmentService(this);
    }

    private void setupListeners() {
        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(this, ProfileStudentActivity.class);
            intent.putExtra("student", currentStudent);
            startActivity(intent);
        });

        btnEnrollment.setOnClickListener(v -> {
            Intent intent = new Intent(this, EnrollmentActivity.class);
            intent.putExtra("student", currentStudent);
            startActivity(intent);
        });

        btnRefresh.setOnClickListener(v -> loadSchedule());
    }

    private void loadSchedule() {
        List<EnrollmentListItem> ongoingList = enrollmentService.getOngoingEnrollments(currentStudent.getId());
        
        if (ongoingList == null || ongoingList.isEmpty()) {
            txtEmptySchedule.setVisibility(View.VISIBLE);
            rvSchedule.setVisibility(View.GONE);
        } else {
            txtEmptySchedule.setVisibility(View.GONE);
            rvSchedule.setVisibility(View.VISIBLE);
            // Reuse EnrolledResultAdapter as it shows the same fields (subject, code, time)
            adapter = new EnrolledResultAdapter(ongoingList);
            rvSchedule.setAdapter(adapter);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSchedule();
    }
}
