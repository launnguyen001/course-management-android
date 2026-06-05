package com.demo.app.repositories;

import android.content.Context;

import com.demo.app.dao.LecturerDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.Lecturer;

import java.util.List;

public class LecturerRepository {
    private LecturerDao lecturerDao;
    public LecturerRepository (Context context){
        AppDatabase db = AppDatabase.getInstance(context);
        lecturerDao=db.lecturerDao();
    }
    public Lecturer findByUserId(int id){
        return lecturerDao.findByUserId(id);
    }
    public  void insert(Lecturer lecturer){
        lecturerDao.insert(lecturer);
    }
    public List<Lecturer> getAllLectuers(){
        return lecturerDao.getAllLecturers();
    }
}
