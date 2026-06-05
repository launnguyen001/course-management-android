package com.demo.app.models;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "student_classes",

        foreignKeys = {

                @ForeignKey(
                        entity = Department.class,
                        parentColumns = "id",
                        childColumns = "department_id",
                        onDelete = ForeignKey.CASCADE
                ),

                @ForeignKey(
                        entity = Major.class,
                        parentColumns = "id",
                        childColumns = "major_id",
                        onDelete = ForeignKey.CASCADE
                )
        },

        indices = {
                @Index(value="department_id"),
                @Index(value="major_id"),
                @Index(value="classname",unique = true)
        }
)
public class StudentClass {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int major_id;

    private int department_id;

    @NonNull
    private String classname="";


    public StudentClass() {
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMajor_id() {
        return major_id;
    }

    public void setMajor_id(int major_id) {
        this.major_id = major_id;
    }

    public int getDepartment_id() {
        return department_id;
    }

    public void setDepartment_id(int department_id) {
        this.department_id = department_id;
    }

    @NonNull
    public String getClassname() {
        return classname;
    }

    public void setClassname(@NonNull String classname) {
        this.classname = classname;
    }

}