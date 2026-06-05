package com.demo.app.services;

import android.content.Context;
import com.demo.app.models.Course;

import com.demo.app.models.Schedule;
import com.demo.app.models.ScheduleListItem;
import com.demo.app.repositories.ScheduleRepository;
import com.demo.app.utils.Course_Status;
import java.util.List;

public class ScheduleService {
    private final ScheduleRepository repository;
    private final CourseService courseService;

    public ScheduleService(Context context) {
        repository = new ScheduleRepository(context);
        courseService= new CourseService(context);
    }

    public String addScheduleSecure(int courseId, int roomId, int weekday, int start, int end) {
        Course course = courseService.getCourseById(courseId);
        if (course == null) return "Khóa học không tồn tại";

        if (!course.getStatus().equals(Course_Status.DRAFT) &&
            !course.getStatus().equals(Course_Status.SCHEDULED)) {
            return "Không thể xếp lịch cho khóa học ở trạng thái: " + course.getStatus();
        }

        if (hasRoomConflict(roomId, weekday, start, end, course.getStartdate(), course.getEnddate())) {
            return "Trùng lịch phòng học";
        }

        if (hasCourseConflict(courseId, weekday, start, end)) {
            return "Trùng lịch của chính khóa học này";
        }
        if (hasLectureConflict(course.getLecturer_id(), weekday, start, end, course.getStartdate(), course.getEnddate())) {
            return "Giang vien dang ban vao luc nay";
        }

        Schedule schedule = new Schedule();
        schedule.setCourse_id(courseId);
        schedule.setRoom_id(roomId);
        schedule.setWeekday(weekday);
        schedule.setStartMinute(start);
        schedule.setEndMinute(end);
        repository.insert(schedule);

        if (course.getStatus().equals(Course_Status.DRAFT)) {
            courseService.updateCourseStatus(courseId,Course_Status.SCHEDULED);
        }

        return null;
    }

    public String updateScheduleSecure(int id, int courseId, int roomId, int weekday, int start, int end) {
        Course course = courseService.getCourseById(courseId);
        if (course == null) return "Khóa học không tồn tại";

        if (!course.getStatus().equals(Course_Status.DRAFT) &&
                !course.getStatus().equals(Course_Status.SCHEDULED)) {
            return "Không thể cập nhật lịch cho khóa học ở trạng thái: " + course.getStatus();
        }

        if (hasRoomConflictForUpdate(id, roomId, weekday, start, end, course.getStartdate(), course.getEnddate())) {
            return "Trùng lịch phòng học";
        }

        if (hasCourseConflictForUpdate(id, courseId, weekday, start, end)) {
            return "Trùng lịch của chính khóa học này";
        }
        if (hasLectureConflictForUpdate(id, course.getLecturer_id(), weekday, start, end,course.getStartdate(), course.getEnddate())) {
            return "Giang vien dang ban vao luc nay";
        }

        Schedule schedule = new Schedule();
        schedule.setId(id);
        schedule.setCourse_id(courseId);
        schedule.setRoom_id(roomId);
        schedule.setWeekday(weekday);
        schedule.setStartMinute(start);
        schedule.setEndMinute(end);
        repository.update(schedule);

        return null;
    }

    public void deleteScheduleSecure(Schedule schedule) {
        int courseId = schedule.getCourse_id();
        repository.delete(schedule);

        if (repository.countByCourseId(courseId) == 0) {
            Course course = courseService.getCourseById(courseId);
            if (course != null && course.getStatus().equals(Course_Status.SCHEDULED)) {
                courseService.updateCourseStatus(courseId, Course_Status.DRAFT);
            }
        }
    }
    public void deleteAllByCourseId(int id){
        repository.deleteAllByCourseId(id);
    }

    public Schedule getScheduleById(int id) {
        return repository.getScheduleById(id);
    }

    public List<Schedule> getAllSchedules() {
        return repository.getAll();
    }

    public List<ScheduleListItem> getAllScheduleListItems() {
        return repository.getAllScheduleListItems();
    }

    public List<Schedule> getScheduleByCourseId(int courseId) {
        return repository.getScheduleByCourseId(courseId);
    }
    public List<Schedule> getScheduleByStudentId(int stdId){
        return repository.getStudentScheduleById(stdId);
    }

    public List<Schedule> getScheduleByRoomId(int roomId) {
        return repository.getScheduleByRoomId(roomId);
    }

    public boolean courseHasSchedule(int courseId) {
        return repository.existsByCourseId(courseId);
    }

    public int countByCourseId(int courseId) {
        return repository.countByCourseId(courseId);
    }

    public boolean hasRoomConflict(
            int roomId,
            int weekday,
            int startMinute,
            int endMinute,
            String startDate,
            String endDate
    ) {
        return repository.countRoomConflictSmart(
                roomId,
                weekday,
                startMinute,
                endMinute,
                startDate,
                endDate
        ) > 0;
    }

    public boolean hasRoomConflictForUpdate(
            int scheduleId,
            int roomId,
            int weekday,
            int startMinute,
            int endMinute,
            String startDate,
            String endDate
    ) {
        return repository.countRoomConflictSmartForUpdate(
                scheduleId,
                roomId,
                weekday,
                startMinute,
                endMinute,
                startDate,
                endDate
        ) > 0;
    }

    public boolean hasCourseConflict(
            int courseId,
            int weekday,
            int startMinute,
            int endMinute
    ) {
        return repository.countCourseConflict(
                courseId,
                weekday,
                startMinute,
                endMinute
        ) > 0;
    }
    public boolean hasLectureConflict(int lectuerId, int weekday, int startMinute,
                                      int endMinute, String startDate, String endDate){
            return repository.countLecturerConflict(lectuerId,weekday,startMinute,
                    endMinute,startDate,endDate) >0;
    }
    public boolean hasLectureConflictForUpdate(int id,int lectuerId, int weekday,
                                               int startMinute, int endMinute, String startDate, String endDate){
        return repository.countLecturerConflictForUpdate(
                id,lectuerId,weekday,startMinute,endMinute,startDate,endDate
        ) >0;
    }
    public boolean hasCourseConflictForUpdate(
            int scheduleId,
            int courseId,
            int weekday,
            int startMinute,
            int endMinute
    ) {
        return repository.countCourseConflictForUpdate(
                scheduleId,
                courseId,
                weekday,
                startMinute,
                endMinute
        ) > 0;
    }

    public boolean canCreateSchedule(
            int courseId,
            int roomId,
            int weekday,
            int startMinute,
            int endMinute
    ) {
        Course course = courseService.getCourseById(courseId);
        if (course == null) return false;

        return !hasRoomConflict(roomId, weekday, startMinute, endMinute, course.getStartdate(), course.getEnddate()) &&
               !hasCourseConflict(courseId, weekday, startMinute, endMinute);
    }
    public List<ScheduleListItem> filterSchedules(
            int subjectId,
            String status
    ){
        return repository.filterSchedules(
                subjectId,
                status
        );
    }
}
