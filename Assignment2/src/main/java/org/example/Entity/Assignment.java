package org.example.Entity;


import org.example.Enums.GradeCategory;

/**
 * Represents an individual graded assignment within a course category.
 */
public class Assignment {

    private String name;
    private double pointsEarned;
    private double pointsPossible;
    private GradeCategory category;

    public Assignment(String name, double pointsEarned, double pointsPossible, GradeCategory category) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Assignment name cannot be null or empty");
        }
        if (pointsPossible <= 0) {
            throw new IllegalArgumentException("Points possible must be greater than zero");
        }
        if (pointsEarned < 0 || pointsEarned > pointsPossible) {
            throw new IllegalArgumentException("Invalid points earned");
        }
        this.name = name;
        this.pointsEarned = pointsEarned;
        this.pointsPossible = pointsPossible;
        this.category = category;
    }

    // Percentage score for this assignment
    public double getPercentage() {
        return pointsPossible == 0 ? 0.0 : (pointsEarned / pointsPossible) * 100.0;
    }

    public String getName() {
        return name;
    }

    public double getPointsEarned() {
        return pointsEarned;
    }

    public double getPointsPossible() {
        return pointsPossible;
    }

    public GradeCategory getCategory() {
        return category;
    }
}