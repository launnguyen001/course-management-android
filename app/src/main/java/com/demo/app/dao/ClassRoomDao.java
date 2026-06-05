package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.demo.app.models.ClassRoom;

@Dao
public interface ClassRoomDao {
    @Insert
    void insert(ClassRoom room);
    @Query(
            "SELECT * FROM classrooms "+
            "WHERE id = :room_id"
    )
    ClassRoom getRoomById(int room_id);

    @Query("SELECT * FROM classrooms")
    java.util.List<ClassRoom> getAllRooms();
}
