package com.devconnect.DevConnect.service.impl;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    // In Memory Storage
    // ConcurrentHashMap - Thread safe hashmap - safe for concurrent requests.
    private final Map<Long, Developer> developerStore = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public List<Developer> getAllDevelopers() {
        return new ArrayList<>(developerStore.values());
    }

    @Override
    public Developer getDeveloperById(Long id) {
        if(!developerStore.containsKey(id)) {
            return new Developer();
        }

        return developerStore.get(id);
    }

    @Override
    public List<Developer> getDeveloperBySkill(String skill) {
        List<Developer> developerWithSkill = new ArrayList<>();

        if (skill == null) {
            return developerWithSkill;
        }

        for(Developer developer : developerStore.values()) {
            if (developer.getSkills() != null && developer.getSkills().contains(skill)) {
                developerWithSkill.add(developer);
            }
        }

        return developerWithSkill;
    }

    @Override
    public Developer createDeveloper(Developer developer) {
        // Check if the email or phoneNumber already exists
        for(Developer existingDeveloper : developerStore.values()) {
            if((developer.getPhoneNumber() != null
                    && developer.getPhoneNumber().equals(existingDeveloper.getPhoneNumber()))
                    || (developer.getEmail() != null
                    && developer.getEmail().equals(existingDeveloper.getEmail()))) {
                return developer;
            }
        }

        //Assign ID
        developer.setId(idCounter.getAndIncrement());

        // Assign Sj=kills
        if(developer.getId() > 3) {
            developer.addSkill("React");
            developer.addSkill("JS");
            developer.addSkill("Numpy");
        }
        developer.addSkill("Python");
        developer.addSkill("C++");
        developer.addSkill("TensorFlow");

        // Add the developer to the Store
        developerStore.put(developer.getId(), developer);

        return developer;
    }

    @Override
    public Developer replaceDeveloper(Long id, Developer developer) {
        if (developer == null || !developerStore.containsKey(id)) {
            return null;
        }
        developer.setId(id);
        developerStore.put(id, developer);

        return developer;
    }

    @Override
    public Developer updateDeveloper(Long id, Map<String, Object> updates) {
        if(!developerStore.containsKey(id)) {
            return new Developer();
        }

        if (updates == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Updates cannot be null");
        }

        Developer developer = developerStore.get(id);

        Map<String, Object> snapshot = new java.util.HashMap<>();
        for (Map.Entry<String, Object> entry : updates.entrySet()) {
            String field = entry.getKey();
            Object value = entry.getValue();

            switch (field) {
                case "name":
                    requireString(field, value);
                    snapshot.put(field, value);
                    break;
                case "email":
                    requireString(field, value);
                    snapshot.put(field, value);
                    break;
                case "phoneNumber":
                    requireString(field, value);
                    snapshot.put(field, value);
                    break;
                case "bio":
                    requireString(field, value);
                    snapshot.put(field, value);
                    break;
                case "city":
                    requireString(field, value);
                    snapshot.put(field, value);
                    break;
                case "linkedInURL":
                    requireString(field, value);
                    snapshot.put(field, value);
                    break;
                case "githubInURL":
                    requireString(field, value);
                    snapshot.put(field, value);
                    break;
                case "yearsOfExperience":
                    if (!(value instanceof Number)) {
                        throw invalidField(field);
                    }
                    double years = ((Number) value).doubleValue();
                    if (!Double.isFinite(years)) {
                        throw invalidField(field);
                    }
                    snapshot.put(field, years);
                    break;
                case "skills":
                    if (!(value instanceof List<?>)) {
                        throw invalidField(field);
                    }
                    List<String> validatedSkills = new ArrayList<>();
                    for (Object skill : (List<?>) value) {
                        if (!(skill instanceof String)) {
                            throw invalidField(field);
                        }
                        validatedSkills.add((String) skill);
                    }
                    snapshot.put(field, validatedSkills);
                    break;
                default:
                    throw invalidField(field);
            }
        }

        for (Map.Entry<String, Object> entry : snapshot.entrySet()) {
            switch (entry.getKey()) {
                case "name":
                    developer.setName((String) entry.getValue());
                    break;
                case "email":
                    developer.setEmail((String) entry.getValue());
                    break;
                case "phoneNumber":
                    developer.setPhoneNumber((String) entry.getValue());
                    break;
                case "bio":
                    developer.setBio((String) entry.getValue());
                    break;
                case "city":
                    developer.setCity((String) entry.getValue());
                    break;
                case "linkedInURL":
                    developer.setLinkedInURL((String) entry.getValue());
                    break;
                case "githubInURL":
                    developer.setGithubInURL((String) entry.getValue());
                    break;
                case "yearsOfExperience":
                    developer.setYearsOfExperience((Double) entry.getValue());
                    break;
                case "skills":
                    developer.setSkills((List<String>) entry.getValue());
                    break;
            }
        }

        return developer;
    }

    public Developer updateDeveloperName(Long id, String name) {
        if (!developerStore.containsKey(id)) {
            return new Developer();
        }
        Developer developer = developerStore.get(id);
        developer.setName(name);
        return developer;
    }

    public Developer updateDeveloperEmail(Long id, String email) {
        if (!developerStore.containsKey(id)) {
            return new Developer();
        }
        Developer developer = developerStore.get(id);
        developer.setEmail(email);
        return developer;
    }

    private void requireString(String field, Object value) {
        if (!(value instanceof String)) {
            throw invalidField(field);
        }
    }

    private ResponseStatusException invalidField(String field) {
        return new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid value for field: " + field
        );
    }

}