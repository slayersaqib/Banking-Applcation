package org.example.Services;

import org.example.Entity.Assignment;
import org.example.Entity.Course;
import org.example.Enums.GradeCategory;
import org.example.Enums.LetterGrade;

import java.util.Optional;

public class CourseGradeCalculator {


    /**
     * Category average.
     */
    public Optional<Double> getCategoryAverage(Course course, GradeCategory category) {
        double sum = 0;
        int count = 0;

        for (Assignment a : course.getAssignments()) {
            if (a.getCategory() == category) {
                sum += a.getPercentage();
                count++;
            }
        }

        return count == 0 ? Optional.empty() : Optional.of(sum / count);
    }

    /**
     * FINAL RULE:
     * If ANY category is missing assignments → return 0
     */
    public double getFinalPercentage(Course course) {

        double total = 0;

        for (GradeCategory category : GradeCategory.values()) {
            Optional<Double> avgOpt = getCategoryAverage(course, category);

            // STRICT RULE
            if (avgOpt.isEmpty()) {
                return 0.0;
            }

            total += avgOpt.get() * category.getWeight() / 100.0;
        }

        return total;
    }

    /**
     * Letter grade based on final percentage.
     */
    public LetterGrade getLetterGrade(Course course) {
        double score = getFinalPercentage(course);

        if (score >= 90) return LetterGrade.A;
        if (score >= 80) return LetterGrade.B;
        if (score >= 70) return LetterGrade.C;
        if (score >= 60) return LetterGrade.D;
        return LetterGrade.F;
    }
}