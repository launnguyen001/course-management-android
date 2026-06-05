package com.demo.app.repositories;

import android.content.Context;
import com.demo.app.dao.CurriculumDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.Curriculum;
import java.util.List;

public class CurriculumRepository {
    private final CurriculumDao curriculumDao;

    public CurriculumRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        curriculumDao = db.curriculumDao();
    }

    public void insert(Curriculum curriculum) {
        curriculumDao.insert(curriculum);
    }

    public void update(Curriculum curriculum) {
        curriculumDao.update(curriculum);
    }

    public void delete(Curriculum curriculum) {
        curriculumDao.delete(curriculum);
    }

    public List<Curriculum> getAll() {
        return curriculumDao.getAll();
    }

    public List<Curriculum> getByMajor(int majorId) {
        return curriculumDao.getByMajor(majorId);
    }
}
