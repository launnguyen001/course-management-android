package com.demo.app.models;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "class_advisors",
        foreignKeys ={
                @ForeignKey(
                        entity= Lecturer.class,
                        parentColumns = "id",
                        childColumns = "lecturer_id",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Student.class,
                        parentColumns = "id",
                        childColumns = "class_id",
                        onDelete = ForeignKey.CASCADE
                )
        },
        indices = {
                @Index(value="lecturer_id"),
                @Index(value="class_id", unique = true)
        }
)
public class ClassAdvisor {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int lecturer_id;
    private int class_id;
    @NonNull
    private String assign_at="";

    public ClassAdvisor() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getLecturer_id() {
        return lecturer_id;
    }

    public void setLecturer_id(int lecturer_id) {
        this.lecturer_id = lecturer_id;
    }

    public int getClass_id() {
        return class_id;
    }

    public void setClass_id(int class_id) {
        this.class_id = class_id;
    }

    @NonNull
    public String getAssign_at() {
        return assign_at;
    }

    public void setAssign_at(@NonNull String assign_at) {
        this.assign_at = assign_at;
    }
}
