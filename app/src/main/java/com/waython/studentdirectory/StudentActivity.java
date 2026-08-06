package com.waython.studentdirectory;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class StudentActivity extends AppCompatActivity {

    ListView listViewStudents;

    String[] students = {
            "John",
            "Mary",
            "Peter",
            "Asha",
            "David",
            "Neema",
            "Joseph",
            "Grace",
            "Michael",
            "Esther"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student);

        listViewStudents = findViewById(R.id.listViewStudents);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                students
        );

        listViewStudents.setAdapter(adapter);
    }
}