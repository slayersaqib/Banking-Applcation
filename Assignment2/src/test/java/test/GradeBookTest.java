package test;

import org.example.Entity.Assignment;
import org.example.Entity.Course;
import org.example.Entity.CourseGradeResult;
import org.example.Enums.GradeCategory;
import org.example.Enums.LetterGrade;
import org.example.GradeBook;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GradeBookTest {


    private GradeBook gradeBook;

    @BeforeEach
    void setUp() {
        gradeBook = new GradeBook();
        gradeBook.addStudent("S1", "Aman");
    }

    // -------- POSITIVE TESTS --------

    @Test
    void shouldGenerateTranscript() {

        Course math = new Course("Math", 4);
        gradeBook.enrollInCourse("S1", math);

        gradeBook.addAssignment("S1", "Math",
                new Assignment("HW", 18, 20, GradeCategory.HOMEWORK));
        gradeBook.addAssignment("S1", "Math",
                new Assignment("Quiz", 16, 20, GradeCategory.QUIZZES));
        gradeBook.addAssignment("S1", "Math",
                new Assignment("Mid", 70, 100, GradeCategory.MIDTERM));
        gradeBook.addAssignment("S1", "Math",
                new Assignment("Final", 80, 100, GradeCategory.FINAL_EXAM));

        String transcript = gradeBook.generateTranscript("S1");

        assertNotNull(transcript);
        assertTrue(transcript.contains("Math"));
        assertTrue(transcript.contains("GPA"));
    }

    // -------- NEGATIVE TESTS --------

    @Test
    void shouldThrowExceptionForUnknownStudent() {
        String st = gradeBook.generateTranscript("UNKNOWN");

        assertTrue(st.contains("Invalid Student"));
    }

    @Test
    void missingCategoryShouldResultInZeroGrade() {

        Course chem = new Course("Chemistry", 3);

        gradeBook.enrollInCourse("S1", chem);

        gradeBook.addAssignment("S1", "Chemistry",
                new Assignment("HW", 15, 20, GradeCategory.HOMEWORK));

        CourseGradeResult result =
                gradeBook.getCourseGrade("S1", "Chemistry");

        assertEquals(0.0, result.getPercentage());
        assertEquals(LetterGrade.F, result.getLetterGrade());
    }
}
