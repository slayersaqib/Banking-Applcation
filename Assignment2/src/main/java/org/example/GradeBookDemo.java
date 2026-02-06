package org.example;


import org.example.Entity.Assignment;
import org.example.Entity.Course;
import org.example.Enums.GradeCategory;

public class GradeBookDemo {
    public static void main(String[] args) {
        GradeBook gradeBook = new GradeBook();
        // =====================================================
        // TEST SETUP: ADD STUDENTS
        // =====================================================
        gradeBook.addStudent("S1", "Aman");
        gradeBook.addStudent("S2", "Sumit");
        gradeBook.addStudent("S3", "Puneeth");

        // =====================================================
        // STUDENT 1 – ALL CATEGORIES PRESENT (POSITIVE CASE)
        // =====================================================

        //  CREATE COURSE OBJECTS FIRST
        Course math = new Course("Math", 4);
        Course physics = new Course("Physics", 3);

        //  ENROLL USING SAME COURSE OBJECT
        System.out.println(gradeBook.enrollInCourse("S1", math));
        System.out.println(gradeBook.enrollInCourse("S1", physics));

        // Math assignments (all categories present)
        math.addAssignment(new Assignment("HW1", 18, 20, GradeCategory.HOMEWORK));
        math.addAssignment(new Assignment("Quiz1", 15, 20, GradeCategory.QUIZZES));
        math.addAssignment(new Assignment("Midterm", 70, 100, GradeCategory.MIDTERM));
        math.addAssignment(new Assignment("Final", 80, 100, GradeCategory.FINAL_EXAM));

        // Physics assignments (all categories present)
        physics.addAssignment(new Assignment("HW", 16, 20, GradeCategory.HOMEWORK));
        physics.addAssignment(new Assignment("Quiz", 18, 20, GradeCategory.QUIZZES));
        physics.addAssignment(new Assignment("Midterm", 65, 100, GradeCategory.MIDTERM));
        physics.addAssignment(new Assignment("Final", 75, 100, GradeCategory.FINAL_EXAM));

        // =====================================================
        // STUDENT 2 – MISSING ONE CATEGORY (EDGE CASE)
        // Rule: Missing category → FINAL % = 0
        // =====================================================

        Course chemistry = new Course("Chemistry", 3);
        Course biology = new Course("Biology", 2);

        gradeBook.enrollInCourse("S2", chemistry);
        gradeBook.enrollInCourse("S2", biology);

        // Chemistry (NO MIDTERM)
        chemistry.addAssignment(new Assignment("HW", 15, 20, GradeCategory.HOMEWORK));
        chemistry.addAssignment(new Assignment("Quiz", 14, 20, GradeCategory.QUIZZES));
        chemistry.addAssignment(new Assignment("Final", 78, 100, GradeCategory.FINAL_EXAM));
        // MIDTERM missing → FINAL = 0

        // Biology (complete)
        biology.addAssignment(new Assignment("HW", 18, 20, GradeCategory.HOMEWORK));
        biology.addAssignment(new Assignment("Quiz", 17, 20, GradeCategory.QUIZZES));
        biology.addAssignment(new Assignment("Midterm", 60, 100, GradeCategory.MIDTERM));
        biology.addAssignment(new Assignment("Final", 65, 100, GradeCategory.FINAL_EXAM));

        // =====================================================
        // STUDENT 3 – NO ASSIGNMENTS AT ALL (NEGATIVE CASE)
        // =====================================================

        Course history = new Course("History", 3);
        Course geography = new Course("Geography", 2);
        Course economics = new Course("Economics", 4);

        gradeBook.enrollInCourse("S3", history);
        gradeBook.enrollInCourse("S3", geography);
        gradeBook.enrollInCourse("S3", economics);
        // No assignments added → FINAL = 0 for all courses

        // =====================================================
        // OUTPUT: TRANSCRIPTS
        // =====================================================

        System.out.println("---------------------------");
        System.out.println(gradeBook.generateTranscript("S1"));

        System.out.println("---------------------------");
        System.out.println(gradeBook.generateTranscript("S2"));

        System.out.println("---------------------------");
        System.out.println(gradeBook.generateTranscript("S3"));

        // =====================================================
        // CATEGORY AVERAGE TEST
        // =====================================================

        System.out.println("\n--- CATEGORY AVERAGE TEST ---");
        System.out.println("Aman Math HOMEWORK avg: " +
                gradeBook.getCategoryAverage("S1", "Math", GradeCategory.HOMEWORK));

        System.out.println("Sumit Chemistry MIDTERM avg (missing): " +
                gradeBook.getCategoryAverage("S2", "Chemistry", GradeCategory.MIDTERM));


    }
}