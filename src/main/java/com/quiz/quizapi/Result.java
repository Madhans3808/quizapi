package com.quiz.quizapi;

public class Result {
    private int score;
    private int total;
    private double percent;

    public Result(int score, int total) {
        this.score = score;
        this.total = total;
        this.percent = (total == 0) ? 0 : (score * 100.0) / total;
    }

    public int getScore() {
        return score;
    }

    public int getTotal() {
        return total;
    }

    public double getPercent() {
        return percent;
    }
}