package com.demo.app.activities.admin.course;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.demo.app.models.Cohort;
import com.demo.app.models.Lecturer;
import com.demo.app.models.Subject;
import com.demo.app.services.CohortService;
import com.demo.app.services.CourseService;
import com.demo.app.services.LecturerService;
import com.demo.app.services.SubjectService;
import com.demo.app.utils.Course_Status;
import com.demo.app.R;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AddCourseActivity extends AppCompatActivity {

    // Views
    private EditText etCode, etMaxStd, etStartDate, etEndDate;
    private Spinner spinnerSubject, spinnerLecturer, spinnerCohort;
    private Button btnSave, btnCancel;

    // Services
    private CourseService courseService;
    private SubjectService subjectService;
    private LecturerService lecturerService;
    private CohortService cohortService;

    // Data lists
    private List<Subject> subjectList;
    private List<Lecturer> lecturerList;
    private List<Cohort> cohortList;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_course);

        initViews();
        initServices();
        loadSpinners();
        handleDatePickers();
        handleSaveButton();
        handleCancelButton();
    }

    // ─── 1. Ánh xạ View ───────────────────────────────────────────
    private void initViews() {
        etCode         = findViewById(R.id.etCode);
        etMaxStd       = findViewById(R.id.etMaxStd);

        etStartDate    = findViewById(R.id.etStartDate);
        etEndDate      = findViewById(R.id.etEndDate);

        spinnerSubject  = findViewById(R.id.spinnerSubject);
        spinnerLecturer = findViewById(R.id.spinnerLecturer);
        spinnerCohort   = findViewById(R.id.spinnerCohort);

        btnSave   = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);
    }

    // ─── 2. Khởi tạo Service ──────────────────────────────────────
    private void initServices() {
        courseService   = new CourseService(this);
        subjectService  = new SubjectService(this);
        lecturerService = new LecturerService(this);
        cohortService   = new CohortService(this);
    }

    // ─── 3. Load dữ liệu vào Spinner ─────────────────────────────
    private void loadSpinners() {
        // --- Subject ---
        subjectList = subjectService.getAllSubject();
        List<String> subjectNames = new ArrayList<>();
        for (Subject s : subjectList) subjectNames.add(s.getName());
        spinnerSubject.setAdapter(new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, subjectNames));

        // --- Lecturer ---
        lecturerList = lecturerService.getAllLecturer();
        List<String> lecturerNames = new ArrayList<>();
        for (Lecturer l : lecturerList) lecturerNames.add(l.getFullname());
        spinnerLecturer.setAdapter(new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, lecturerNames));

        // --- Cohort ---
        cohortList = cohortService.getAllCohorts();
        List<String> cohortNames = new ArrayList<>();
        for (Cohort c : cohortList) cohortNames.add(c.getCode());
        spinnerCohort.setAdapter(new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, cohortNames));

        // --- Status ---
        //Mac dinh la DRAFT
    }

    // ─── 4. DatePicker cho StartDate và EndDate ───────────────────
    private void handleDatePickers() {
        etStartDate.setFocusable(false);
        etEndDate.setFocusable(false);

        etStartDate.setOnClickListener(v -> showDatePicker(etStartDate, true));
        etEndDate.setOnClickListener(v -> showDatePicker(etEndDate, false));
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

        // Ràng buộc thời điểm hiện tại trở về sau cho ngày bắt đầu
        if (isStartDate) {
            datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
        }

        datePickerDialog.show();
    }

    // ─── 5. Xử lý nút Lưu ────────────────────────────────────────
    private void handleSaveButton() {
        btnSave.setOnClickListener(v -> {
            if (!validateInputs()) return;

            // Lấy ID từ item đang chọn trong Spinner
            int subjectId  = subjectList.get(spinnerSubject.getSelectedItemPosition()).getId();
            int lecturerId = lecturerList.get(spinnerLecturer.getSelectedItemPosition()).getId();
            int cohortId   = cohortList.get(spinnerCohort.getSelectedItemPosition()).getId();

            String code      = etCode.getText().toString().trim();
            String startDate = etStartDate.getText().toString().trim();
            String endDate   = etEndDate.getText().toString().trim();
            int maxStd       = Integer.parseInt(etMaxStd.getText().toString().trim());
            int currentStd   = 0;
            String status    = Course_Status.DRAFT;

            courseService.createCourse(
                    subjectId, lecturerId, cohortId,
                    code, startDate, endDate,
                    maxStd, currentStd, status
            );

            Toast.makeText(this, "Thêm khóa học thành công!", Toast.LENGTH_SHORT).show();
            finish(); // Quay lại CourseActivity, onResume() sẽ tự reload
        });
    }

    // ─── 6. Xử lý nút Hủy ────────────────────────────────────────
    private void handleCancelButton() {
        btnCancel.setOnClickListener(v -> finish());
    }

    // ─── 7. Kiểm tra dữ liệu đầu vào ─────────────────────────────
    private boolean validateInputs() {
        String code = etCode.getText().toString().trim();
        String startStr = etStartDate.getText().toString().trim();
        String endStr = etEndDate.getText().toString().trim();
        String maxStr = etMaxStd.getText().toString().trim();

        if (code.isEmpty()) {
            etCode.setError("Vui lòng nhập mã khóa học");
            return false;
        }
        if (startStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng chọn ngày bắt đầu", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (endStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng chọn ngày kết thúc", Toast.LENGTH_SHORT).show();
            return false;
        }

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            Date startDate = sdf.parse(startStr);
            Date endDate = sdf.parse(endStr);
            Date today = sdf.parse(sdf.format(new Date()));

            if (startDate == null || endDate == null || today == null) {
                Toast.makeText(this,
                        "Lỗi định dạng ngày",
                        Toast.LENGTH_SHORT).show();
                return false;
            }

            if (startDate.before(today)) {
                Toast.makeText(this,
                        "Ngày bắt đầu không thể ở quá khứ",
                        Toast.LENGTH_SHORT).show();
                return false;
            }

            if (!endDate.after(startDate)) {
                Toast.makeText(this,
                        "Ngày kết thúc phải sau ngày bắt đầu",
                        Toast.LENGTH_SHORT).show();
                return false;
            }
        } catch (Exception e) {
            Toast.makeText(this, "Lỗi định dạng ngày", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (maxStr.isEmpty()) {
            etMaxStd.setError("Vui lòng nhập số sinh viên tối đa");
            return false;
        }
        try {

            int maxStd = Integer.parseInt(maxStr);

            if (maxStd <= 0) {

                etMaxStd.setError(
                        "Số lượng tối đa phải lớn hơn 0"
                );

                return false;
            }

        } catch (NumberFormatException e) {

            etMaxStd.setError(
                    "Số lượng tối đa không hợp lệ"
            );

            return false;
        }
        return true;
    }
}