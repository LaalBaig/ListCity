package com.example.listcity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;
    int selectedPos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        cityList = findViewById(R.id.city_list);
        String[] cities ={"Edmonton","Vancouver","Moscow","chichawatni","tahir"   };
        dataList= new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));
        cityAdapter = new ArrayAdapter<>(this,R.layout.content,dataList);
        cityList.setAdapter(cityAdapter);

        cityList.setOnItemClickListener((adapterView, view, position, id) -> selectedPos = position);

        Button addCity = findViewById(R.id.add_city_button);

        addCity.setOnClickListener(v -> {
            //addbutton
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle("Add City");

            // Create input field
            final EditText input = new EditText(MainActivity.this);
            input.setHint("Enter city name");
            builder.setView(input);

            builder.setPositiveButton("Add", (dialog, which) -> {
                String cityName = input.getText().toString().trim();

                if (!cityName.isEmpty()) {
                    dataList.add(cityName);
                    cityAdapter.notifyDataSetChanged(); // refresh list
                } else {
                    Toast.makeText(MainActivity.this, "City name cannot be empty", Toast.LENGTH_SHORT).show();
                }
            });

            builder.setNegativeButton("Cancel", null);

            builder.show();
        });

        //delete city
        Button deleteCity = findViewById(R.id.delete_button);

        deleteCity.setOnClickListener(v -> {

            if (selectedPos != -1) {
                String removedCity = dataList.get(selectedPos);
                dataList.remove(selectedPos);
                cityAdapter.notifyDataSetChanged();

                Toast.makeText(MainActivity.this, removedCity + " deleted", Toast.LENGTH_SHORT).show();

                selectedPos = -1; // reset selection
            } else {
                Toast.makeText(MainActivity.this, "Please select a city first", Toast.LENGTH_SHORT).show();
            }
        });





    }
}