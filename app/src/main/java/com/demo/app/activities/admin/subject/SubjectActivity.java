package com.demo.app.activities.admin.subject;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.app.adapters.SubjectAdapter;
import com.demo.app.models.Subject;
import com.demo.app.services.SubjectService;
import com.demo.app.R;
import com.demo.app.activities.admin.subject.AddSubjectActivity;

import java.util.List;

public class SubjectActivity extends AppCompatActivity {
    private SubjectAdapter adapter;

    private List<Subject> subjectList;

    private RecyclerView rvSubject;

    private TextView txtEmpty;

    private SubjectService subjectService;

    Button btnAddSubject;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_subject);

        rvSubject = findViewById(R.id.rvSubjects);
        txtEmpty = findViewById(R.id.txtEmpty);
        subjectService = new SubjectService(this);
        btnAddSubject = findViewById(R.id.btnAddSubject);

        btnAddSubject.setOnClickListener(v -> {

            Intent intent = new Intent(SubjectActivity.this, AddSubjectActivity.class);
            startActivity(intent);

        });

        loadCourses();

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

                        int position =
                                viewHolder.getAdapterPosition();

                        Subject subject =
                                subjectList.get(position);

                        new AlertDialog.Builder(SubjectActivity.this)
                                .setTitle("Xóa môn học")
                                .setMessage("Bạn chắc chắn muốn xóa?")
                                .setPositiveButton("Xóa",
                                        (dialog, which) -> {

                                            subjectService.deleteSubject(subject);

                                            loadCourses();

                                        })
                                .setNegativeButton("Hủy",
                                        (dialog, which) ->
                                                adapter.notifyItemChanged(position)
                                        )
                                .show();
                    }
                };

        ItemTouchHelper itemTouchHelper =
                new ItemTouchHelper(simpleCallback);

        itemTouchHelper.attachToRecyclerView(rvSubject);
    }

    private void loadCourses() {

        subjectList =
                subjectService.getAllSubject();

        if(subjectList.isEmpty()){

            txtEmpty.setVisibility(View.VISIBLE);

            rvSubject.setVisibility(View.GONE);

            return;
        }

        txtEmpty.setVisibility(View.GONE);

        rvSubject.setVisibility(View.VISIBLE);

        rvSubject.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter =
                new SubjectAdapter(
                        subjectList,
                        subject -> {

                            Intent intent =
                                    new Intent(
                                            SubjectActivity.this,
                                            EditSubjectActivity.class
                                    );

                            intent.putExtra("subject", subject);

                            startActivity(intent);

                        }
                );

        rvSubject.setAdapter(adapter);
    }
    @Override
    protected void onResume() {

        super.onResume();

        loadCourses();
    }
}