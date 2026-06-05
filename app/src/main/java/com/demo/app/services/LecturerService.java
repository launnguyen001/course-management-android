package com.demo.app.services;

import android.content.Context;

import com.demo.app.models.Lecturer;
import com.demo.app.repositories.LecturerRepository;

import java.util.List;

public class LecturerService {
    private LecturerRepository lecturerRepository;
    public LecturerService(Context context){
        lecturerRepository = new LecturerRepository(context.getApplicationContext());
    }
    public List<Lecturer> getAllLecturer(){
        return lecturerRepository.getAllLectuers();
    }
}
