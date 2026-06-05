package com.demo.app.models;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(
        tableName = "classrooms",
indices = @Index(value="roomname",unique = true)
)
public class ClassRoom implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    @NonNull
    private String roomname="";
    private int capacity;

    public ClassRoom() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NonNull
    public String getRoomname() {
        return roomname;
    }

    public void setRoomname(@NonNull String roomname) {
        this.roomname = roomname;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
