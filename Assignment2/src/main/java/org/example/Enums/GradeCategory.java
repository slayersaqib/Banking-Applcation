package org.example.Enums;

public enum GradeCategory {
    HOMEWORK(20),
    QUIZZES(20),
    MIDTERM(25),
    FINAL_EXAM(35);

    private final int weight;

    GradeCategory(int weight) {
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }
}

