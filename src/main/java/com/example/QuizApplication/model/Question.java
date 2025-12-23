package com.example.QuizApplication.model;

import java.util.ArrayList;

public class Question {
    private int id;
    private String questionText;
    private ArrayList<String> options;
    private String correctAnswer;



    public Question (int id, String questionText, ArrayList<String> options, String correctAnswer){
        this.id = id;
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public int getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public ArrayList<String> getOptions() {
        return options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setOptions(ArrayList<String> options) {
        this.options = options;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }
    @Override
    public String toString(){
        return "Question{" +
                "id='" + id + '\'' +
                ", Question Text='" + questionText + '\'' +
                ", Options='" + options + '\'' +
                ", Correct Answer='" + correctAnswer +'\'' +
                '}';
    }
}
