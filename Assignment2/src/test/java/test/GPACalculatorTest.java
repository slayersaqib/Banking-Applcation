package test;

import org.example.Entity.Course;
import org.example.Entity.Student;
import org.example.Services.CourseGradeCalculator;
import org.example.Services.GPACalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.example.Entity.Assignment;
import org.example.Enums.GradeCategory;

import static org.junit.jupiter.api.Assertions.*;

public class GPACalculatorTest {
    private Student student;
    private GPACalculator gpaCalculator;
    private CourseGradeCalculator gradeCalculator;

    @BeforeEach
    void setUp() {
        student = new Student("S1", "Aman");
        gpaCalculator = new GPACalculator();
        gradeCalculator = new CourseGradeCalculator();
    }

    // -------- POSITIVE TESTS --------

    @Test
    void shouldCalculateGpaForValidCourses() {
        Course math = new Course("Math", 4);

        student.enroll(math);

        math.addAssignment(new Assignment("HW", 18, 20, GradeCategory.HOMEWORK));
        math.addAssignment(new Assignment("Quiz", 18, 20, GradeCategory.QUIZZES));
        math.addAssignment(new Assignment("Mid", 90, 100, GradeCategory.MIDTERM));
        math.addAssignment(new Assignment("Final", 90, 100, GradeCategory.FINAL_EXAM));

        double gpa = gpaCalculator.calculateGPA(student, gradeCalculator);

        assertTrue(gpa > 0.0);
        assertTrue(gpa <= 4.0);
    }

    // -------- NEGATIVE TESTS --------

    @Test
    void gpaShouldBeZeroWhenStudentHasNoCourses() {
        double gpa = gpaCalculator.calculateGPA(student, gradeCalculator);
        assertEquals(0.0, gpa);
    }

    @Test
    void gpaShouldBeZeroWhenAllCoursesFail() {
        Course course = new Course("Chemistry", 3);
        // missing categories → final % = 0 → F

        student.enroll(course);

        double gpa = gpaCalculator.calculateGPA(student, gradeCalculator);

        assertEquals(0.0, gpa);
    }
}
