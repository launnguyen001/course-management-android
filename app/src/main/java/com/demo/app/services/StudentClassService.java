package com.demo.app.services;

import android.content.Context;
import com.demo.app.models.StudentClass;
import com.demo.app.repositories.StudentClassRepository;
import java.util.List;

public class StudentClassService {
    private final StudentClassRepository repository;

    public StudentClassService(Context context) {
        repository = new StudentClassRepository(context);
    }

    public void createClass(int departmentId, int majorId, String className) {
        StudentClass studentClass = new StudentClass();
        studentClass.setDepartment_id(departmentId);
        studentClass.setMajor_id(majorId);
        studentClass.setClassname(className);
        repository.insert(studentClass);
    }

    public List<StudentClass> getAllClasses() {
        return repository.getAll();
    }

    public List<StudentClass> getClassesByMajor(int majorId) {
        return repository.getByMajor(majorId);
    }
}
