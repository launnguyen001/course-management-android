package com.demo.app.models;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(
        tableName = "students",

        foreignKeys = {

                @ForeignKey(
                        entity = User.class,
                        parentColumns = "id",
                        childColumns = "user_id",
                        onDelete = ForeignKey.CASCADE
                ),

                @ForeignKey(
                        entity = Major.class,
                        parentColumns = "id",
                        childColumns = "major_id",
                        onDelete = ForeignKey.CASCADE
                ),

                @ForeignKey(
                        entity = StudentClass.class,
                        parentColumns = "id",
                        childColumns = "class_id",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Cohort.class,
                        parentColumns = "id",
                        childColumns = "cohort_id",
                        onDelete = ForeignKey.CASCADE
                )
        },

        indices = {

                @Index(value = "user_id", unique = true),

                @Index(value="major_id"),

                @Index(value = "class_id"),
                @Index(value="cohort_id"),

                @Index(value = "student_code", unique = true),

                @Index(value = "email", unique = true)
        }
)
public class Student implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo(name = "user_id")
    private int user_id;

    @ColumnInfo(name = "major_id")
    private int major_id;

    @ColumnInfo(name = "class_id")
    private int class_id;
    @ColumnInfo(name = "cohort_id")
    private int cohort_id;

    @NonNull
    private String email="";

    @NonNull
    private String phone="";


    @NonNull
    private String status="";

    @NonNull
    @ColumnInfo(name = "full_name")
    private String fullname="";

    @NonNull
    @ColumnInfo(name = "student_code")
    private String studentcode="";

    public Student() {
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NonNull
    public String getStudentcode() {
        return studentcode;
    }

    public void setStudentcode(@NonNull String studentcode) {
        this.studentcode = studentcode;
    }

    @NonNull
    public String getFullname() {
        return fullname;
    }

    public void setFullname(@NonNull String fullname) {
        this.fullname = fullname;
    }

    @NonNull
    public String getStatus() {
        return status;
    }

    public void setStatus(@NonNull String status) {
        this.status = status;
    }

    @NonNull
    public String getPhone() {
        return phone;
    }

    public void setPhone(@NonNull String phone) {
        this.phone = phone;
    }

    @NonNull
    public String getEmail() {
        return email;
    }

    public void setEmail(@NonNull String email) {
        this.email = email;
    }

    public int getClass_id() {
        return class_id;
    }

    public void setClass_id(int class_id) {
        this.class_id = class_id;
    }

    public int getMajor_id() {
        return major_id;
    }

    public void setMajor_id(int major_id) {
        this.major_id = major_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getCohort_id() {
        return cohort_id;
    }

    public void setCohort_id(int cohort_id) {
        this.cohort_id = cohort_id;
    }
}