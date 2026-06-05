package com.demo.app.repositories;

import android.content.Context;

import com.demo.app.dao.SubjectDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.Subject;

import java.util.List;

public class SubjectRepository {
    private final SubjectDao subjectDao;
     public SubjectRepository (Context context){
         AppDatabase db =
                 AppDatabase.getInstance(context);
         subjectDao =db.subjectDao();
     }
     public void insert(Subject subject){
         subjectDao.insert(subject);
     }

     public void update(Subject subject){
         subjectDao.update(subject);
     }
     public void delete(Subject subject){
         subjectDao.delete(subject);
     }
     public List<Subject> getAllSubject(){
         return subjectDao.getAllSubject();
     }
     public List<Subject> searchSubject(String keyword){
         return subjectDao.searchSubject(keyword);
     }
     public Subject getSubjectById(int id){
         return subjectDao.getSubjectById(id);
     }
     public int getPrerequisiteIdBySubjectId(int subjectId){
         return subjectDao.getPrerequisiteIdBySubjectId(subjectId);
     }
     public int getSubjectIdByCourseId(int courseId){
         return subjectDao.getSubjectIdByCourseId(courseId);
     }
}
