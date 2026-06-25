package com.demo.app.services;

import android.content.Context;

import com.demo.app.models.AvailableCourseListItem;
import com.demo.app.models.Enrollment;
import com.demo.app.models.EnrollmentListItem;
import com.demo.app.models.Schedule;
import com.demo.app.repositories.EnrollmentRepository;
import com.demo.app.utils.Course_Status;
import com.demo.app.utils.EnrollmentStatus;

import java.util.List;

public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final ScheduleService scheduleService;
    private final SubjectService subjectService;
    private final CourseService courseService;

    public EnrollmentService(Context context) {
        scheduleService = new ScheduleService(context);
        subjectService = new SubjectService(context);
        courseService = new CourseService(context);
        enrollmentRepository = new EnrollmentRepository(context.getApplicationContext());
    }
    public void insert(Enrollment enrollment){
        enrollmentRepository.insert(enrollment);
    }
    public void enroll(Enrollment enrollment){
        enrollmentRepository.enroll(enrollment);
    }
    public void unenroll(int enrollmentId, int courseId){
        enrollmentRepository.unenroll(enrollmentId, courseId);
    }
    public void delete(Enrollment enrollment){
        enrollmentRepository.delete(enrollment);
    }
    public void deleteEnrollmentById(int id){
        enrollmentRepository.deleteEnrollmentById(id);
    }
    public List<AvailableCourseListItem> getAvailableCourseListItem(int studentId) {

        List<AvailableCourseListItem> items =
                enrollmentRepository.getAvailableCourseItem(studentId);

        for (AvailableCourseListItem item : items) {

            int courseId = item.getCourseId();
            int prerequisiteId =
                    subjectService.getPrerequisiteIdBySubjectId(
                            subjectService.getSubjectIdByCourseId(courseId)
                    );
            if(prerequisiteId > 0 && !passPrerequisite(studentId,prerequisiteId)){
                item.setDisplayStatus(
                        EnrollmentStatus.MISSING_PREREQUISITE
                );
            }else if (hasConflictEnrollment(studentId, courseId)) {

                item.setDisplayStatus(
                        EnrollmentStatus.ENROLLED
                );

            } else if (hasConflictTime(studentId, courseId)) {

                item.setDisplayStatus(
                        EnrollmentStatus.CONFLICT
                );

            } else if (courseService.isFull(courseId)) {

                item.setDisplayStatus(
                        EnrollmentStatus.FULL
                );

            } else {

                item.setDisplayStatus(
                        EnrollmentStatus.AVAILABLE
                );
            }
        }

        return items;
    }
    public List<EnrollmentListItem> getEnrollmentListItem(int stdId){
        return enrollmentRepository.getEnrollmentListItem(stdId);
    }
    public List<EnrollmentListItem> getOngoingEnrollments(int stdId){
        return enrollmentRepository.getOngoingEnrollments(stdId);
    }
    public boolean hasConflictTime(
            int studentId,
            int courseId
    ){

        List<Schedule> targetSchedules =
                scheduleService.getScheduleByCourseId(
                        courseId
                );

        List<Schedule> studentSchedules =
                scheduleService.getScheduleByStudentId(
                        studentId
                );

        for (Schedule target : targetSchedules) {

            for (Schedule current : studentSchedules) {

                if (target.getWeekday()
                        != current.getWeekday()) {
                    continue;
                }

                boolean overlap =
                        target.getStartMinute()
                                < current.getEndMinute()
                                &&
                                target.getEndMinute()
                                        > current.getStartMinute();

                if (overlap) {
                    return true;
                }
            }
        }

        return false;
    }
    public boolean hasConflictEnrollment(int stdId, int courseId){
        return enrollmentRepository.countEnrollment(stdId, courseId)>0;
    }
    public boolean passPrerequisite(int studentId,int subjectId){
        return enrollmentRepository.countEnrollmentBySubjectId(studentId, subjectId)>0;
    }

    public String validateUnenroll(int studentId, int courseId) {
        int subjectId = subjectService.getSubjectIdByCourseId(courseId);
        int dependentCount = enrollmentRepository.countDependentEnrollments(studentId, subjectId);
        String status = courseService.getCourseById(courseId).getStatus();

        if(status.equals(Course_Status.ONGOING)){
            return "Không thể hủy vì môn này đã triển khai";
        }
        if (dependentCount > 0) {
            return "Không thể hủy vì môn này là điều kiện tiên quyết cho môn khác bạn đã đăng ký.";
        }
        return null;
    }
}
