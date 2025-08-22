package com.example.a3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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
    public static void main(String[] args) {
        Note note1 = new Note();
        User user1 = new User();

        note1.title = "OOP Class";
        note1.content = "Code";
        note1.createdDate = 18072568;
        user1.nameUser = "Mai";
        user1.idUser = 003;
        user1.fieldOfStudy = "CPE";

        note1.getSummary();
        user1.takeNote();
    }
}