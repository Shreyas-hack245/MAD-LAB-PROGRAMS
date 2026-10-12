package com.example.lab2;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Button btn;
    ConstraintLayout constraintLayout;


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_main);
        btn=findViewById(R.id.button2);
        constraintLayout=findViewById(R.id.constrainlayout);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Random rand=new Random();
                int color=Color.argb(255,rand.nextInt(256),rand.nextInt(256),rand.nextInt(256));
                constraintLayout.setBackgroundColor(color);
            }});

    }
}
