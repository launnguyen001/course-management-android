package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.demo.app.models.Prerequisite;
import java.util.List;

@Dao
public interface PrerequisiteDao {
    @Insert
    void insert(Prerequisite prerequisite);

    @Update
    void update(Prerequisite prerequisite);

    @Delete
    void delete(Prerequisite prerequisite);

    @Query("SELECT * FROM prerequisite")
    List<Prerequisite> getAll();

    @Query("SELECT * FROM prerequisite WHERE subject_id = :subjectId")
    List<Prerequisite> getBySubject(int subjectId);
}
