package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.demo.app.models.Major;
import java.util.List;

@Dao
public interface MajorDao {
    @Insert
    void insert(Major major);

    @Update
    void update(Major major);

    @Delete
    void delete(Major major);

    @Query("SELECT * FROM majors")
    List<Major> getAll();

    @Query("SELECT * FROM majors WHERE id = :id")
    Major getById(int id);

    @Query("SELECT * FROM majors WHERE department_id = :deptId")
    List<Major> getByDepartment(int deptId);
}
