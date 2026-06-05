package com.demo.app.models;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(
        tableName = "prerequisite",
        foreignKeys = {
                @ForeignKey(
                        entity = Subject.class,
                        parentColumns = "id",
                        childColumns = "subject_id",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Subject.class,
                        parentColumns = "id",
                        childColumns = "prerequisite_subject_id",
                        onDelete = ForeignKey.CASCADE
                )
        },
        indices = {
                @Index(value = "subject_id", unique = true),
                @Index(value = "prerequisite_subject_id")
        }
)
public class Prerequisite implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;

    private int subject_id;
    private int prerequisite_subject_id;

    public Prerequisite() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSubject_id() {
        return subject_id;
    }

    public void setSubject_id(int subject_id) {
        this.subject_id = subject_id;
    }

    public int getPrerequisite_subject_id() {
        return prerequisite_subject_id;
    }

    public void setPrerequisite_subject_id(int prerequisite_subject_id) {
        this.prerequisite_subject_id = prerequisite_subject_id;
    }
}
