package com.demo.app.models;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "curriculum",
        foreignKeys ={
                @ForeignKey(
                        entity = Subject.class,
                        parentColumns = "id",
                        childColumns = "subject_id",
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
                @Index(value="subject_id"),
                @Index(value="major_id")
        }
)
public class Curriculum {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int major_id;
    private int subject_id;

    public Curriculum() {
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

    public int getSubject_id() {
        return subject_id;
    }

    public void setSubject_id(int subject_id) {
        this.subject_id = subject_id;
    }

}
