package org.example;

import org.example.Entity.Assignment;
import org.example.Entity.Course;
import org.example.Entity.CourseGradeResult;
import org.example.Entity.Student;
import org.example.Enums.GradeCategory;
import org.example.Enums.LetterGrade;
import org.example.Services.CourseGradeCalculator;
import org.example.Services.GPACalculator;
import org.example.Services.TranscriptGenerator;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class GradeBook {

    private final Map<String, Student> students = new HashMap<>();

    private final CourseGradeCalculator courseGradeCalculator = new CourseGradeCalculator();
    private final GPACalculator gpaCalculator = new GPACalculator();
    private final TranscriptGenerator transcriptGenerator = new TranscriptGenerator(courseGradeCalculator, gpaCalculator);

    // addStudent(studentId, name)
    public void addStudent(String studentId, String name) {
        students.put(studentId, new Student(studentId, name));
    }

    // enrollInCourse(studentId, courseName, creditHours)
    public String enrollInCourse(String studentId, Course course) {
        Student student = getStudent(studentId);
        if(student == null) {
            return "Invalid Student";
        }
        if(course == null) {
            return "Invalid Course";
        }
        student.enroll(course);
        return "Enrollement Successfull";
    }

    // addAssignment(studentId, courseName, assignment)
    public String addAssignment(String studentId, String courseName, Assignment assignment) {

        Student student = getStudent(studentId);
        if(student == null) {
            return "Invalid Student";
        }
        if(courseName.isEmpty() || courseName == null) {
            return "Invalid CourseName";
        }
        if(assignment == null) {
            return "Invalid assignement";
        }

        Course course = getCourse(studentId, courseName);
        if(course == null) {
            return "Invalid Course";
        }
        course.addAssignment(assignment);

        return "Assignment Added Successfully";

    }

    // getCategoryAverage(studentId, courseName, category)
    public Optional<Double> getCategoryAverage(String studentId, String courseName, GradeCategory category) {

        Course course = getCourse(studentId, courseName);
        return courseGradeCalculator.getCategoryAverage(course, category);
    }

    // getCourseGrade(studentId, courseName)
    public CourseGradeResult getCourseGrade(String studentId, String courseName) {

        Course course = getCourse(studentId, courseName);

        double percentage = courseGradeCalculator.getFinalPercentage(course);
        LetterGrade letterGrade = courseGradeCalculator.getLetterGrade(course);

        return new CourseGradeResult(percentage, letterGrade);
    }

    // calculateGPA(studentId)
    public double calculateGPA(String studentId) {
        Student st = getStudent(studentId);
        if(st == null) {
            System.out.println("Invalid Student");
            return 0;
        }

        return gpaCalculator.calculateGPA(getStudent(studentId), courseGradeCalculator);
    }

    // generateTranscript(studentId)
    public String generateTranscript(String studentId) {
        Student student = getStudent(studentId);
        if(student == null) return "Invalid Student";

        return transcriptGenerator.generate(student);
    }

    // ------------------------
    // Helper methods
    // ------------------------

    private Student getStudent(String studentId) {
        Student student = students.get(studentId);
        if (student == null) {
            return null;
        }
        return student;
    }

    // Get course details for a particular student
    private Course getCourse(String studentId, String courseName) {
        Student student = getStudent(studentId);
        if(student == null) return null;
        Course course = student.getCourse(courseName);
        return course;
    }
}
