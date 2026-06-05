package com.demo.app.services;

import android.content.Context;

import com.demo.app.models.ClassRoom;
import com.demo.app.repositories.ClassRoomRepository;

public class ClassRoomService {
    private ClassRoomRepository classRoomRepository;
    public ClassRoomService(Context context){
        classRoomRepository = new ClassRoomRepository(context.getApplicationContext());
    }
    public ClassRoom getRoomById(int id){
        return classRoomRepository.getRoomById(id);
    }
    public java.util.List<ClassRoom> getAllRooms(){
        return classRoomRepository.getAllRooms();
    }
}
