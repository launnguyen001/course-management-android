package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.demo.app.models.Curriculum;
import java.util.List;

@Dao
public interface CurriculumDao {
    @Insert
    void insert(Curriculum curriculum);

    @Update
    void update(Curriculum curriculum);

    @Delete
    void delete(Curriculum curriculum);

    @Query("SELECT * FROM curriculum")
    List<Curriculum> getAll();

    @Query("SELECT * FROM curriculum WHERE major_id = :majorId")
    List<Curriculum> getByMajor(int majorId);
}
