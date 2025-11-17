package com.driver;

public class Student {

    private String name;
    private int age;
    private double averageScore;

    public Student(){
    }

    public Student(String name, int age, double averageScore){
        this.name = name;
        this.age = age;
        this.averageScore = averageScore;
    }

    public String getName(){
        return this.name;
    }

    public int getAge(){
        return this.age;
    }

    public double getAverageScore() {
        return this.averageScore;
    }

}
