package org.example.Entity;

import org.example.Enums.LetterGrade;

/**
 * Represents a CourseGradeResult with Letter Grade in it.
 */
public class CourseGradeResult {

    private final double percentage;
    private final LetterGrade letterGrade;

    public CourseGradeResult(double percentage, LetterGrade letterGrade) {
        this.percentage = percentage;
        this.letterGrade = letterGrade;
    }

    public double getPercentage() {
        return percentage;
    }

    public LetterGrade getLetterGrade() {
        return letterGrade;
    }

    @Override
    public String toString() {
        return String.format("%.2f%% (%s)", percentage, letterGrade);
    }
}
