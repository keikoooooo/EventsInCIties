package com.example.api;

import java.time.LocalDateTime;

public class Note {
    private long id;
    private String text;
    private LocalDateTime date;
    //private String date;
    public Note(){

    }
    public Note(String text, LocalDateTime date){
        this.text = text;
        this.date = date;
    }

    public long getId() {
        return id;
    }
    public LocalDateTime getDate(){
        return date;
    }
    public String getText(){
        return  text;
    }
}
