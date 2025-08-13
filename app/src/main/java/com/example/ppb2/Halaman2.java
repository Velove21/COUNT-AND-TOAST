package com.example.ppb2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Toast;
import android.widget.Button;
import android.widget.TextView;
import android.view.View;

public class Halaman2 extends AppCompatActivity {

    private int counter = 0;
    private TextView textViewCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_halaman2);

        Button tombolToast = findViewById(R.id.button1);
        tombolToast.setOnClickListener(v -> {
            counter = 0;
            Toast.makeText(Halaman2.this, "Reset Berhasil", Toast.LENGTH_SHORT).show();
            textViewCount.setText(String.valueOf(counter));
        });


        textViewCount = findViewById(R.id.textview);
        Button buttonAdd = findViewById(R.id.button2);

        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                counter++; //
                textViewCount.setText(String.valueOf(counter));
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
}
