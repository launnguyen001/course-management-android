package com.demo.app.activities.admin.schedule;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.demo.app.R;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.demo.app.adapters.ScheduleAdapter;
import com.demo.app.models.ClassRoom;
import com.demo.app.models.Course;
import com.demo.app.models.Schedule;
import com.demo.app.models.ScheduleListItem;
import com.demo.app.models.Subject;
import com.demo.app.services.ClassRoomService;
import com.demo.app.services.CourseService;
import com.demo.app.services.ScheduleService;
import com.demo.app.services.SubjectService;
import com.demo.app.utils.Course_Status;
import com.demo.app.utils.WeekDay;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ScheduleActivity extends AppCompatActivity implements ScheduleAdapter.OnScheduleActionListener {

    private ScheduleService scheduleService;
    private CourseService courseService;
    private ClassRoomService classRoomService;
    private ScheduleAdapter adapter;
    private Spinner spFilterSubject;
    private Spinner spFilterStatus;
    List<Subject> subjectList;
    private SubjectService subjectService;
    private List<ScheduleListItem> scheduleList;
    private RecyclerView rvSchedules;

    private android.widget.TextView txtEmpty;

    private int startMin = -1, endMin = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule);

        initServices();

        initViews();

        setupRecyclerView();

        setupFilters();

        setupActions();
    }
    private void initServices() {

        scheduleService =
                new ScheduleService(this);

        courseService =
                new CourseService(this);

        subjectService =
                new SubjectService(this);

        classRoomService =
                new ClassRoomService(this);
    }
    private void initViews() {

        rvSchedules =
                findViewById(R.id.rvSchedules);

        txtEmpty =
                findViewById(R.id.txtEmpty);

        spFilterSubject =
                findViewById(R.id.spFilterSubject);

        spFilterStatus =
                findViewById(R.id.spFilterStatus);
    }
    private void setupRecyclerView() {

        scheduleList = new ArrayList<>();

        adapter =
                new ScheduleAdapter(
                        scheduleList,
                        this
                );

        rvSchedules.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvSchedules.setAdapter(adapter);
    }
    private void setupFilters() {

        setupSubjectFilter();

        setupStatusFilter();

        setupFilterEvents();
    }
    private void setupSubjectFilter() {

        subjectList =
                subjectService.getAllSubject();

        Subject allSubject = new Subject();

        allSubject.setId(0);
        allSubject.setName("Tất cả môn học");

        subjectList.add(0, allSubject);

        ArrayAdapter<Subject> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        subjectList
                );

        spFilterSubject.setAdapter(adapter);
    }
    private void setupStatusFilter() {

        List<String> statuses =
                new ArrayList<>();

        statuses.add("ALL");
        statuses.add(Course_Status.DRAFT);
        statuses.add(Course_Status.SCHEDULED);
        statuses.add(Course_Status.OPEN);
        statuses.add(Course_Status.ONGOING);
        statuses.add(Course_Status.CLOSED);
        statuses.add(Course_Status.CANCELLED);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        statuses
                );

        spFilterStatus.setAdapter(adapter);
    }
    private void setupFilterEvents() {

        AdapterView.OnItemSelectedListener listener =
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        loadSchedules();
                    }

                    @Override
                    public void onNothingSelected(
                            AdapterView<?> parent) {

                    }
                };

        spFilterSubject.setOnItemSelectedListener(
                listener
        );

        spFilterStatus.setOnItemSelectedListener(
                listener
        );
    }
    private void setupActions() {

        FloatingActionButton fabAdd =
                findViewById(
                        R.id.fabAddSchedule
                );

        fabAdd.setOnClickListener(
                v -> showScheduleDialog(null)
        );

        initSwipeToDelete();

        loadSchedules();
    }
    private void loadSchedules() {

        if (spFilterSubject.getSelectedItem() == null
                || spFilterStatus.getSelectedItem() == null) {
            return;
        }

        Subject subject =
                (Subject) spFilterSubject.getSelectedItem();

        String status =
                spFilterStatus.getSelectedItem()
                        .toString();

        scheduleList.clear();

        scheduleList.addAll(
                scheduleService.filterSchedules(
                        subject.getId(),
                        status
                )
        );

        adapter.notifyDataSetChanged();

        updateEmptyState();
    }
    private void updateEmptyState() {

        boolean isEmpty =
                scheduleList.isEmpty();

        txtEmpty.setVisibility(
                isEmpty
                        ? View.VISIBLE
                        : View.GONE
        );

        rvSchedules.setVisibility(
                isEmpty
                        ? View.GONE
                        : View.VISIBLE
        );
    }
    private void initSwipeToDelete() {
        ItemTouchHelper.SimpleCallback simpleCallback = new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                ScheduleListItem item = scheduleList.get(position);

                new AlertDialog.Builder(ScheduleActivity.this)
                        .setTitle("Xóa lịch học")
                        .setMessage("Bạn chắc chắn muốn xóa?")
                        .setPositiveButton("Xóa", (dialog, which) -> {
                            Schedule schedule = new Schedule();
                            schedule.setId(item.getId());
                            schedule.setCourse_id(item.getCourseId());
                            scheduleService.deleteScheduleSecure(schedule);
                            loadSchedules();
                        })
                        .setNegativeButton("Hủy", (dialog, which) -> adapter.notifyItemChanged(position))
                        .show();
            }
        };
        new ItemTouchHelper(simpleCallback).attachToRecyclerView(rvSchedules);
    }


    private void showScheduleDialog(ScheduleListItem itemToEdit) {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_schedule, null);
        Spinner spCourse = dialogView.findViewById(R.id.spCourse);
        Spinner spRoom = dialogView.findViewById(R.id.spRoom);
        Spinner spWeekday = dialogView.findViewById(R.id.spWeekday);
        EditText etStart = dialogView.findViewById(R.id.etStartTime);
        EditText etEnd = dialogView.findViewById(R.id.etEndTime);

        // Load Courses
        List<Course> courses = courseService.getAllCoursesForSchedule();
        List<String> courseStrings = new ArrayList<>();
        for (Course c : courses) courseStrings.add(c.getCode());
        ArrayAdapter<String> courseAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, courseStrings);
        spCourse.setAdapter(courseAdapter);

        // Load Rooms
        List<ClassRoom> rooms = classRoomService.getAllRooms();
        List<String> roomStrings = new ArrayList<>();
        for (ClassRoom r : rooms) roomStrings.add(r.getRoomname());
        ArrayAdapter<String> roomAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, roomStrings);
        spRoom.setAdapter(roomAdapter);

        // Weekdays
        ArrayAdapter<String> weekAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        WeekDay.getAllDayNames()
                );

        spWeekday.setAdapter(weekAdapter);

        if (itemToEdit != null) {
            for (int i = 0; i < courses.size(); i++) {
                if (courses.get(i).getId() == itemToEdit.getCourseId()) {
                    spCourse.setSelection(i);
                    break;
                }
            }
            for (int i = 0; i < rooms.size(); i++) {
                if (rooms.get(i).getRoomname().equals(itemToEdit.getRoomName())) {
                    spRoom.setSelection(i);
                    break;
                }
            }
            spWeekday.setSelection(itemToEdit.getWeekday() - 1);
            startMin = itemToEdit.getStartMinute();
            endMin = itemToEdit.getEndMinute();
            etStart.setText(String.format("%02d:%02d", startMin / 60, startMin % 60));
            etEnd.setText(String.format("%02d:%02d", endMin / 60, endMin % 60));
        }

        etStart.setOnClickListener(v -> {
            TimePickerDialog picker = new TimePickerDialog(this, (view, h, m) -> {
                startMin = h * 60 + m;
                etStart.setText(String.format("%02d:%02d", h, m));
            }, 8, 0, true);
            picker.show();
        });

        etEnd.setOnClickListener(v -> {
            TimePickerDialog picker = new TimePickerDialog(this, (view, h, m) -> {
                endMin = h * 60 + m;
                etEnd.setText(String.format("%02d:%02d", h, m));
            }, 10, 0, true);
            picker.show();
        });

        new AlertDialog.Builder(this)
                .setTitle(itemToEdit == null ? "Thêm lịch học" : "Sửa lịch học")
                .setView(dialogView)
                .setPositiveButton("Lưu", (dialog, which) -> {
                    if (startMin == -1 || endMin == -1 || startMin >= endMin) {
                        Toast.makeText(this, "Thời gian không hợp lệ", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    int courseId = courses.get(spCourse.getSelectedItemPosition()).getId();
                    int roomId = rooms.get(spRoom.getSelectedItemPosition()).getId();
                    int weekday = spWeekday.getSelectedItemPosition() + 1;

                    String error;
                    if (itemToEdit == null) {
                        error = scheduleService.addScheduleSecure(courseId, roomId, weekday, startMin, endMin);
                    } else {
                        error = scheduleService.updateScheduleSecure(itemToEdit.getId(), courseId, roomId, weekday, startMin, endMin);
                    }

                    if (error != null) {
                        Toast.makeText(this, error, Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(this, "Thành công", Toast.LENGTH_SHORT).show();
                        loadSchedules();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    @Override
    public void onEdit(ScheduleListItem item) {
        showScheduleDialog(item);
    }

}
