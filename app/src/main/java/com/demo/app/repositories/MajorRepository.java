package com.demo.app.repositories;

import android.content.Context;
import com.demo.app.dao.MajorDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.Major;
import java.util.List;

public class MajorRepository {
    private final MajorDao majorDao;

    public MajorRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        majorDao = db.majorDao();
    }

    public void insert(Major major) {
        majorDao.insert(major);
    }

    public void update(Major major) {
        majorDao.update(major);
    }

    public void delete(Major major) {
        majorDao.delete(major);
    }

    public List<Major> getAll() {
        return majorDao.getAll();
    }

    public Major getById(int id) {
        return majorDao.getById(id);
    }

    public List<Major> getByDepartment(int deptId) {
        return majorDao.getByDepartment(deptId);
    }
}
