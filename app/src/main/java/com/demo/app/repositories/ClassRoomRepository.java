package com.demo.app.repositories;

import android.content.Context;

import com.demo.app.dao.ClassRoomDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.ClassRoom;

public class ClassRoomRepository {
    private ClassRoomDao classRoomDao;
    public ClassRoomRepository(Context context){
        AppDatabase db= AppDatabase.getInstance(context);
        classRoomDao =db.classroomDao();
    }
    public ClassRoom getRoomById(int id){
        return classRoomDao.getRoomById(id);
    }
    public java.util.List<ClassRoom> getAllRooms(){
        return classRoomDao.getAllRooms();
    }

}
