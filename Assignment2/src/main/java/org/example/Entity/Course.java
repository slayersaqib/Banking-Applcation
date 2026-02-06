package org.example.Entity;


import java.util.*;

/**
 * Represents a Course with list of assignment in it.
 */
public class Course {

    private final String courseName;
    private final int creditHours;
    private final List<Assignment> assignments = new ArrayList<>();

    public Course(String courseName, int creditHours) {

        if (courseName == null || courseName.isBlank()) {
            throw new IllegalArgumentException("Course name cannot be null or empty");
        }
        if (creditHours <= 0) {
            throw new IllegalArgumentException("Credit hours must be greater than zero");
        }

        this.courseName = courseName;
        this.creditHours = creditHours;
    }

    public void addAssignment(Assignment assignment) {
        assignments.add(Objects.requireNonNull(assignment));
    }

    public List<Assignment> getAssignments() {
        return Collections.unmodifiableList(assignments);
    }

    public int getCreditHours() {
        return creditHours;
    }

    public String getCourseName() {
        return courseName;
    }
}