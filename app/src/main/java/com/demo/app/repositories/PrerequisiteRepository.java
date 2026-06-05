package com.demo.app.repositories;

import android.content.Context;
import com.demo.app.dao.PrerequisiteDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.Prerequisite;
import java.util.List;

public class PrerequisiteRepository {
    private final PrerequisiteDao prerequisiteDao;

    public PrerequisiteRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        prerequisiteDao = db.prerequisiteDao();
    }

    public void insert(Prerequisite prerequisite) {
        prerequisiteDao.insert(prerequisite);
    }

    public void update(Prerequisite prerequisite) {
        prerequisiteDao.update(prerequisite);
    }

    public void delete(Prerequisite prerequisite) {
        prerequisiteDao.delete(prerequisite);
    }

    public List<Prerequisite> getAll() {
        return prerequisiteDao.getAll();
    }

    public List<Prerequisite> getBySubject(int subjectId) {
        return prerequisiteDao.getBySubject(subjectId);
    }
}
