package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.model.Developer;

import java.util.List;
import java.util.Map;

public interface DeveloperService {

    /*
    Retrieves all the developer profiles
     */
    List<Developer> getAllDevelopers();

    /*
    Retrieves a developer profile by ID
     */
    Developer getDeveloperById(Long id);

    /*
    Search developers by skill(Case-Sensitive)
     */
    List<Developer> getDeveloperBySkill(String skill);

    Developer createDeveloper(Developer developer);

    Developer replaceDeveloper(Long id, Developer developer);

    Developer updateDeveloper(Long id, Map<String, Object> updates);
}
