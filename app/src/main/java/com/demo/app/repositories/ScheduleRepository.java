package com.demo.app.repositories;

import android.content.Context;
import com.demo.app.dao.ScheduleDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.Schedule;
import com.demo.app.models.ScheduleListItem;

import java.util.List;

public class ScheduleRepository {
    private final ScheduleDao scheduleDao;

    public ScheduleRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        scheduleDao = db.scheduleDao();
    }

    public void insert(Schedule schedule) {
        scheduleDao.insert(schedule);
    }

    public void update(Schedule schedule) {
        scheduleDao.update(schedule);
    }

    public void delete(Schedule schedule) {
        scheduleDao.delete(schedule);
    }
    public void deleteAllByCourseId(int id){
        scheduleDao.deleteAllByCourseId(id);
    }
    public Schedule getScheduleById(int id){
        return scheduleDao.getScheduleById(id);
    }

    public List<Schedule> getAll() {
        return scheduleDao.getAll();
    }

    public List<Schedule> getScheduleByCourseId(int courseId) {
        return scheduleDao.getScheduleByCourseId(courseId);
    }
    public List<Schedule> getStudentScheduleById( int stdudentId){
        return scheduleDao.getStudentSchedules(stdudentId);
    }
    public int countByCourseId(int id){
        return scheduleDao.countByCourseId(id);
    }
    public List<Schedule> getScheduleByRoomId(int id){
        return scheduleDao.getSchedulesByRoomId(id);
    }
    public int countCourseConflict(int courseId, int week, int start, int end){
        return scheduleDao.countCourseConflict(courseId,week,start,end);
    }
    public int countCourseConflictForUpdate(int id,int courseId, int week, int start, int end){
        return scheduleDao.countCourseConflictForUpdate(id,courseId,week,start,end);
    }
    public int countRoomConflictSmart(int roomId, int week, int start, int end, String startDate, String endDate){
        return scheduleDao.countRoomConflictSmart(roomId,week,start,end, startDate, endDate);
    }
    public int countRoomConflictSmartForUpdate(int scheduleid,int roomId, int week, int start, int end, String startDate, String endDate){
        return scheduleDao.countRoomConflictSmartForUpdate(scheduleid,roomId,week,start,end, startDate, endDate);
    }
    public int countLecturerConflict(int lecturerId, int weekday, int startMinute,int endMinute, String startDate, String endDate){
        return scheduleDao.countLecturerConflict(lecturerId,weekday,startMinute,endMinute,startDate,endDate);
    }
    public int countLecturerConflictForUpdate(int id,int lecturerId, int weekday, int startMinute,int endMinute, String startDate, String endDate){
        return scheduleDao.countLecturerConflictForUpdate(id,lecturerId,weekday,startMinute,endMinute,startDate,endDate);
    }
    public boolean existsByCourseId(int id){
        return scheduleDao.existsByCourseId(id);
    }
    public List<ScheduleListItem> getAllScheduleListItems(){
        return scheduleDao.getAllScheduleListItems();
    }
    public List<ScheduleListItem> filterSchedules(
            int subjectId,
            String status
    ){
        return scheduleDao.filterSchedules(
                subjectId,
                status
        );
    }
}
