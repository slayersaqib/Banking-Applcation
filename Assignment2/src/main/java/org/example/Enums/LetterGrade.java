package org.example.Enums;

public enum LetterGrade {
    A(4.0),
    B(3.0),
    C(2.0),
    D(1.0),
    F(0.0);

    private final double points;

    LetterGrade(double points) {
        this.points = points;
    }

    public double getGpa() {
        return points;
    }
}
