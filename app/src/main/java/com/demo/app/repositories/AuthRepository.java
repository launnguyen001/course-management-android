package com.demo.app.repositories;

import android.content.Context;

import com.demo.app.dao.LecturerDao;
import com.demo.app.dao.StudentDao;
import com.demo.app.dao.UserDao;
import com.demo.app.database.AppDatabase;
import com.demo.app.models.Lecturer;
import com.demo.app.models.Student;
import com.demo.app.models.User;

public class AuthRepository {
    private final UserDao userDao;
    private final StudentDao studentDao;
    private final LecturerDao lecturerDao;

    public AuthRepository(Context context){
    AppDatabase db= AppDatabase
            .getInstance(context);
    userDao=db.userDao();
    studentDao = db.studentDao();
    lecturerDao = db.lecturerDao();
    }

    public User findByUsername(String username){

        return userDao.findByUsername(username);
    }

    public Student getStudentByUserId(int userId){

        return studentDao.findByUserId(userId);
    }

    public Lecturer getLecturerByUserId(int userId){

        return lecturerDao.findByUserId(userId);
    }
}
