package com.example.backgroundcolorchange;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.jetbrains.annotations.NotNull;

public class MainActivity extends AppCompatActivity {
    //main code(to read)
    TextView textView;
    ConstraintLayout layout;
    //till here

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //main code(to read)
        textView = findViewById(R.id.textView);
        layout = findViewById(R.id.main);
        registerForContextMenu(textView);
        //till here
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    @Override
    //main code(to read)
    public boolean onContextItemSelected(@NotNull MenuItem item){
        if (item.getTitle()=="Yellow"){
            layout.setBackgroundColor((Color.YELLOW));
        } else if (item.getTitle()=="Blue") {
            layout.setBackgroundColor(Color.BLUE);
        } else if (item.getTitle()=="Red") {
            layout.setBackgroundColor(Color.RED);
        }
        return true;
    }
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo){
        menu.setHeaderTitle("Choose Your Color");
        menu.add("Yellow");
        menu.add("Red");
        menu.add("Blue");
        super.onCreateContextMenu(menu,v,menuInfo);
    }
    //till here
}
//-4SO22CS050
