package com.demo.app.activities.admin.course;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.demo.app.models.Cohort;
import com.demo.app.models.Course;
import com.demo.app.models.Lecturer;
import com.demo.app.models.Subject;
import com.demo.app.services.CohortService;
import com.demo.app.services.CourseService;
import com.demo.app.services.LecturerService;
import com.demo.app.services.ScheduleService;
import com.demo.app.services.SubjectService;
import com.demo.app.utils.Course_Status;
import com.demo.app.R;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CourseDetailActivity extends AppCompatActivity {

    private TextView tvCourseCode;

    private EditText etCode;
    private EditText etStartDate;
    private EditText etEndDate;
    private EditText etMaxStd;
    private EditText etCurrentStd;

    private Spinner spinnerSubject;
    private Spinner spinnerLecturer;
    private Spinner spinnerCohort;
    private Spinner spinnerStatus;

    private Button btnCancel;
    private Button btnUpdate;

    private CourseService courseService;
    private SubjectService subjectService;
    private LecturerService lecturerService;
    private CohortService cohortService;
    private ScheduleService scheduleService;

    private Course course;

    private List<Subject> subjectList;
    private List<Lecturer> lecturerList;
    private List<Cohort> cohortList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_detail);

        initView();
        initService();

        int courseId =
                getIntent().getIntExtra(
                        "course_id",
                        -1
                );

        if (courseId == -1) {
            finish();
            return;
        }

        course =
                courseService.getCourseById(courseId);

        if (course == null) {
            finish();
            return;
        }

        loadSpinnerData();
        bindData();
        handleEvents();
    }
    private boolean canEditStartDate = true;
    private boolean canEditEndDate = true;
    private void applyEditRules(){

        boolean draft =
                course.getStatus()
                        .equals(Course_Status.DRAFT);


        etCode.setEnabled(draft);


        spinnerSubject.setEnabled(draft);


        spinnerLecturer.setEnabled(draft);


        spinnerCohort.setEnabled(draft);


        etCurrentStd.setEnabled(false);

    }
    private void initView() {

        tvCourseCode = findViewById(R.id.tvCourseCode);

        etCode = findViewById(R.id.etCode);
        etStartDate = findViewById(R.id.etStartDate);
        etEndDate = findViewById(R.id.etEndDate);
        etMaxStd = findViewById(R.id.etMaxStd);
        etCurrentStd = findViewById(R.id.etCurrentStd);

        spinnerSubject =
                findViewById(R.id.spinnerSubject);

        spinnerLecturer =
                findViewById(R.id.spinnerLecturer);

        spinnerCohort =
                findViewById(R.id.spinnerCohort);

        spinnerStatus =
                findViewById(R.id.spinnerStatus);

        btnCancel =
                findViewById(R.id.btnCancel);

        btnUpdate =
                findViewById(R.id.btnUpdate);
    }

    private void initService() {

        courseService =
                new CourseService(this);

        subjectService =
                new SubjectService(this);

        lecturerService =
                new LecturerService(this);

        cohortService =
                new CohortService(this);
        scheduleService=
                new ScheduleService(this);
    }

    private void loadSpinnerData() {

        subjectList =
                subjectService.getAllSubject();

        lecturerList =
                lecturerService.getAllLecturer();

        cohortList =
                cohortService.getAllCohorts();

        ArrayAdapter<Subject> subjectAdapter =
                new ArrayAdapter<>(
                        this,
                        R.layout.spinner_item,
                        subjectList
                );

        subjectAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerSubject.setAdapter(subjectAdapter);

        ArrayAdapter<Lecturer> lecturerAdapter =
                new ArrayAdapter<>(
                        this,
                        R.layout.spinner_item,
                        lecturerList
                );

        lecturerAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerLecturer.setAdapter(lecturerAdapter);

        ArrayAdapter<Cohort> cohortAdapter =
                new ArrayAdapter<>(
                        this,
                        R.layout.spinner_item,
                        cohortList
                );

        cohortAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerCohort.setAdapter(cohortAdapter);


        ArrayAdapter<String> statusAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        Course_Status.getAllStatus()
                );

        spinnerStatus.setAdapter(statusAdapter);
    }

    private void bindData() {

        tvCourseCode.setText(
                course.getCode()
        );

        etCode.setText(
                course.getCode()
        );

        etStartDate.setText(
                course.getStartdate()
        );
        try {
            SimpleDateFormat sdf =
                    new SimpleDateFormat(
                            "yyyy-MM-dd",
                            Locale.getDefault()
                    );

            Date startDate =
                    sdf.parse(course.getStartdate());

            Date today =
                    sdf.parse(sdf.format(new Date()));

            // Khóa học đã bắt đầu hoặc đang diễn ra
            if (!startDate.after(today)) {
                canEditStartDate = false;
            }
            if (Course_Status.ONGOING.equals(course.getStatus())
                    || Course_Status.CLOSED.equals(course.getStatus())
                    || Course_Status.CANCELLED.equals(course.getStatus())) {


                canEditStartDate = false;
                canEditEndDate = false;
            }

        } catch (ParseException e) {
            Toast.makeText(
                    this,
                    "Lỗi dữ liệu ngày",
                    Toast.LENGTH_SHORT
            ).show();
        }

        etEndDate.setText(
                course.getEnddate()
        );

        etMaxStd.setText(
                String.valueOf(
                        course.getMaxstd()
                )
        );

        etCurrentStd.setText(
                String.valueOf(
                        course.getCurrentstd()
                )
        );
        // Khóa không cho sửa trực tiếp
        applyEditRules();

        setSelectedSubject();
        setSelectedLecturer();
        setSelectedCohort();
        setSelectedStatus();
    }

    private void setSelectedSubject() {

        for (int i = 0; i < subjectList.size(); i++) {

            if (subjectList.get(i).getId()
                    == course.getSubject_id()) {

                spinnerSubject.setSelection(i);
                break;
            }
        }
    }

    private void setSelectedLecturer() {

        for (int i = 0; i < lecturerList.size(); i++) {

            if (lecturerList.get(i).getId()
                    == course.getLecturer_id()) {

                spinnerLecturer.setSelection(i);
                break;
            }
        }
    }

    private void setSelectedCohort() {

        for (int i = 0; i < cohortList.size(); i++) {

            if (cohortList.get(i).getId()
                    == course.getCohort_id()) {

                spinnerCohort.setSelection(i);
                break;
            }
        }
    }

    private void setSelectedStatus() {

        String[] statuses = Course_Status.getAllStatus();

        for (int i = 0; i < statuses.length; i++) {

            if (statuses[i].equals(course.getStatus())) {

                spinnerStatus.setSelection(i);
                break;
            }
        }
    }

    private void handleEvents() {

        etStartDate.setFocusable(false);
        etEndDate.setFocusable(false);

        etStartDate.setOnClickListener(v -> {

            if (!canEditStartDate) {

                Toast.makeText(
                        this,
                        "Khóa học đã bắt đầu, không thể sửa ngày bắt đầu",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            showDatePicker(etStartDate, true);
        });
        etEndDate.setOnClickListener(v -> {
            if (!canEditEndDate) {

                Toast.makeText(
                        this,
                        "Khóa học đã kết thúc hoặc đang diễn ra, không thể sửa ngày kết thúc",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }
            showDatePicker(etEndDate, false);
        });

        btnCancel.setOnClickListener(
                v -> finish()
        );

        btnUpdate.setOnClickListener(v -> {
            if (!validateInputs()) return;
            if (!validateStatus()) return;

            Subject subject =
                    subjectList.get(
                            spinnerSubject.getSelectedItemPosition()
                    );

            Lecturer lecturer =
                    lecturerList.get(
                            spinnerLecturer.getSelectedItemPosition()
                    );

            Cohort cohort =
                    cohortList.get(
                            spinnerCohort.getSelectedItemPosition()
                    );

            courseService.updateCourse(
                    course.getId(),

                    subject.getId(),

                    lecturer.getId(),

                    cohort.getId(),

                    etCode.getText()
                            .toString()
                            .trim(),

                    etStartDate.getText()
                            .toString()
                            .trim(),

                    etEndDate.getText()
                            .toString()
                            .trim(),

                    Integer.parseInt(
                            etMaxStd.getText()
                                    .toString()
                                    .trim()
                    ),

                    Integer.parseInt(
                            etCurrentStd.getText()
                                    .toString()
                                    .trim()
                    ),

                    spinnerStatus
                            .getSelectedItem()
                            .toString()

            );

            Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void showDatePicker(EditText targetField, boolean isStartDate) {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    // Format: yyyy/mm/dd
                    String date = String.format(
                            Locale.getDefault(),
                            "%04d-%02d-%02d",
                            year,
                            month + 1,
                            dayOfMonth
                    );
                    targetField.setText(date);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        if (isStartDate) {
            datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
        }
        datePickerDialog.show();
    }

    private boolean validateInputs() {
        String startStr = etStartDate.getText().toString().trim();
        String endStr = etEndDate.getText().toString().trim();

        if (etCode.getText().toString().trim().isEmpty()) {
            etCode.setError("Vui lòng nhập mã");
            return false;
        }

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            Date startDate = sdf.parse(startStr);
            Date endDate = sdf.parse(endStr);

            if (!endDate.after(startDate)) {
                Toast.makeText(this, "Ngày kết thúc phải sau ngày bắt đầu", Toast.LENGTH_SHORT).show();
                return false;
            }
        } catch (Exception e) {
            Toast.makeText(this, "Vui lòng chọn ngày hợp lệ", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (etMaxStd.getText().toString().trim().isEmpty()) {
            etMaxStd.setError("Nhập số tối đa");
            return false;
        }
        int maxStd = Integer.parseInt(etMaxStd.getText().toString().trim());
        int currentStd = course.getCurrentstd(); // lấy từ course, không từ EditText

        if (maxStd < currentStd) {
            etMaxStd.setError("Số tối đa không được nhỏ hơn số học viên hiện tại (" + currentStd + ")");
            return false;
        }
        return true;
    }
    private boolean validateStatus() {

        String newStatus =
                spinnerStatus.getSelectedItem().toString();

        int scheduleCount =
                scheduleService.countByCourseId(course.getId());
        String currentStatus = course.getStatus();

        try {

            SimpleDateFormat sdf =
                    new SimpleDateFormat(
                            "yyyy-MM-dd",
                            Locale.getDefault()
                    );

            Date startDate =
                    sdf.parse(course.getStartdate());

            Date endDate =
                    sdf.parse(course.getEnddate());

            Date today =
                    sdf.parse(sdf.format(new Date()));
            // 0. Conflic logic
            if (scheduleCount == 0 && Course_Status.SCHEDULED.equals(newStatus) ||
                    scheduleCount == 0 && Course_Status.OPEN.equals(newStatus)) {

                Toast.makeText(
                        this,
                        "Khóa học chua duoc xep lich",
                        Toast.LENGTH_SHORT
                ).show();

                return false;
            }
           // 1. ONGOING không được thay
            if (Course_Status.ONGOING.equals(currentStatus)
                    && !Course_Status.ONGOING.equals(newStatus)) {

                Toast.makeText(
                        this,
                        "Khóa học đang diễn ra, trạng thái do hệ thống quản lý",
                        Toast.LENGTH_SHORT
                ).show();

                return false;
            }

            // 2. Có lịch thì không được về DRAFT
            if (scheduleCount > 0
                    && Course_Status.DRAFT.equals(newStatus)) {

                Toast.makeText(
                        this,
                        "Khóa học đã có lịch, không thể chuyển về DRAFT",
                        Toast.LENGTH_SHORT
                ).show();

                return false;
            }

            // 3. Đã có sinh viên đăng ký thì không được CANCELLED
            if ((course.getCurrentstd() > 0)
                    && Course_Status.CANCELLED.equals(newStatus)) {

                Toast.makeText(
                        this,
                        "Khóa học đã có sinh viên đăng ký, không thể CANCELLED",
                        Toast.LENGTH_SHORT
                ).show();

                return false;
            }
            // 4. khong duoc ONGOING
            if (Course_Status.ONGOING.equals(newStatus)) {

                Toast.makeText(
                        this,
                        "Trạng thái ONGOING được hệ thống tự cập nhật",
                        Toast.LENGTH_SHORT
                ).show();

                return false;
            }
            // 5. không được CLOSED
            if (Course_Status.CLOSED.equals(newStatus)) {

                Toast.makeText(
                        this,
                        "CLOSED được hệ thống tự cập nhật",
                        Toast.LENGTH_SHORT
                ).show();

                return false;
            }

            // 6. CLOSED là trạng thái cuối
            if (Course_Status.CLOSED.equals(course.getStatus())
                    && !Course_Status.CLOSED.equals(newStatus)) {

                Toast.makeText(
                        this,
                        "Khóa học đã CLOSED, không thể thay đổi trạng thái",
                        Toast.LENGTH_SHORT
                ).show();

                return false;
            }
            // 7. CANCELLED là trạng thái cuối
            if (Course_Status.CANCELLED.equals(currentStatus)
                    && !Course_Status.CANCELLED.equals(newStatus)) {


                Toast.makeText(
                        this,
                        "Khóa học đã bị hủy",
                        Toast.LENGTH_SHORT
                ).show();


                return false;
            }

        } catch (ParseException e) {

            Toast.makeText(
                    this,
                    "Lỗi dữ liệu ngày",
                    Toast.LENGTH_SHORT
            ).show();

            return false;
        }

        return true;
    }
}