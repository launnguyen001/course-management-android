package com.demo.app.repositories;

import android.content.Context;

import com.demo.app.dao.EnrollmentDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.AvailableCourseListItem;
import com.demo.app.models.Enrollment;
import com.demo.app.models.EnrollmentListItem;
import com.demo.app.models.ScheduleListItem;

import java.util.List;

public class EnrollmentRepository {
    private EnrollmentDao enrollmentDao;

    public EnrollmentRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        enrollmentDao= db.enrollmentDao();
    }
    public void insert(Enrollment enrollment){
        enrollmentDao.insert(enrollment);
    }
    public void enroll(Enrollment enrollment){
        enrollmentDao.enroll(enrollment);
    }
    public void unenroll(int enrollmentId, int courseId){
        enrollmentDao.unenroll(enrollmentId, courseId);
    }
    public void delete(Enrollment enrollment){
        enrollmentDao.delete(enrollment);
    }
    public void deleteEnrollmentById(int id){
        enrollmentDao.deleteEnrollmentById(id);
    }
    public List<AvailableCourseListItem> getAvailableCourseItem(int stdId){
        return enrollmentDao.getAvailableCourses(stdId);
    }
    public List<EnrollmentListItem> getEnrollmentListItem(int stdId){
        return enrollmentDao.getEnrollmentList(stdId);
    }
    public List<EnrollmentListItem> getOngoingEnrollments(int stdId){
        return enrollmentDao.getOngoingEnrollments(stdId);
    }
    public int countEnrollment(int stdId, int courseId){
        return enrollmentDao.countEnrollment(stdId, courseId);
    }
    public int countEnrollmentBySubjectId(int studentId, int subjectId){
        return enrollmentDao.countEnrollmentBySubjectId(studentId,subjectId);
    }
    public int countDependentEnrollments(int studentId, int subjectId){
        return enrollmentDao.countDependentEnrollments(studentId, subjectId);
    }
}
