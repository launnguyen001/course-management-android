package com.demo.app.database;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.demo.app.dao.ClassAdvisorDao;
import com.demo.app.dao.CohortDao;
import com.demo.app.dao.CourseDao;
import com.demo.app.dao.CurriculumDao;
import com.demo.app.dao.DepartmentDao;
import com.demo.app.dao.EnrollmentDao;
import com.demo.app.dao.LecturerDao;
import com.demo.app.dao.ClassRoomDao;
import com.demo.app.dao.MajorDao;
import com.demo.app.dao.PrerequisiteDao;
import com.demo.app.dao.ScheduleDao;
import com.demo.app.dao.StudentClassDao;
import com.demo.app.dao.StudentDao;
import com.demo.app.dao.SubjectDao;
import com.demo.app.dao.UserDao;

import com.demo.app.models.ClassAdvisor;
import com.demo.app.models.ClassRoom;
import com.demo.app.models.Cohort;
import com.demo.app.models.Curriculum;
import com.demo.app.models.Department;
import com.demo.app.models.Enrollment;
import com.demo.app.models.Lecturer;
import com.demo.app.models.Major;
import com.demo.app.models.Prerequisite;
import com.demo.app.models.Schedule;
import com.demo.app.models.Student;
import com.demo.app.models.StudentClass;
import com.demo.app.models.User;
import com.demo.app.models.Subject;
import com.demo.app.models.Course;



@Database(
        entities = {
                User.class,
                Student.class,
                Lecturer.class,
                Department.class,
                Major.class,
                Subject.class,
                StudentClass.class,
                Cohort.class,
                ClassRoom.class,
                Course.class,
                Curriculum.class,
                Prerequisite.class,
                Schedule.class,
                ClassAdvisor.class,
                Enrollment.class
        },
        version = 3,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract UserDao userDao();

    public abstract StudentDao studentDao();

    public abstract LecturerDao lecturerDao();
    public abstract SubjectDao subjectDao();
    public abstract CohortDao cohortDao();
    public abstract ClassRoomDao classroomDao();
    public abstract CourseDao courseDao();
    public abstract DepartmentDao departmentDao();
    public abstract MajorDao majorDao();
    public abstract StudentClassDao studentClassDao();
    public abstract CurriculumDao curriculumDao();
    public abstract PrerequisiteDao prerequisiteDao();
    public abstract ScheduleDao scheduleDao();
    public abstract ClassAdvisorDao classAdvisorDao();
    public abstract EnrollmentDao enrollmentDao();

    public static synchronized AppDatabase getInstance(Context context) {

        if (instance == null) {

            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "hitc_database_v5"
                    )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .addCallback(seedCallback)
                    .build();
        }

        return instance;
    }


    private static final Callback seedCallback = new Callback() {

        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            try {
                android.util.Log.d("DB_SEED", "START");
                long now = System.currentTimeMillis();

                // 1. DEPARTMENTS
                db.execSQL("INSERT INTO departments(name,code,created_at) VALUES ('Cong Nghe Thong Tin','CNTT'," + now + ")");
                db.execSQL("INSERT INTO departments(name,code,created_at) VALUES ('Cong Nghe Thuc Pham','CNTP'," + now + ")");
                db.execSQL("INSERT INTO departments(name,code,created_at) VALUES ('Ngoai Ngu','NN'," + now + ")");
                db.execSQL("INSERT INTO departments(name,code,created_at) VALUES ('Kinh Te','KT'," + now + ")");

                // 2. MAJORS
                db.execSQL("INSERT INTO majors(department_id,name,code) VALUES (1,'Lap Trinh Ung Dung','IT001')");
                db.execSQL("INSERT INTO majors(department_id,name,code) VALUES (1,'Mang May Tinh','IT002')");
                db.execSQL("INSERT INTO majors(department_id,name,code) VALUES (2,'Cong Nghe Thuc Pham','TP001')");
                db.execSQL("INSERT INTO majors(department_id,name,code) VALUES (3,'Tieng Anh Thuong Mai','NN001')");
                db.execSQL("INSERT INTO majors(department_id,name,code) VALUES (4,'Quan Tri Kinh Doanh','KT001')");

                // 3. COHORTS
                db.execSQL("INSERT INTO cohorts(code,year) VALUES ('K24',2024)");
                db.execSQL("INSERT INTO cohorts(code,year) VALUES ('K23',2023)");
                db.execSQL("INSERT INTO cohorts(code,year) VALUES ('K22',2022)");

                // 4. CLASSROOMS
                db.execSQL("INSERT INTO classrooms(roomname,capacity) VALUES ('D2-11',40)");
                db.execSQL("INSERT INTO classrooms(roomname,capacity) VALUES ('A1-01',50)");
                db.execSQL("INSERT INTO classrooms(roomname,capacity) VALUES ('B2-05',35)");
                db.execSQL("INSERT INTO classrooms(roomname,capacity) VALUES ('C3-10',60)");

                // 5. SUBJECTS
                db.execSQL("INSERT INTO subjects(code,name,credits) VALUES ('SUB001','Lap trinh Android',3)");
                db.execSQL("INSERT INTO subjects(code,name,credits) VALUES ('SUB002','Co so du lieu',3)");
                db.execSQL("INSERT INTO subjects(code,name,credits) VALUES ('SUB003','Mang may tinh',3)");
                db.execSQL("INSERT INTO subjects(code,name,credits) VALUES ('SUB004','Toan cao cap',4)");
                db.execSQL("INSERT INTO subjects(code,name,credits) VALUES ('SUB005','Tieng Anh 1',2)");

                // 6. STUDENT CLASSES
                db.execSQL("INSERT INTO student_classes(department_id,major_id,classname) VALUES (1,1,'CCQ2411D')");
                db.execSQL("INSERT INTO student_classes(department_id,major_id,classname) VALUES (1,2,'CCQ2411E')");
                db.execSQL("INSERT INTO student_classes(department_id,major_id,classname) VALUES (2,3,'CTP2411A')");

                // 7. USERS (Password: 123456)
                // Students
                db.execSQL("INSERT INTO users(username,password,role,status,created_at) VALUES ('student1','123456','STUDENT','ACTIVE'," + now + ")");
                db.execSQL("INSERT INTO users(username,password,role,status,created_at) VALUES ('student2','123456','STUDENT','ACTIVE'," + now + ")");
                db.execSQL("INSERT INTO users(username,password,role,status,created_at) VALUES ('student3','123456','STUDENT','ACTIVE'," + now + ")");
                // Lecturers
                db.execSQL("INSERT INTO users(username,password,role,status,created_at) VALUES ('lecturer1','123456','LECTURER','ACTIVE'," + now + ")");
                db.execSQL("INSERT INTO users(username,password,role,status,created_at) VALUES ('lecturer2','123456','LECTURER','ACTIVE'," + now + ")");
                // Admin
                db.execSQL("INSERT INTO users(username,password,role,status,created_at) VALUES ('admin1','123456','ADMIN','ACTIVE'," + now + ")");

                // 8. PROFILES
                // Students
                db.execSQL("INSERT INTO students(user_id,major_id,class_id,cohort_id,student_code,full_name,email,phone,status) VALUES (1,1,1,1,'SV001','Nguyen Van A','aa@gmail.com','0901','STUDYING')");
                db.execSQL("INSERT INTO students(user_id,major_id,class_id,cohort_id,student_code,full_name,email,phone,status) VALUES (2,1,1,1,'SV002','Tran Thi B','bb@gmail.com','0902','STUDYING')");
                db.execSQL("INSERT INTO students(user_id,major_id,class_id,cohort_id,student_code,full_name,email,phone,status) VALUES (3,2,2,1,'SV003','Le Van C','cc@gmail.com','0903','STUDYING')");
                // Lecturers
                db.execSQL("INSERT INTO lecturers(user_id,department_id,fullname,email,phone,degree) VALUES (4,1,'Thac si Nguyen Van D','dd@gmail.com','0801','Thac si')");
                db.execSQL("INSERT INTO lecturers(user_id,department_id,fullname,email,phone,degree) VALUES (5,1,'Tien si Pham Thi E','ee@gmail.com','0802','Tien si')");

                // 9. COURSES

                // 10. CURRICULUM
                db.execSQL("INSERT INTO curriculum(major_id,subject_id) VALUES (1,1)");
                db.execSQL("INSERT INTO curriculum(major_id,subject_id) VALUES (1,2)");
                db.execSQL("INSERT INTO curriculum(major_id,subject_id) VALUES (1,4)");

                // 11. PREREQUISITES
                db.execSQL("INSERT INTO prerequisite(subject_id,prerequisite_subject_id) VALUES (1,2)"); // Hoc Android can hoc CSDL truoc

                // 12. SCHEDULES

                // 13. CLASS ADVISORS
                db.execSQL("INSERT INTO class_advisors(lecturer_id,class_id,assign_at) VALUES (1,1,'" + now + "')");

                android.util.Log.d("DB_SEED", "END");
            } catch (Exception e) {
                Log.e("DB_SEED", "ERROR", e);
            }
        }
    };
}