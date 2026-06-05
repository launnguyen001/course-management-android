package com.demo.app.services;

import android.content.Context;

import com.demo.app.models.Cohort;
import com.demo.app.repositories.CohortRepository;

import java.util.List;

public class CohortService {
    private final CohortRepository cohortRepository;

    public CohortService (Context context){
        cohortRepository = new CohortRepository(context.getApplicationContext());
    }
    public Cohort getCohortById(int id){
        return cohortRepository.getCohortById(id);
    }
    public List<Cohort> getAllCohorts(){
        return cohortRepository.getAllCohort();
    }
}
