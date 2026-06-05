package com.demo.app.models;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "departments")
public class Department implements Serializable{
    @PrimaryKey(autoGenerate = true)
    private int id;
    @NonNull
    private String name="";
    @NonNull
    private String code="";
    private String created_at;

    public Department() {
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    @NonNull
    public String getName(){
        return name;
    }
    public void setName(@NonNull String name) {
        this.name = name;
    }
    @NonNull
    public String getCode(){
        return code;
    }

    public void setCode(@NonNull String code) {
        this.code = code;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }
}
