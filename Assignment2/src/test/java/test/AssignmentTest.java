package test;

import org.example.Entity.Assignment;
import org.example.Enums.GradeCategory;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AssignmentTest {

    // -------- POSITIVE TESTS --------

    @Test
    void shouldCalculatePercentageCorrectly() {
        Assignment assignment =
                new Assignment("HW1", 18, 20, GradeCategory.HOMEWORK);

        assertEquals(90.0, assignment.getPercentage(), 0.01);
    }

    @Test
    void fullMarksShouldGiveHundredPercent() {
        Assignment assignment =
                new Assignment("Quiz", 10, 10, GradeCategory.QUIZZES);

        assertEquals(100.0, assignment.getPercentage(), 0.01);
    }

    // -------- NEGATIVE TESTS --------

    @Test
    void shouldThrowExceptionWhenPointsPossibleIsZero() {
        assertThrows(IllegalArgumentException.class, () ->
                new Assignment("HW", 5, 0, GradeCategory.HOMEWORK));
    }

    @Test
    void shouldThrowExceptionWhenPointsEarnedIsNegative() {
        assertThrows(IllegalArgumentException.class, () ->
                new Assignment("HW", -1, 10, GradeCategory.HOMEWORK));
    }

    @Test
    void shouldThrowExceptionWhenPointsEarnedExceedsPointsPossible() {
        assertThrows(IllegalArgumentException.class, () ->
                new Assignment("HW", 15, 10, GradeCategory.HOMEWORK));
    }

    @Test
    void shouldThrowExceptionWhenAssignmentNameIsBlank() {
        assertThrows(IllegalArgumentException.class, () ->
                new Assignment("", 5, 10, GradeCategory.QUIZZES));
    }

}

