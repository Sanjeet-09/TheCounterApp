package com.example.thecounterapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.sql.SQLOutput;

public class MainActivity extends AppCompatActivity {

    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View view3 = findViewById(R.id.view3);
        TextView counter = findViewById(R.id.counter);
        Button reset = findViewById(R.id.reset);
        Button previous = findViewById(R.id.previous);
        Button next = findViewById(R.id.next);

        reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                counter.setText(""+ resetCounter());
            }
        });

        previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                counter.setText(""+ countPrevious());
            }
        });

        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                counter.setText(""+ countNext());
            }
        });

    }
    public int resetCounter(){
        count=0;
        return count;
    }

    public int countPrevious(){
        return --count;
    }

    public int countNext(){
        return ++count;
    }
}