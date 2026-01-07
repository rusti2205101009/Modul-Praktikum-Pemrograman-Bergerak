package com.example.modul5;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

public class CashierActivity extends AppCompatActivity {
    EditText inputPrice, inputQty, inputPay;
    TextView textTotal, textChange;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_cashier);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        setContentView(R.layout.activity_cashier);

        inputPrice = findViewById(R.id.inputPrice);
        inputQty = findViewById(R.id.inputQty);
        inputPay = findViewById(R.id.inputPay);
        textTotal = findViewById(R.id.textTotal);
        textChange = findViewById(R.id.textChange);

        TextWatcher watcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculate();
            }

            @Override public void afterTextChanged(Editable s) {}
        };

        inputPrice.addTextChangedListener(watcher);
        inputQty.addTextChangedListener(watcher);
        inputPay.addTextChangedListener(watcher);
    }

    private void calculate() {
        String priceStr = inputPrice.getText().toString();
        String qtyStr = inputQty.getText().toString();
        String payStr = inputPay.getText().toString();

        double price = priceStr.isEmpty() ? 0 : Double.parseDouble(priceStr);
        int qty = qtyStr.isEmpty() ? 0 : Integer.parseInt(qtyStr);
        double pay = payStr.isEmpty() ? 0 : Double.parseDouble(payStr);

        double total = price * qty;
        textTotal.setText("Total Bayar: Rp " + total);

        double change = pay - total;
        if (change >= 0) {
            textChange.setText("Kembalian: Rp " + change);
        } else {
            textChange.setText("Uang kurang: Rp " + Math.abs(change));
        }
    }
}