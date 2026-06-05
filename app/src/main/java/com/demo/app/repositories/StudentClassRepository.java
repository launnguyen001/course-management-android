package com.demo.app.repositories;

import android.content.Context;
import com.demo.app.dao.StudentClassDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.StudentClass;
import java.util.List;

public class StudentClassRepository {
    private final StudentClassDao studentClassDao;

    public StudentClassRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        studentClassDao = db.studentClassDao();
    }

    public void insert(StudentClass studentClass) {
        studentClassDao.insert(studentClass);
    }

    public void update(StudentClass studentClass) {
        studentClassDao.update(studentClass);
    }

    public void delete(StudentClass studentClass) {
        studentClassDao.delete(studentClass);
    }

    public List<StudentClass> getAll() {
        return studentClassDao.getAll();
    }

    public StudentClass getById(int id) {
        return studentClassDao.getById(id);
    }

    public List<StudentClass> getByMajor(int majorId) {
        return studentClassDao.getByMajor(majorId);
    }
}
