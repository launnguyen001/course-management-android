package com.demo.app.services;

import android.content.Context;


import com.demo.app.models.Course;
import com.demo.app.models.CourseListItem;
import com.demo.app.repositories.CourseRepository;
import com.demo.app.utils.Course_Status;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CourseService {
    private final CourseRepository courseRepository;
    public CourseService (Context context){
        courseRepository=new CourseRepository(context.getApplicationContext());
    }

    public void syncCourseStatus() {
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                .format(new Date());
        courseRepository.autoGoingCourse(today);
        courseRepository.autoCancelCourse(today);
        courseRepository.autoCloseExpiredCourses(today);
    }
    public void updateCourseStatus(int courseId, String status){
        courseRepository.updateCourseStatus(courseId,status);
    }

    public Course getCourseById(int id){
        syncCourseStatus();
        return courseRepository.getCourseById(id);
    }
    public List<CourseListItem> getAllCourseListItem(){
        syncCourseStatus();
        return courseRepository.getAllCourseListItem();
    }
    public List<Course> getAllCourses(){
        return courseRepository.getAllCourses();
    }
    public List<Course> getAllCoursesForSchedule(){
        return courseRepository.getAllCoursesForSchedule();
    }
    public void createCourse(int subject_id,
                             int lecturer_id,
                             int cohort_id,
                             String code,
                             String startdate,
                             String enddate,
                             int maxstd,
                             int currentstd,
                             String status){
        Course course=new Course();

        course.setSubject_id(subject_id);
        course.setLecturer_id(lecturer_id);
        course.setCohort_id(cohort_id);
        course.setCode(code);
        course.setStartdate(startdate);
        course.setEnddate(enddate);
        course.setMaxstd(maxstd);
        course.setCurrentstd(currentstd);
        course.setStatus(status);
        courseRepository.insert(course);
    }
    public void updateCourse(int id,
                             int subject_id,
                             int lecturer_id,
                             int cohort_id,
                             String code,
                             String startdate,
                             String enddate,
                             int maxstd,
                             int currentstd,
                             String status){

        Course oldCourse =
                courseRepository.getCourseById(id);


        if(!oldCourse.getStatus()
                .equals(Course_Status.DRAFT)) {


            if(oldCourse.getSubject_id() != subject_id){

                throw new IllegalStateException(
                        "Không thể đổi Subject khi Course đã triển khai"
                );
            }


            if(!oldCourse.getCode()
                    .equals(code)){


                throw new IllegalStateException(
                        "Không thể đổi Course Code"
                );
            }
        }
        Course course=new Course();

        course.setId(id);
        course.setSubject_id(subject_id);
        course.setLecturer_id(lecturer_id);
        course.setCohort_id(cohort_id);
        course.setCode(code);
        course.setStartdate(startdate);
        course.setEnddate(enddate);
        course.setMaxstd(maxstd);
        course.setCurrentstd(currentstd);
        course.setStatus(status);
        courseRepository.update(course);
    }
    public void deleteCourse(Course course){
        courseRepository.delete(course);
    }
    public void deleteCourseById( int id){
        courseRepository.deleteCourseById(id);
    }
    public void increaseCurrentStudent(int courseId){
        courseRepository.increaseCurrentStudent(courseId);
    }
    public void decreaseCurrentStudent(int courseId){
        courseRepository.decreaseCurrentStudent(courseId);
    }
    public boolean isFull(int courseId) {
        Course course = courseRepository.getCourseById(courseId);

        return course.getCurrentstd()
                >= course.getMaxstd();
    }
}
