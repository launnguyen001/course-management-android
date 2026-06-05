package com.demo.app.services;

import android.content.Context;

import com.demo.app.models.Lecturer;
import com.demo.app.models.Student;
import com.demo.app.models.User;
import com.demo.app.repositories.AuthRepository;
import com.demo.app.utils.Status;

public class AuthService {
    private final AuthRepository authRepository;
    public AuthService(Context context){
        authRepository = new AuthRepository(
                context.getApplicationContext());
    }

    public Student getStudentProfile(int userId) {
        return authRepository.getStudentByUserId(userId);
    }

    public Lecturer getLecturerProfile(int userId) {
        return authRepository.getLecturerByUserId(userId);
    }

    public LoginResult login(String username, String password) {
        User user = authRepository.findByUsername(username);
        if (user == null) {
            return new LoginResult(
                    false,
                    "Sai tai khoan",
                    null
            );
        }
        if (!user.getPassword().equals(password)) {
            return new LoginResult(
                    false,
                    "Sai mat khau",
                    null
            );
        }
        if (!Status.ACTIVE.equals(user.getStatus())) {
            return new LoginResult(
                    false,
                    "Tai khoan da bi khoa",
                    null
            );
        }
        return new LoginResult(
                true,
                "Dang nhap thanh cong",
                user
        );
    }
}
