package com.demo.app.models;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(
        tableName = "majors",

        foreignKeys = {
                @ForeignKey(
                        entity = Department.class,
                        parentColumns = "id",
                        childColumns = "department_id",
                        onDelete = ForeignKey.CASCADE
                )
        },

        indices = {
                @Index(value = "department_id"),
                @Index(value = "code", unique = true)
        }
)
public class Major implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int department_id;

    @NonNull
    private String name="";

    @NonNull
    private String code="";


    public Major() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDepartment_id() {
        return department_id;
    }

    public void setDepartment_id(int department_id) {
        this.department_id = department_id;
    }

    @NonNull
    public String getName() {
        return name;
    }

    public void setName(@NonNull String name) {
        this.name = name;
    }

    @NonNull
    public String getCode() {
        return code;
    }

    public void setCode(@NonNull String code) {
        this.code = code;
    }

}