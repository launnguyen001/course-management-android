package com.demo.app.activities.admin;

import android.content.Intent;
import android.os.Bundle;

import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.demo.app.activities.MainActivity;
import com.demo.app.activities.admin.course.CourseActivity;
import com.demo.app.activities.admin.schedule.ScheduleActivity;
import com.demo.app.activities.admin.subject.SubjectActivity;
import com.demo.app.managers.SessionManager;
import com.demo.app.R;


public class AdminHomeActivity
        extends AppCompatActivity {
    private SessionManager sessionManager;
    Button btnGoSubject;
    Button btnGoCourse;
    Button btnGoSchedule;
    ImageButton btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_admin_home);

        btnGoSubject = findViewById(R.id.btnGoSubject);
        btnGoSubject.setOnClickListener(v->{
            Intent intent =new Intent(AdminHomeActivity.this,
                    SubjectActivity.class);
            startActivity(intent);

        });

        btnGoCourse = findViewById(R.id.btnGoCourse);
        btnGoCourse.setOnClickListener(v->{
            Intent intent =new Intent(AdminHomeActivity.this,
                    CourseActivity.class);
            startActivity(intent);

        });

        btnGoSchedule = findViewById(R.id.btnGoSchedule);
        btnGoSchedule.setOnClickListener(v->{
            Intent intent = new Intent(AdminHomeActivity.this, ScheduleActivity.class);
            startActivity(intent);
        });

        sessionManager = new SessionManager(this);
        btnLogout = findViewById(R.id.btnLogout);

        btnLogout.setOnClickListener(v -> {

            sessionManager.logout();

            Intent intent =
                    new Intent(
                            AdminHomeActivity.this,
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