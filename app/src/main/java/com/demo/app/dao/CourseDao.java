package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.demo.app.models.Course;
import com.demo.app.models.CourseListItem;

import java.util.List;

@Dao
public interface CourseDao {
    @Insert
    void insert (Course course);
    @Update
    void update (Course course);
    @Delete
    void delete (Course course);
    @Query(
            "SELECT * FROM courses "+
                    "WHERE id= :course_id"
    )
    Course getCourseById(int course_id);
    @Query(
            "SELECT * FROM courses"
    )
    List<Course> getAllCourse();
    @Query(
            "SELECT * FROM courses "+
                    "WHERE status ='DRAFT' "+
                    "OR status ='SCHEDULED'"
    )
    List<Course> getAllCourseForSchedule();
    @Query(
            "SELECT " +
                    "c.id, " +
                    "c.code, " +
                    "s.name AS subjectName, " +
                    "c.status " +
                    "FROM courses c " +
                    "INNER JOIN subjects s " +
                    "ON c.subject_id = s.id"
    )
    List<CourseListItem> getAllCourseListItem();
    @Query(
            "DELETE FROM courses "+
                    "WHERE id= :course_id"
    )
    void deteleCourseById(int course_id);

    @Query(
            "UPDATE courses " +
                    "SET status = :status " +
                    "WHERE id = :course_id"
    )
    void updateCourseStatus(int course_id, String status);

    @Query(
            "UPDATE courses " +
                    "SET status = 'CLOSED' " +
                    "WHERE enddate < :currentDate " +
                    "AND status NOT IN ('CLOSED', 'CANCELLED')"
    )
    void closeExpiredCourses(String currentDate);
    @Query(
            "UPDATE courses " +
                    "SET status = 'ONGOING' " +
                    "WHERE startdate <= :currentDate " +
                    "AND enddate >= :currentDate " +
                    "AND status = 'OPEN' "+
                    "AND currentstd > 0"
    )
    void autoGoingCourse(String currentDate);
    @Query(
            "UPDATE courses " +
                    "SET status = 'CANCELLED' " +
                    "WHERE startdate <= :currentDate " +
                    "AND enddate >= :currentDate " +
                    "AND status IN ('SCHEDULED','OPEN') "+
                    "AND currentstd = 0"
    )
    void autoCancelCourse(String currentDate);

    @Query("UPDATE courses " +
            "SET currentstd = currentstd + 1 " +
            "WHERE id = :courseId")
    void increaseCurrentStd(int courseId);
    @Query("UPDATE courses " +
            "SET currentstd = currentstd - 1 " +
            "WHERE id = :courseId " +
            "AND currentstd > 0")
    void decreaseCurrentStd(int courseId);
}
