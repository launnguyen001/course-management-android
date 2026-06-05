package com.demo.app.services;

import android.content.Context;

import com.demo.app.models.Subject;
import com.demo.app.repositories.SubjectRepository;

import java.util.List;

public class SubjectService {
    private final SubjectRepository subjectRepository;

    public SubjectService(Context context){

        subjectRepository = new SubjectRepository(context);
    }
    public void createSubject(String code, String name, int credits){
        Subject subject = new Subject();
        subject.setCode(code);
        subject.setName(name);
        subject.setCredits(credits);

        subjectRepository.insert(subject);
    }
    // UPDATE
    public void updateSubject(int id,
                              String code,
                              String name,
                              int credits){

        Subject subject = new Subject();

        subject.setId(id);
        subject.setCode(code);
        subject.setName(name);
        subject.setCredits(credits);

        subjectRepository.update(subject);
    }

    // DELETE
    public void deleteSubject(Subject subject){
        subjectRepository.delete(subject);
    }
    public List<Subject> getAllSubject(){
        return subjectRepository.getAllSubject();
    }
    public List<Subject> searchSubject(String keyword){
        return subjectRepository.searchSubject(keyword);
    }
    public Subject getSubjectById(int id){
        return subjectRepository.getSubjectById(id);
    }
    public int getPrerequisiteIdBySubjectId(int subjectId){
        return subjectRepository.getPrerequisiteIdBySubjectId(subjectId);
    }
    public int getSubjectIdByCourseId(int courseId){
        return subjectRepository.getSubjectIdByCourseId(courseId);
    }
}
