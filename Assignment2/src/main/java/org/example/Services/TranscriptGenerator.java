package org.example.Services;

import org.example.Entity.Course;
import org.example.Entity.Student;
import org.example.Enums.LetterGrade;

public class TranscriptGenerator {
    private final CourseGradeCalculator courseGradeCalculator;
    private final GPACalculator gpaCalculator;

    public TranscriptGenerator(CourseGradeCalculator courseGradeCalculator, GPACalculator gpaCalculator) {

        this.courseGradeCalculator = courseGradeCalculator;
        this.gpaCalculator = gpaCalculator;
    }

    public String generate(Student student) {
        StringBuilder sb = new StringBuilder();

        sb.append("Transcript for ")
                .append(student.getName())
                .append(" (")
                .append(student.getStudentId())
                .append(")\n\n");

        for (Course course : student.getCourses()) {
            double percentage = courseGradeCalculator.getFinalPercentage(course);
            LetterGrade letterGrade = courseGradeCalculator.getLetterGrade(course);

            sb.append(course.getCourseName())
                    .append(" | ")
                    .append(String.format("%.2f", percentage))
                    .append("% | ")
                    .append(letterGrade)
                    .append("\n");
        }

        sb.append("\nCumulative GPA: ")
                .append(String.format("%.2f", gpaCalculator.calculateGPA(student, courseGradeCalculator)));

        return sb.toString();
    }
}

