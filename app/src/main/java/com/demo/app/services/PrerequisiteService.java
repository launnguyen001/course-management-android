package com.demo.app.services;

import android.content.Context;
import com.demo.app.models.Prerequisite;
import com.demo.app.repositories.PrerequisiteRepository;
import java.util.List;

public class PrerequisiteService {
    private final PrerequisiteRepository repository;

    public PrerequisiteService(Context context) {
        repository = new PrerequisiteRepository(context);
    }

    public void addPrerequisite(int subjectId, int prerequisiteId) {
        Prerequisite p = new Prerequisite();
        p.setSubject_id(subjectId);
        p.setPrerequisite_subject_id(prerequisiteId);
        repository.insert(p);
    }

    public List<Prerequisite> getPrerequisitesForSubject(int subjectId) {
        return repository.getBySubject(subjectId);
    }
}
