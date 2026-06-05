package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.demo.app.models.Student;

@Dao
public interface StudentDao {

    @Insert
    void insert(Student student);

    @Query(
            "SELECT * FROM students " +
                    "WHERE user_id = :userId"
    )
    Student findByUserId(int userId);
}