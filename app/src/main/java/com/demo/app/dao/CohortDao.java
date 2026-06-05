package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.demo.app.models.Cohort;

import java.util.List;

@Dao
public interface CohortDao {
    @Insert
    void insert (Cohort corhort);

    @Query(
            "SELECT * FROM cohorts "+
                    "WHERE id = :cohort_id"
    )
    Cohort getCohortById(int cohort_id);
    @Query(
            "SELECT * FROM cohorts"
    )
    List<Cohort> getAllCohorts();

}
