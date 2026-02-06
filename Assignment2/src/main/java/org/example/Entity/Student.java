package org.example.Entity;

import java.util.*;

/**
 * Represents a student with enrolled courses.
 */
public class Student {

    private String studentId;
    private String name;
    private Map<String, Course> courses = new HashMap<>();

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    // Enroll student in a course
    public void enroll(Course course) {
        courses.put(course.getCourseName(), course);
    }

    // Get a specific course
    public Course getCourse(String courseName) {
        return courses.getOrDefault(courseName, null);
    }

    // Get all enrolled courses
    public Collection<Course> getCourses() {
        return courses.values();
    }

    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }
}