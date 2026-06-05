package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.demo.app.models.Lecturer;

import java.util.List;

@Dao
public interface LecturerDao {

    @Insert
    void insert(Lecturer lecturer);

    @Query(
            "SELECT * FROM lecturers " +
                    "WHERE user_id = :userId"
    )
    Lecturer findByUserId(int userId);
    @Query(
            "SELECT * FROM lecturers"
    )
    List<Lecturer> getAllLecturers();
}