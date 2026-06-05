package com.demo.app.repositories;

import android.content.Context;

import com.demo.app.dao.CohortDao;
import com.demo.app.database.AppDatabase;

public class StudentRepository {
    private final CohortDao cohortDao;

    public StudentRepository (Context context){
        AppDatabase db = AppDatabase.getInstance(context);
        cohortDao=db.cohortDao();
    }

}
