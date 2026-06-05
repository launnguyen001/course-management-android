package com.demo.app.repositories;

import android.content.Context;

import com.demo.app.dao.CohortDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.Cohort;

import java.util.List;

public class CohortRepository {
    private final CohortDao cohortDao;
    public CohortRepository(Context context){
        AppDatabase db= AppDatabase.getInstance(context);
        cohortDao= db.cohortDao();
    }
    public Cohort getCohortById(int id){
        return cohortDao.getCohortById(id);
    }
    public List<Cohort> getAllCohort(){
        return cohortDao.getAllCohorts();
    }
}
