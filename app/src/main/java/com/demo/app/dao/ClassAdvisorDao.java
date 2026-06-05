package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.demo.app.models.ClassAdvisor;
import java.util.List;

@Dao
public interface ClassAdvisorDao {
    @Insert
    void insert(ClassAdvisor classAdvisor);

    @Update
    void update(ClassAdvisor classAdvisor);

    @Delete
    void delete(ClassAdvisor classAdvisor);

    @Query("SELECT * FROM class_advisors")
    List<ClassAdvisor> getAll();

    @Query("SELECT * FROM class_advisors WHERE class_id = :classId")
    ClassAdvisor getByClass(int classId);
}
