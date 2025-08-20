package com.example.Student;

public class Student {
    private String name;
    private String indexNum;
    private int year;

    public Student(String name, int year, String indexNum) {
        this.name = name;
        this.year = year;
        this.indexNum = indexNum;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIndexNum() {
        return indexNum;
    }

    public void setIndexNum(String indexNum) {
        this.indexNum = indexNum;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
