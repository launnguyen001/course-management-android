package com.demo.app.services;

import android.content.Context;
import com.demo.app.models.Curriculum;
import com.demo.app.repositories.CurriculumRepository;
import java.util.List;

public class CurriculumService {
    private final CurriculumRepository repository;

    public CurriculumService(Context context) {
        repository = new CurriculumRepository(context);
    }

    public void addSubjectToMajor(int majorId, int subjectId) {
        Curriculum curriculum = new Curriculum();
        curriculum.setMajor_id(majorId);
        curriculum.setSubject_id(subjectId);
        repository.insert(curriculum);
    }

    public List<Curriculum> getCurriculumByMajor(int majorId) {
        return repository.getByMajor(majorId);
    }
}
