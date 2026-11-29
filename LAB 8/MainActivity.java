package com.example.database;

import android.database.Cursor;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText courseNameEdt, courseDurationEdt;
    private Button addCourseBtn, fetchBtn;
    private DBHandler dbHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        courseNameEdt = findViewById(R.id.text1);
        courseDurationEdt  = findViewById(R.id.text2);
        addCourseBtn = findViewById(R.id.btn1);
        fetchBtn = findViewById(R.id.btn2);

        dbHandler = new DBHandler(MainActivity.this);

        addCourseBtn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                String courseName = courseNameEdt.getText().toString();
                String courseDuration = courseDurationEdt.getText().toString();

                if(courseName.isEmpty() && courseDuration.isEmpty()){
                    Toast.makeText(MainActivity.this, "PLease enter all the data..", Toast.LENGTH_SHORT).show();
                    return;
                }

                dbHandler.addNewCourse(courseName, courseDuration);

                Toast.makeText(MainActivity.this, "Course has been added", Toast.LENGTH_SHORT).show();
                courseNameEdt.setText("");
                courseDurationEdt.setText("");
            }
        });

        fetchBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Cursor res = dbHandler.getdata();
                if(res.getCount() == 0){
                    Toast.makeText(MainActivity.this, "No entries found", Toast.LENGTH_SHORT).show();
                    return;
                }
                StringBuffer buffer = new StringBuffer();
                while (res.moveToNext()){
                    buffer.append("courseName:"+res.getString(1) + "\n");
                    buffer.append("courseDuration:" + res.getString(2)+"\n");
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setCancelable(true);
                builder.setTitle("Entries");
                builder.setMessage(buffer.toString());
                builder.show();
            }
        });
    }
}