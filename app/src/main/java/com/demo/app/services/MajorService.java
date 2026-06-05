package com.demo.app.services;

import android.content.Context;
import com.demo.app.models.Major;
import com.demo.app.models.Department;
import com.demo.app.repositories.MajorRepository;
import com.demo.app.repositories.DepartmentRepository;
import java.util.List;

public class MajorService {
    private final MajorRepository majorRepository;
    private final DepartmentRepository departmentRepository;

    public MajorService(Context context) {
        majorRepository = new MajorRepository(context);
        departmentRepository = new DepartmentRepository(context);
    }

    public void createMajor(int departmentId, String name, String code) {
        Major major = new Major();
        major.setDepartment_id(departmentId);
        major.setName(name);
        major.setCode(code);
        majorRepository.insert(major);
    }

    public void updateMajor(int id, int departmentId, String name, String code) {
        Major major = new Major();
        major.setId(id);
        major.setDepartment_id(departmentId);
        major.setName(name);
        major.setCode(code);
        majorRepository.update(major);
    }

    public void deleteMajor(Major major) {
        majorRepository.delete(major);
    }

    public List<Major> getAllMajors() {
        return majorRepository.getAll();
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.getAll();
    }

    public Major getMajorById(int id) {
        return majorRepository.getById(id);
    }
}
