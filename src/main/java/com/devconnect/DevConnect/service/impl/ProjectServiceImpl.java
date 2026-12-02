package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ProjectServiceImpl implements ProjectService {

    Map<Long, Project> projectStore = new ConcurrentHashMap<>();

    @Override
    public List<Project> getAllProjects() {
        return new ArrayList<>(projectStore.values());
    }

    @Override
    public Project getProjectById(Long projectId) {
        return projectStore.get(projectId);
    }

    @Override
    public List<Project> getProjectBySkill(String skill) {
        List<Project> matchingProjects = new ArrayList<>();
        if (skill == null) {
            return matchingProjects;
        }

        for (Project project : projectStore.values()) {
            if (project.getSkills() != null && project.getSkills().contains(skill)) {
                matchingProjects.add(project);
            }
        }
        return matchingProjects;
    }

    @Override
    public List<Project> getProjectByDeveloperId(Long developerId) {
        List<Project> developerProjects = new ArrayList<>();
        if (developerId == null) {
            return developerProjects;
        }

        for (Project project : projectStore.values()) {
            if (developerId.equals(project.getProjectOwnerId()) || (project.getMemberIds() != null && project.getMemberIds().contains(developerId))) {
                developerProjects.add(project);
            }
        }
        return developerProjects;
    }

    @Override
    public Project createProject(Project project) {
        return null;
    }

    @Override
    public Project replaceProject(Long projectId, Project project) {
        return null;
    }

    @Override
    public Project updateProject(Long projectId, Map<String, Object> updatedValues) {
        return null;
    }
}
