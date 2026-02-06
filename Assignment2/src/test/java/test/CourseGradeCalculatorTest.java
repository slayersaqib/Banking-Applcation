package test;

import org.example.Entity.Assignment;
import org.example.Entity.Course;
import org.example.Enums.GradeCategory;
import org.example.Services.CourseGradeCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class CourseGradeCalculatorTest {
    private Course course;
    private CourseGradeCalculator calculator;

    @BeforeEach
    void setUp() {
        course = new Course("Math", 4);
        calculator = new CourseGradeCalculator();
    }

    // -------- POSITIVE TESTS --------

    @Test
    void shouldCalculateCategoryAverage() {
        course.addAssignment(new Assignment("HW1", 16, 20, GradeCategory.HOMEWORK));
        course.addAssignment(new Assignment("HW2", 18, 20, GradeCategory.HOMEWORK));

        Optional<Double> avg =
                calculator.getCategoryAverage(course, GradeCategory.HOMEWORK);

        assertTrue(avg.isPresent());
        assertEquals(85.0, avg.get(), 0.01);
    }

    @Test
    void shouldCalculateFinalPercentageWhenAllCategoriesPresent() {
        course.addAssignment(new Assignment("HW", 18, 20, GradeCategory.HOMEWORK));
        course.addAssignment(new Assignment("Quiz", 16, 20, GradeCategory.QUIZZES));
        course.addAssignment(new Assignment("Mid", 70, 100, GradeCategory.MIDTERM));
        course.addAssignment(new Assignment("Final", 80, 100, GradeCategory.FINAL_EXAM));

        double score = calculator.getFinalPercentage(course);

        assertTrue(score > 0);
    }

    // -------- NEGATIVE TESTS --------

    @Test
    void missingCategoryShouldReturnZeroFinalPercentage() {
        course.addAssignment(new Assignment("HW", 18, 20, GradeCategory.HOMEWORK));
        course.addAssignment(new Assignment("Quiz", 16, 20, GradeCategory.QUIZZES));
        // MIDTERM missing
        course.addAssignment(new Assignment("Final", 80, 100, GradeCategory.FINAL_EXAM));

        double score = calculator.getFinalPercentage(course);

        assertEquals(0.0, score);
    }

    @Test
    void noAssignmentsShouldReturnZeroFinalPercentage() {
        double score = calculator.getFinalPercentage(course);

        assertEquals(0.0, score);
    }

    @Test
    void missingCategoryAverageShouldReturnEmptyOptional() {
        Optional<Double> avg =
                calculator.getCategoryAverage(course, GradeCategory.MIDTERM);

        assertTrue(avg.isEmpty());
    }
}
