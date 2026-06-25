package com.demo.app.services;

import android.content.Context;

import com.demo.app.models.Department;
import com.demo.app.repositories.DepartmentRepository;

public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    public DepartmentService(Context context){
        departmentRepository = new DepartmentRepository(context);
    }
    public Department getById(int id){
        return departmentRepository.getById(id);
    }
}
