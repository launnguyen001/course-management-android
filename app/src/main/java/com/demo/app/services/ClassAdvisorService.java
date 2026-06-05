package com.demo.app.services;

import android.content.Context;
import com.demo.app.models.ClassAdvisor;
import com.demo.app.repositories.ClassAdvisorRepository;
import java.util.List;

public class ClassAdvisorService {
    private final ClassAdvisorRepository repository;

    public ClassAdvisorService(Context context) {
        repository = new ClassAdvisorRepository(context);
    }

    public void assignAdvisor(int lecturerId, int classId, String date) {
        ClassAdvisor advisor = new ClassAdvisor();
        advisor.setLecturer_id(lecturerId);
        advisor.setClass_id(classId);
        advisor.setAssign_at(date);
        repository.insert(advisor);
    }

    public ClassAdvisor getAdvisorByClass(int classId) {
        return repository.getByClass(classId);
    }

    public List<ClassAdvisor> getAllAdvisors() {
        return repository.getAll();
    }
}
