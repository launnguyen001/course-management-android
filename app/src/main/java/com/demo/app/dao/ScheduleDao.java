package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.demo.app.models.Schedule;
import com.demo.app.models.ScheduleListItem;
import java.util.List;

@Dao
public interface ScheduleDao {
    @Insert
    void insert(Schedule schedule);

    @Update
    void update(Schedule schedule);

    @Delete
    void delete(Schedule schedule);
    @Query("DELETE FROM schedules WHERE course_id = :courseId")
    void deleteAllByCourseId(int courseId);

    @Query("SELECT * FROM schedules")
    List<Schedule> getAll();
    @Query("SELECT * FROM schedules WHERE id = :id")
    Schedule getScheduleById(int id);

    @Query("SELECT * FROM schedules WHERE course_id = :courseId")
    List<Schedule> getScheduleByCourseId(int courseId);
    @Query(" SELECT COUNT(*) FROM schedules " +
            "WHERE course_id = :courseId")
    int countByCourseId(int courseId);
    @Query(" SELECT * FROM schedules " +
            "WHERE room_id = :roomId")
    List<Schedule> getSchedulesByRoomId(int roomId);
    @Query(" SELECT sc.* " +
            "FROM enrollments e " +
            "INNER JOIN schedules sc " +
            "ON sc.course_id = e.course_id " +
            "INNER JOIN courses c " +
            "ON c.id = e.course_id " +
            "WHERE e.student_id = :studentId " +
            "AND c.status IN ('OPEN','ONGOING','CLOSED')")
    List<Schedule> getStudentSchedules(int studentId);
    @Query(" SELECT COUNT(*) FROM schedules s " +
            "INNER JOIN courses c ON s.course_id = c.id " +
            "WHERE s.course_id = :courseId  " +
            "AND s.weekday = :weekday  " +
            "AND :startMinute < s.endMinute " +
            "AND :endMinute > s.startMinute")
    int countCourseConflict(
            int courseId,
            int weekday,
            int startMinute,
            int endMinute
    );
    @Query(" SELECT COUNT(*) FROM schedules s " +
            "INNER JOIN courses c ON s.course_id = c.id " +
            "WHERE s.course_id = :courseId  " +
            "AND s.weekday = :weekday  " +
            "AND :startMinute < s.endMinute " +
            "AND s.id != :scheduleId " +
            "AND :endMinute > s.startMinute")
    int countCourseConflictForUpdate(
            int scheduleId,
            int courseId,
            int weekday,
            int startMinute,
            int endMinute
    );

    @Query(" SELECT COUNT(*) FROM schedules s " +
            "INNER JOIN courses c ON s.course_id = c.id " +
            "WHERE s.room_id = :roomId " +
            "AND s.weekday = :weekday " +
            "AND :startMinute < s.endMinute " +
            "AND :endMinute > s.startMinute " +
            "AND (:startDate <= c.enddate AND :endDate >= c.startdate)")
    int countRoomConflictSmart(
            int roomId,
            int weekday,
            int startMinute,
            int endMinute,
            String startDate,
            String endDate
    );

    @Query(" SELECT COUNT(*) FROM schedules s " +
            "INNER JOIN courses c ON s.course_id = c.id " +
            "WHERE s.room_id = :roomId " +
            "AND s.weekday = :weekday " +
            "AND s.id != :scheduleId " +
            "AND :startMinute < s.endMinute " +
            "AND :endMinute > s.startMinute " +
            "AND (:startDate <= c.enddate AND :endDate >= c.startdate)")
    int countRoomConflictSmartForUpdate(
            int scheduleId,
            int roomId,
            int weekday,
            int startMinute,
            int endMinute,
            String startDate,
            String endDate
    );
   @Query(" SELECT COUNT(*) FROM schedules s " +
                   "INNER JOIN courses c ON s.course_id = c.id " +
                    "WHERE c.lecturer_id = :lecturerId " +
                    "AND s.weekday = :weekday " +
                    "AND :startMinute < s.endMinute " +
                    "AND :endMinute > s.startMinute " +
                    "AND (:startDate <= c.enddate AND :endDate >= c.startdate)")
            int countLecturerConflict(
         int lecturerId,
       int weekday,
       int startMinute,
      int endMinute,
       String startDate,
       String endDate
 );
     @Query(" SELECT COUNT(*) FROM schedules s " +
                     "INNER JOIN courses c ON s.course_id = c.id " +
                    "WHERE c.lecturer_id = :lecturerId " +
                    "AND s.id != :scheduleId " +
                     "AND s.weekday = :weekday " +
                     "AND :startMinute < s.endMinute " +
                   "AND :endMinute > s.startMinute " +
                     "AND (:startDate <= c.enddate AND :endDate >= c.startdate)")
             int countLecturerConflictForUpdate(
          int scheduleId,
           int lecturerId,
   int weekday,
           int startMinute,
           int endMinute,
           String startDate,
           String endDate
 );


    @Query("SELECT EXISTS (SELECT 1 FROM schedules WHERE course_id = :courseId)")
    boolean existsByCourseId(int courseId);

    @Query("SELECT s.id, s.course_id as courseId, c.code as courseCode, r.roomname as roomName, " +
           "s.weekday, s.startMinute, s.endMinute " +
           "FROM schedules s " +
           "INNER JOIN courses c ON s.course_id = c.id " +
           "INNER JOIN classrooms r ON s.room_id = r.id")
    List<ScheduleListItem> getAllScheduleListItems();

    @Query(
            "SELECT " +
                    "s.id, " +
                    "s.course_id as courseId, " +
                    "c.code as courseCode, " +
                    "r.roomname as roomName, " +
                    "s.weekday, " +
                    "s.startMinute, " +
                    "s.endMinute " +
                    "FROM schedules s " +
                    "INNER JOIN courses c ON s.course_id = c.id " +
                    "INNER JOIN classrooms r ON s.room_id = r.id " +
                    "WHERE (:subjectId = 0 OR c.subject_id = :subjectId) " +
                    "AND (:status = 'ALL' OR c.status = :status)"
    )
    List<ScheduleListItem> filterSchedules(
            int subjectId,
            String status
    );
}
