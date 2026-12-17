package com.quiz.quizapi;

public class NewQuestion{
    private String text;
    private String[] options;
    private String correctAnswer;
    public String getText(){
        return text;
    }
    public void setText(String text){
        this.text=text;
    }
    public String[] getOptions(){
        return options;
    } 
    public void setOptions(String[] options){
        this.options=options;
    }

    public String getCorrectAnswer(){
        return correctAnswer;
    }
    public void setCorrectAnswer(String correctAnswer){
        this.correctAnswer=correctAnswer;

    }

}