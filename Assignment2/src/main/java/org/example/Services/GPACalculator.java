package org.example.Services;

import org.example.Entity.Course;
import org.example.Entity.Student;
import org.example.Enums.LetterGrade;

public class GPACalculator {

    // Calculate cummalative GPA of student enrolled in all the courses
    public double calculateGPA(Student student, CourseGradeCalculator gradeCalculator) {

        double totalPoints = 0.0;
        int totalCredits = 0;

        for (Course course : student.getCourses()) {
            LetterGrade grade = gradeCalculator.getLetterGrade(course);
            totalPoints += grade.getGpa() * course.getCreditHours();
            totalCredits += course.getCreditHours();
        }

        return totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
    }
}
