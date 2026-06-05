package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.demo.app.models.StudentClass;
import java.util.List;

@Dao
public interface StudentClassDao {
    @Insert
    void insert(StudentClass studentClass);

    @Update
    void update(StudentClass studentClass);

    @Delete
    void delete(StudentClass studentClass);

    @Query("SELECT * FROM student_classes")
    List<StudentClass> getAll();

    @Query("SELECT * FROM student_classes WHERE id = :id")
    StudentClass getById(int id);

    @Query("SELECT * FROM student_classes WHERE major_id = :majorId")
    List<StudentClass> getByMajor(int majorId);
}
