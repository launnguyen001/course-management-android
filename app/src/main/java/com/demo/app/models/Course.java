package com.demo.app.models;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(
        tableName = "courses",
        foreignKeys = {
                @ForeignKey(
                        entity = Subject.class,
                        parentColumns = "id",
                        childColumns = "subject_id",
                        onDelete = ForeignKey.CASCADE
                ),
                @ForeignKey(
                        entity = Lecturer.class,
                        parentColumns = "id",
                        childColumns = "lecturer_id",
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
                @Index(value = "subject_id"),
                @Index(value="lecturer_id"),
                @Index(value="cohort_id"),
                @Index(value="code", unique = true)
        }
)
public class Course implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int subject_id;
    private int lecturer_id;
    private int cohort_id;
    @NonNull
    private String code="";
    @NonNull
    private String startdate="";
    @NonNull
    private String enddate="";
    private int maxstd;
    private int currentstd;
    @NonNull
    private String status="";

    public Course() {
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

    public int getLecturer_id() {
        return lecturer_id;
    }

    public void setLecturer_id(int lecturer_id) {
        this.lecturer_id = lecturer_id;
    }

    public int getCohort_id() {
        return cohort_id;
    }

    public void setCohort_id(int cohort_id) {
        this.cohort_id = cohort_id;
    }

    @NonNull
    public String getCode() {
        return code;
    }

    public void setCode(@NonNull String code) {
        this.code = code;
    }

    @NonNull
    public String getStartdate() {
        return startdate;
    }

    public void setStartdate(@NonNull String startdate) {
        this.startdate = startdate;
    }

    @NonNull
    public String getEnddate() {
        return enddate;
    }

    public void setEnddate(@NonNull String enddate) {
        this.enddate = enddate;
    }

    public int getMaxstd() {
        return maxstd;
    }

    public void setMaxstd(int maxstd) {
        this.maxstd = maxstd;
    }

    public int getCurrentstd() {
        return currentstd;
    }

    public void setCurrentstd(int currentstd) {
        this.currentstd = currentstd;
    }

    @NonNull
    public String getStatus() {
        return status;
    }

    public void setStatus(@NonNull String status) {
        this.status = status;
    }
}
