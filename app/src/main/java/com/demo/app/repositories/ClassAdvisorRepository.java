package com.demo.app.repositories;

import android.content.Context;
import com.demo.app.dao.ClassAdvisorDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.ClassAdvisor;
import java.util.List;

public class ClassAdvisorRepository {
    private final ClassAdvisorDao classAdvisorDao;

    public ClassAdvisorRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        classAdvisorDao = db.classAdvisorDao();
    }

    public void insert(ClassAdvisor classAdvisor) {
        classAdvisorDao.insert(classAdvisor);
    }

    public void update(ClassAdvisor classAdvisor) {
        classAdvisorDao.update(classAdvisor);
    }

    public void delete(ClassAdvisor classAdvisor) {
        classAdvisorDao.delete(classAdvisor);
    }

    public List<ClassAdvisor> getAll() {
        return classAdvisorDao.getAll();
    }

    public ClassAdvisor getByClass(int classId) {
        return classAdvisorDao.getByClass(classId);
    }
}
