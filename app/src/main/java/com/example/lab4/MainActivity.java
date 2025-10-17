package com.example.lab4;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public static void main(String[]args) {
        TextNote note1 = new TextNote("Hello", "23/07/2025", "I hate everything");
        note1.display();

        TextNote textNoteA = new TextNote("Do homework", "23/07/2025", "Do homework");
        String resultToDoSth = textNoteA.getTextContent();
        textNoteA.setTextContent("I can't do homework!!!");
        textNoteA.display();

        List<String> item = Arrays.asList("Go home", "Do homework", "Sleep");
        CheckListNote checkNoteA = new CheckListNote("To Do List", "23/07/2025", item);
        checkNoteA.display();
    }
}