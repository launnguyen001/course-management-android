package com.demo.app.models;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;


import java.io.Serializable;

@Entity(
        tableName = "lecturers",
        foreignKeys = {
                @ForeignKey(
                        entity = User.class,
                        parentColumns = "id",
                        childColumns = "user_id",
                        onDelete = ForeignKey.CASCADE),
                @ForeignKey(
                        entity = Department.class,
                        parentColumns = "id",
                        childColumns = "department_id",
                        onDelete = ForeignKey.CASCADE
                ),

        },
        indices = {
                @Index(value="user_id", unique = true),
                @Index(value="department_id"),
                @Index(value="email",unique = true),
                @Index(value="degree")
        }
)
public class Lecturer implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int user_id;

    private String department_id;

    @NonNull
    private String fullname="";
    @Override
    public String toString() {
        return fullname;
    }

    @NonNull
    private String email="";

    private String phone;

    @NonNull
    private String degree="";

    public Lecturer() {
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getDepartment_id() {
        return department_id;
    }

    public void setDepartment_id(String department_id) {
        this.department_id = department_id;
    }

    @NonNull
    public String getFullname() {
        return fullname;
    }

    public void setFullname(@NonNull String fullname) {
        this.fullname = fullname;
    }

    @NonNull
    public String getEmail() {
        return email;
    }

    public void setEmail(@NonNull String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @NonNull
    public String getDegree() {
        return degree;
    }

    public void setDegree(@NonNull String degree) {
        this.degree = degree;
    }
}