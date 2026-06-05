package com.demo.app.dao;

import androidx.room.Dao;
import androidx.room.Delete;

import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.demo.app.models.Subject;

import java.util.List;

@Dao
public interface SubjectDao {
    @Insert
    void insert(Subject subject);

    @Update
    void update(Subject subject);
    @Delete
    void delete(Subject subject);
    @Query(
            "SELECT * FROM subjects "+
                    "WHERE id= :subject_id"
    )
    Subject getSubjectById(int subject_id);

    @Query("SELECT * FROM subjects")
    List<Subject> getAllSubject();

    @Query(" SELECT * FROM subjects WHERE name LIKE '%' || :keyword || '%' OR code LIKE '%' || :keyword || '%' ")
    List<Subject> searchSubject(String keyword);
    @Query(
            "SELECT p.prerequisite_subject_id " +
                    "FROM subjects s " +
                    "JOIN prerequisite p " +
                    "ON s.id=p.subject_id " +
                    "WHERE s.id = :subjectId"
    )
    int getPrerequisiteIdBySubjectId(int subjectId);
    @Query(
            "SELECT s.id FROM subjects s JOIN courses c ON s.id=c.subject_id WHERE c.id=:courseId"
    )
    int getSubjectIdByCourseId(int courseId);
}
