package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Query;
import com.demo.app.models.Department;
import java.util.List;

@Dao
public interface DepartmentDao {
    @Query("SELECT * FROM departments")
    List<Department> getAll();

    @Query("SELECT * FROM departments WHERE id = :id")
    Department getById(int id);
}
