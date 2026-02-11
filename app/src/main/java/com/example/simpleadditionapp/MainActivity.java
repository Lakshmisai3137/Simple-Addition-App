package com.example.simpleadditionapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
int sum;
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
        Button Add;
        EditText firstno;
        EditText secondno;
        TextView Result;

        Add = findViewById(R.id.button);
        firstno = findViewById(R.id.firstno);
        secondno = findViewById(R.id.secondno);
        Result = findViewById(R.id.result);


        Add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int Firstno = Integer.parseInt(firstno.getText().toString());
                int Secondno = Integer.parseInt(secondno.getText().toString());
                sum = Firstno + Secondno;
                Result.setText(String.valueOf(sum));
            }
        });
            }
        }
