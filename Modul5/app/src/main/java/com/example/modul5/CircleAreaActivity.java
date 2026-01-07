package com.example.modul5;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class CircleAreaActivity extends AppCompatActivity {
    EditText inputRadius;
    Button btnCalculate;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_circle_area);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
        setContentView(R.layout.activity_circle_area);

        inputRadius = findViewById(R.id.inputRadius);
        btnCalculate = findViewById(R.id.btnCalculate);
        textResult = findViewById(R.id.textResult);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String radiusStr = inputRadius.getText().toString();
                if (!radiusStr.isEmpty()) {
                    double r = Double.parseDouble(radiusStr);
                    double luas = Math.PI * r * r;
                    textResult.setText("Luas: " + String.format("%.2f", luas));
                } else {
                    inputRadius.setError("Masukkan nilai r");
                }
            }
        });
    }
}