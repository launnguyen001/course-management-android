package com.demo.app.services;

import android.content.Context;


import com.demo.app.repositories.StudentRepository;

public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(Context context){
        studentRepository = new StudentRepository(context.getApplicationContext());
    }
}
