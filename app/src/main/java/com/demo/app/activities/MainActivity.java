package com.demo.app.activities;

import android.content.Intent;
import android.os.Bundle;


import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.demo.app.R;

import com.demo.app.managers.SessionManager;
import com.demo.app.models.Lecturer;
import com.demo.app.models.Student;
import com.demo.app.models.User;


import com.demo.app.services.AuthService;
import com.demo.app.services.LoginResult;
import com.demo.app.services.NavigationService;
import com.demo.app.utils.Roles;


public class MainActivity extends AppCompatActivity {

    EditText edtUsername;
    EditText edtPassword;
    Button btnLogin;
    private AuthService authService;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);

        authService = new AuthService(this);
        sessionManager = new SessionManager(this);
        checkAutoLogin();

        btnLogin.setOnClickListener(v -> {

            String username = edtUsername.getText().toString().trim();
            String password = edtPassword.getText().toString().trim();

            LoginResult result =
                    authService.login(username,password
                    );
            if(!result.isSuccess()){
                Toast.makeText(this,
                        result.getMessage(),
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }
            User user =result.getUser();

            sessionManager.saveLogin(
                    user.getId(),
                    user.getRole()
            );

            navigateByRole(user);
        });
    }

    private void navigateByRole(User user) {

        Intent intent = null;

        if(Roles.STUDENT.equals(user.getRole())){

            Student student =
                    authService.getStudentProfile(
                            user.getId()
                    );

            intent =
                    NavigationService.getHomeIntent(
                            this,
                            user.getRole(),
                            student
                    );

        } else if(Roles.LECTURER.equals(user.getRole())){

            Lecturer lecturer =
                    authService.getLecturerProfile(
                            user.getId()
                    );

            intent =
                    NavigationService.getHomeIntent(
                            this,
                            user.getRole(),
                            lecturer
                    );
        }
        else if(Roles.ADMIN.equals(user.getRole())){

            Lecturer lecturer =
                    authService.getLecturerProfile(
                            user.getId()
                    );

            intent =
                    NavigationService.getHomeIntent(
                            this,
                            user.getRole(),
                            lecturer
                    );
        }

        if(intent != null){

            startActivity(intent);
            finish();
        }
    }

    private void checkAutoLogin() {

        if(!sessionManager.isLoggedIn()){
            return;
        }

        User user = new User();

        user.setId(
                sessionManager.getUserId()
        );

        user.setRole(
                sessionManager.getRole()
        );

        navigateByRole(user);
    }
}
