package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText billAmount;
    EditText tipPercentage;
    SwitchCompat roundSwitch;
    TextView tipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        billAmount = findViewById(R.id.billAmount);
        tipPercentage = findViewById(R.id.tipPercentage);
        roundSwitch = findViewById(R.id.roundSwitch);
        tipResult = findViewById(R.id.tipResult);

        TextWatcher watcher = new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s,
                                          int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s,
                                      int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        billAmount.addTextChangedListener(watcher);
        tipPercentage.addTextChangedListener(watcher);

        roundSwitch.setOnCheckedChangeListener(
                (buttonView, isChecked) -> calculateTip());

        calculateTip();
    }

    private void calculateTip() {

        double bill = getNumber(billAmount);
        double percentage = getNumber(tipPercentage);

        double tip = bill * percentage / 100;

        if (roundSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }

        tipResult.setText(String.format(
                Locale.US, "Tip Amount: $%.2f", tip));
    }

    private double getNumber(EditText field) {
        try {
            double value = Double.parseDouble(
                    field.getText().toString().replace(',', '.'));
            return Math.max(0, value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
