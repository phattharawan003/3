package com.example.a3;

public class Note {
    String title;
    String content;
    int createdDate;

    void getSummary(){
        System.out.println(title);
        System.out.println(content);
        System.out.println(createdDate);
    }
}
