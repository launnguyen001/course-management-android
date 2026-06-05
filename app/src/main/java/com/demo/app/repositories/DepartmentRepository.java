package com.demo.app.repositories;

import android.content.Context;
import com.demo.app.dao.DepartmentDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.Department;
import java.util.List;

public class DepartmentRepository {
    private final DepartmentDao departmentDao;

    public DepartmentRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        departmentDao = db.departmentDao();
    }

    public List<Department> getAll() {
        return departmentDao.getAll();
    }

    public Department getById(int id) {
        return departmentDao.getById(id);
    }
}
