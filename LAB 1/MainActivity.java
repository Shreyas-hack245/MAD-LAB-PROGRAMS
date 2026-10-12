package com.example.lab1;
import android.os.Bundle;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.lab1.databinding.ActivityMainBinding;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.CheckBox;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
public class MainActivity extends AppCompatActivity {

    CheckBox pizza, burger, noodles, fries;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        pizza = findViewById(R.id.pizza);
        burger = findViewById(R.id.burger);
        noodles = findViewById(R.id.noodles);
        fries = findViewById(R.id.fries);

    }

    public void btnClick(View view) {
        int total = 0;
        StringBuilder result = new StringBuilder();
        if (pizza.isChecked()) {
            total += 150;
            result.append(" ").append(pizza.getText());
        }
        if (burger.isChecked()) {
            total += 200;
            result.append(" ").append(burger.getText());
        }
        if (fries.isChecked()) {
            total += 100;
            result.append(" ").append(fries.getText());

        }
        if (noodles.isChecked()) {
            total += 300;
            result.append(" ").append(noodles.getText());

        }

        if (total > 0) {
            Toast.makeText(MainActivity.this,
                    "Total cost of items: " + total + "\nFood items selected are:" + result.toString(),
                    Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(MainActivity.this, "None are selected", Toast.LENGTH_SHORT).show();
        }
    }
}