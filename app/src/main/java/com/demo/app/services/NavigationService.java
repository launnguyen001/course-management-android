package com.demo.app.services;

import android.content.Context;
import android.content.Intent;

import androidx.annotation.Nullable;

import com.demo.app.activities.lecturer.LecturerHomeActivity;
import com.demo.app.activities.student.StudentHomeActivity;
import com.demo.app.activities.admin.AdminHomeActivity;

import com.demo.app.utils.Roles;

import java.io.Serializable;

public class NavigationService {
    @Nullable
    public static Intent getHomeIntent(
            Context context,
            String role,
            Serializable profile
    ) {
        if(Roles.STUDENT.equals(role)){

            Intent intent = new Intent(
                    context,
                    StudentHomeActivity.class
            );
            intent.putExtra("student", profile);
            return intent;

        } else if(Roles.LECTURER.equals(role)){

            Intent intent = new Intent(
                    context,
                    LecturerHomeActivity.class
            );
            intent.putExtra("lecturer", profile);
            return intent;
        }else if(Roles.ADMIN.equals(role)){
            Intent intent = new Intent(
                    context,
                    AdminHomeActivity.class
            );
            intent.putExtra("user", profile);
            return intent;
        }

        return null;
    }
}