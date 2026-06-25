package com.demo.app.repositories;

import android.content.Context;

import com.demo.app.dao.CourseDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.Course;
import com.demo.app.models.CourseListItem;

import java.util.List;

public class CourseRepository {
    private CourseDao courseDao;
    public CourseRepository(Context context){

        AppDatabase db= AppDatabase
                .getInstance(context);
        courseDao=db.courseDao();
    }
    public Course getCourseById(int id){

        return courseDao.getCourseById(id);
    }
    public void insert(Course course){
        courseDao.insert(course);
    }
    public void  update (Course course){
        courseDao.update(course);
    }
    public void delete(Course course){
        courseDao.delete(course);
    }
    public List<CourseListItem> getAllCourseListItem(){
        return courseDao.getAllCourseListItem();
    }
    public List<Course> getAllCourses(){
        return courseDao.getAllCourse();
    }
    public List<Course> getAllCoursesForSchedule(){
        return courseDao.getAllCourseForSchedule();
    }
    public void deleteCourseById(int id){
        courseDao.deteleCourseById(id);
    }
    public void updateCourseStatus(int id, String status){
        courseDao.updateCourseStatus(id, status);
    }
    public void autoCloseExpiredCourses(String currentDate){
        courseDao.closeExpiredCourses(currentDate);
    }
    public void autoGoingCourse(String curentDate){
        courseDao.autoGoingCourse(curentDate);
    }
    public void autoCancelCourse(String curentDate){
        courseDao.autoCancelCourse(curentDate);
    }
    public void increaseCurrentStudent(int courseId){
        courseDao.increaseCurrentStd(courseId);
    }
    public void decreaseCurrentStudent(int courseId){
        courseDao.decreaseCurrentStd(courseId);
    }
}
