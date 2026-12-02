package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.service.impl.DeveloperServiceImpl;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DeveloperServiceImplTest {

    @Test
    void updateDeveloperChangesOnlyProvidedFields() {
        DeveloperServiceImpl service = new DeveloperServiceImpl();
        Developer developer = service.createDeveloper(new Developer("Before", "before@example.com", "555-0100"));

        Developer updated = service.updateDeveloper(developer.getId(), Map.of(
                "name", "After",
                "skills", List.of("Java"),
                "yearsOfExperience", 3
        ));

        assertEquals("After", updated.getName());
        assertEquals("before@example.com", updated.getEmail());
        assertEquals(List.of("Java"), updated.getSkills());
        assertEquals(3.0, updated.getYearsOfExperience());
    }

    @Test
    void updateDeveloperRejectsInvalidValuesWithoutChangingDeveloper() {
        DeveloperServiceImpl service = new DeveloperServiceImpl();
        Developer developer = service.createDeveloper(new Developer("Before", "before@example.com", "555-0100"));

        assertThrows(ResponseStatusException.class, () -> service.updateDeveloper(developer.getId(), Map.of(
                "name", "After",
                "skills", List.of(42)
        )));

        assertEquals("Before", developer.getName());
    }
}
