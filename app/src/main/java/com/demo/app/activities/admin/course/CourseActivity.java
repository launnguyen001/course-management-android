package com.demo.app.activities.admin.course;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.app.adapters.CourseAdapter;
import com.demo.app.models.CourseListItem;
import com.demo.app.services.CourseService;
import com.demo.app.R;
import com.demo.app.activities.admin.course.AddCourseActivity;

import java.util.List;

public class CourseActivity extends AppCompatActivity {

    private RecyclerView rvCourses;
    private TextView txtEmpty;
    private Button btnAddCourse;

    private CourseService courseService;
    private List<CourseListItem> courseList;
    private CourseAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course);

        initView();
        initService();
        initRecyclerView();
        loadData();
        handleAddButton();
    }

    private void initView() {
        rvCourses = findViewById(R.id.rvCourses);
        txtEmpty = findViewById(R.id.txtEmpty);
        btnAddCourse = findViewById(R.id.btnAddCourse);
    }

    private void initService() {
        courseService = new CourseService(this);
    }

    private void initRecyclerView() {
        rvCourses.setLayoutManager(
                new LinearLayoutManager(this)
        );
        ItemTouchHelper.SimpleCallback simpleCallback =
                new ItemTouchHelper.SimpleCallback(
                        0,
                        ItemTouchHelper.LEFT
                ) {
                    @Override
                    public boolean onMove(
                            @NonNull RecyclerView recyclerView,
                            @NonNull RecyclerView.ViewHolder viewHolder,
                            @NonNull RecyclerView.ViewHolder target
                    ) {
                        return false;
                    }

                    @Override
                    public void onSwiped(
                            @NonNull RecyclerView.ViewHolder viewHolder,
                            int direction
                    ) {

                        int position = viewHolder.getAdapterPosition();

                        CourseListItem course = courseList.get(position);

                        new AlertDialog.Builder(CourseActivity.this)
                                .setTitle("Xóa khóa học")
                                .setMessage("Bạn chắc chắn muốn xóa?")
                                .setPositiveButton("Xóa", (dialog, which) -> {

                                    courseService.deleteCourseById(course.getId());

                                    loadData();

                                })
                                .setNegativeButton("Hủy", (dialog, which) -> {
                                    adapter.notifyItemChanged(position);
                                })
                                .show();
                    }
                };

        new ItemTouchHelper(simpleCallback)
                .attachToRecyclerView(rvCourses);
    }


    private void loadData() {

        courseList = courseService.getAllCourseListItem();

        if (courseList == null || courseList.isEmpty()) {
            txtEmpty.setVisibility(View.VISIBLE);
            rvCourses.setVisibility(View.GONE);
            return;
        }

        txtEmpty.setVisibility(View.GONE);
        rvCourses.setVisibility(View.VISIBLE);

        adapter = new CourseAdapter(
                courseList,
                course -> {
                    Intent intent = new Intent(
                            CourseActivity.this,
                            CourseDetailActivity.class
                    );

                    intent.putExtra("course_id", course.getId());
                    startActivity(intent);
                }
        );

        rvCourses.setAdapter(adapter);
    }

    private void handleAddButton() {
        btnAddCourse.setOnClickListener(v -> {
            Intent intent =
                    new Intent(this, AddCourseActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }
}