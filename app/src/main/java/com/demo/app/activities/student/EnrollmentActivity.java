package com.demo.app.activities.student;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.demo.app.R;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.app.adapters.AvailableCourseAdapter;
import com.demo.app.adapters.EnrolledResultAdapter;
import com.demo.app.models.AvailableCourseListItem;
import com.demo.app.models.Enrollment;
import com.demo.app.models.EnrollmentListItem;
import com.demo.app.models.Student;
import com.demo.app.services.CourseService;
import com.demo.app.services.EnrollmentService;
import com.google.android.material.tabs.TabLayout;

import java.util.List;

public class EnrollmentActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private View layoutAvailable, layoutEnrolled;
    private RecyclerView rvAvailable, rvEnrolled;
    private TextView txtEmpty;

    private EnrollmentService enrollmentService;
    private CourseService courseService;
    
    private Student currentStudent;
    private List<AvailableCourseListItem> availableList;
    private List<EnrollmentListItem> enrolledList;
    
    private AvailableCourseAdapter availableAdapter;
    private EnrolledResultAdapter enrolledAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enrollment);

        currentStudent = (Student) getIntent().getSerializableExtra("student");
        if (currentStudent == null) {
            Toast.makeText(this, "Không tìm thấy thông tin sinh viên", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initView();
        initServices();
        setupTabs();
        setupRecyclerViews();
        loadData();
    }

    private void initView() {
        tabLayout = findViewById(R.id.tabLayout);
        layoutAvailable = findViewById(R.id.layoutAvailable);
        layoutEnrolled = findViewById(R.id.layoutEnrolled);
        rvAvailable = findViewById(R.id.rvAvailableCourses);
        rvEnrolled = findViewById(R.id.rvEnrolledCourses);
        txtEmpty = findViewById(R.id.txtEmpty);
    }

    private void initServices() {
        enrollmentService = new EnrollmentService(this);
        courseService = new CourseService(this);
    }

    private void setupTabs() {
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    layoutAvailable.setVisibility(View.VISIBLE);
                    layoutEnrolled.setVisibility(View.GONE);
                    loadAvailableCourses();
                } else {
                    layoutAvailable.setVisibility(View.GONE);
                    layoutEnrolled.setVisibility(View.VISIBLE);
                    loadEnrolledCourses();
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void setupRecyclerViews() {
        rvAvailable.setLayoutManager(new LinearLayoutManager(this));
        rvEnrolled.setLayoutManager(new LinearLayoutManager(this));

        // Setup Swipe to Delete for Enrolled Courses
        ItemTouchHelper.SimpleCallback swipeCallback = new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                EnrollmentListItem item = enrolledList.get(position);

                // KIỂM TRA RÀNG BUỘC TIÊN QUYẾT TRƯỚC KHI CHO PHÉP HỦY
                String error = enrollmentService.validateUnenroll(currentStudent.getId(), item.getCourseId());
                if (error != null) {
                    new AlertDialog.Builder(EnrollmentActivity.this)
                            .setTitle("Cảnh báo")
                            .setMessage(error)
                            .setPositiveButton("Đã hiểu", (dialog, which) -> {
                                enrolledAdapter.notifyItemChanged(position);
                            })
                            .setCancelable(false)
                            .show();
                    return;
                }

                new AlertDialog.Builder(EnrollmentActivity.this)
                        .setTitle("Hủy đăng ký")
                        .setMessage("Bạn có chắc chắn muốn hủy học phần " + item.getSubjectName() + "?")
                        .setPositiveButton("Hủy đăng ký", (dialog, which) -> {
                            // Logic hủy TRANSACTIONAL
                            enrollmentService.unenroll(item.getEnrollmentId(), item.getCourseId());
                            
                            Toast.makeText(EnrollmentActivity.this, "Đã hủy đăng ký thành công", Toast.LENGTH_SHORT).show();
                            loadEnrolledCourses();
                        })
                        .setNegativeButton("Quay lại", (dialog, which) -> {
                            enrolledAdapter.notifyItemChanged(position);
                        })
                        .setOnCancelListener(dialog -> {
                            enrolledAdapter.notifyItemChanged(position);
                        })
                        .show();
            }
        };

        new ItemTouchHelper(swipeCallback).attachToRecyclerView(rvEnrolled);
    }

    private void loadData() {
        loadAvailableCourses();
    }

    private void loadAvailableCourses() {
        availableList = enrollmentService.getAvailableCourseListItem(currentStudent.getId());
        if (availableList == null || availableList.isEmpty()) {
            txtEmpty.setVisibility(View.VISIBLE);
            rvAvailable.setVisibility(View.GONE);
        } else {
            txtEmpty.setVisibility(View.GONE);
            rvAvailable.setVisibility(View.VISIBLE);
            availableAdapter = new AvailableCourseAdapter(availableList, item -> {
                // Logic đăng ký TRANSACTIONAL
                Enrollment enrollment = new Enrollment();
                enrollment.setStudent_id(currentStudent.getId());
                enrollment.setCourse_id(item.getCourseId());
                
                enrollmentService.enroll(enrollment);
                
                Toast.makeText(this, "Đăng ký thành công: " + item.getSubjectName(), Toast.LENGTH_SHORT).show();
                loadAvailableCourses(); // Refresh data and status
            });
            rvAvailable.setAdapter(availableAdapter);
        }
    }

    private void loadEnrolledCourses() {
        enrolledList = enrollmentService.getEnrollmentListItem(currentStudent.getId());
        if (enrolledList == null || enrolledList.isEmpty()) {
            txtEmpty.setVisibility(View.VISIBLE);
            rvEnrolled.setVisibility(View.GONE);
        } else {
            txtEmpty.setVisibility(View.GONE);
            rvEnrolled.setVisibility(View.VISIBLE);
            enrolledAdapter = new EnrolledResultAdapter(enrolledList);
            rvEnrolled.setAdapter(enrolledAdapter);
        }
    }
}
