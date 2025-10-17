package com.example.lab4;

import java.util.List;

public class CheckListNote extends Note {
    private List<String> items;
    public CheckListNote(String title,String createdDate,List<String>items){
        super(title,createdDate);
        this.items = items;
    }
    @Override
    public void display(){
        System.out.println(title+"("+createdDate+")");
        System.out.println(items);
    }
}
