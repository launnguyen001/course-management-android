package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

import com.demo.app.models.AvailableCourseListItem;
import com.demo.app.models.Enrollment;
import com.demo.app.models.EnrollmentListItem;

import java.util.List;

@Dao
public abstract class EnrollmentDao {
    @Insert
    public abstract void insert(Enrollment enrollment);

    @Delete
    public abstract void delete(Enrollment enrollment);

    @Query(
            "DELETE FROM enrollments WHERE id= :id"
    )
    public abstract void deleteEnrollmentById(int id);

    @Query("UPDATE courses SET currentstd = currentstd + 1 WHERE id = :courseId")
    public abstract void increaseCourseCapacity(int courseId);

    @Query("UPDATE courses SET currentstd = currentstd - 1 WHERE id = :courseId AND currentstd > 0")
    public abstract void decreaseCourseCapacity(int courseId);

    @Transaction
    public void enroll(Enrollment enrollment) {
        insert(enrollment);
        increaseCourseCapacity(enrollment.getCourse_id());
    }

    @Transaction
    public void unenroll(int enrollmentId, int courseId) {
        deleteEnrollmentById(enrollmentId);
        decreaseCourseCapacity(courseId);
    }

    @Query("SELECT s.name AS subjectName, "+
            "c.id AS courseId, "+
            "c.code AS courseCode, "+
            "c.currentstd AS currentStd, "+
            "c.maxstd AS maxStd, "+
            "l.fullname AS lecturerName, "+
            "sc.weekday AS weekday, "+
            "sc.startMinute AS startMinute, "+
            "sc.endMinute AS endMinute, "+
            "c.startdate AS startDate, "+
            "c.enddate AS endDate, "+
            "0 AS displayStatus "+
        "FROM students st " +
            "INNER JOIN Curriculum cu ON st.major_id = cu.major_id " +
            "INNER JOIN subjects s ON cu.subject_id = s.id " +
            "INNER JOIN courses c ON c.subject_id = s.id " +
            "INNER JOIN lecturers l ON c.lecturer_id = l.id " +
            "INNER JOIN schedules sc ON sc.course_id = c.id " +
            "WHERE st.id = :studentId AND c.status = 'OPEN' " +
            "ORDER BY s.name,sc.weekday,sc.startMinute")
    public abstract List<AvailableCourseListItem> getAvailableCourses(int studentId);
    @Query(
            "SELECT " +
                    "e.id AS enrollmentId, " +
                    "c.id AS courseId, " +
                    "s.name AS subjectName, " +
                    "c.code AS courseCode, " +
                    "c.status AS courseStatus, " +
                    "c.currentstd AS currentStd, " +
                    "c.maxstd AS maxStd, " +
                    "l.fullname AS lecturerName, " +
                    "sc.weekday AS weekday, " +
                    "sc.startMinute AS startMinute, " +
                    "sc.endMinute AS endMinute, " +
                    "c.startdate AS startDate, " +
                    "c.enddate AS endDate " +
                    "FROM enrollments e " +
                    "INNER JOIN courses c ON e.course_id = c.id " +
                    "INNER JOIN subjects s ON c.subject_id = s.id " +
                    "INNER JOIN lecturers l ON c.lecturer_id = l.id " +
                    "INNER JOIN schedules sc ON sc.course_id = c.id " +
                    "WHERE e.student_id = :studentId " +
                    "ORDER BY c.startdate DESC, s.name"
    )
    public abstract List<EnrollmentListItem> getEnrollmentList(int studentId);

    @Query(
            "SELECT " +
                    "e.id AS enrollmentId, " +
                    "c.id AS courseId, " +
                    "s.name AS subjectName, " +
                    "c.code AS courseCode, " +
                    "c.status AS courseStatus, " +
                    "c.currentstd AS currentStd, " +
                    "c.maxstd AS maxStd, " +
                    "l.fullname AS lecturerName, " +
                    "sc.weekday AS weekday, " +
                    "sc.startMinute AS startMinute, " +
                    "sc.endMinute AS endMinute, " +
                    "c.startdate AS startDate, " +
                    "c.enddate AS endDate " +
                    "FROM enrollments e " +
                    "INNER JOIN courses c ON e.course_id = c.id " +
                    "INNER JOIN subjects s ON c.subject_id = s.id " +
                    "INNER JOIN lecturers l ON c.lecturer_id = l.id " +
                    "INNER JOIN schedules sc ON sc.course_id = c.id " +
                    "WHERE e.student_id = :studentId AND c.status = 'ONGOING' " +
                    "ORDER BY sc.weekday, sc.startMinute"
    )
    public abstract List<EnrollmentListItem> getOngoingEnrollments(int studentId);

    @Query("SELECT COUNT(*) " +
            "FROM enrollments " +
            "WHERE student_id = :studentId " +
            "AND course_id = :courseId")
    public abstract int countEnrollment(int studentId, int courseId);
    @Query(
            "SELECT count(*) " +
                    "FROM enrollments e " +
                    "JOIN courses c ON e.course_id=c.id " +
                    "JOIN subjects s ON c.subject_id=s.id " +
                    "WHERE e.student_id = :studentId " +
                    "AND s.id= :subjectId"
    )
    public abstract int countEnrollmentBySubjectId(int studentId,int subjectId);

    @Query(
            "SELECT COUNT(*) FROM enrollments e " +
                    "JOIN courses c ON e.course_id = c.id " +
                    "JOIN prerequisite p ON c.subject_id = p.subject_id " +
                    "WHERE e.student_id = :studentId " +
                    "AND p.prerequisite_subject_id = :subjectId"
    )
    public abstract int countDependentEnrollments(int studentId, int subjectId);
}
