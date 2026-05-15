package com.example.pr24_sommer_23101;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class CreatePasswordActivity extends AppCompatActivity {

    private List<View> pinDots = new ArrayList<>();
    private StringBuilder pinCode = new StringBuilder();
    private TextView tvSkip;
    private ImageView ivDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_password);

        initViews();
        setupKeyboard();
    }

    private void initViews() {
        pinDots.add(findViewById(R.id.dot1));
        pinDots.add(findViewById(R.id.dot2));
        pinDots.add(findViewById(R.id.dot3));
        pinDots.add(findViewById(R.id.dot4));

        tvSkip = findViewById(R.id.tvSkip);
        ivDelete = findViewById(R.id.ivDelete);

        tvSkip.setOnClickListener(v -> navigateToNextScreen());
    }

    private void setupKeyboard() {
        View.OnClickListener numberClickListener = v -> {
            String number = ((TextView) v).getText().toString();
            addDigit(number);
        };

        findViewById(R.id.tvKey0).setOnClickListener(numberClickListener);
        findViewById(R.id.tvKey1).setOnClickListener(numberClickListener);
        findViewById(R.id.tvKey2).setOnClickListener(numberClickListener);
        findViewById(R.id.tvKey3).setOnClickListener(numberClickListener);
        findViewById(R.id.tvKey4).setOnClickListener(numberClickListener);
        findViewById(R.id.tvKey5).setOnClickListener(numberClickListener);
        findViewById(R.id.tvKey6).setOnClickListener(numberClickListener);
        findViewById(R.id.tvKey7).setOnClickListener(numberClickListener);
        findViewById(R.id.tvKey8).setOnClickListener(numberClickListener);
        findViewById(R.id.tvKey9).setOnClickListener(numberClickListener);

        ivDelete.setOnClickListener(v -> removeDigit());
    }

    private void addDigit(String digit) {
        if (pinCode.length() < 4) {
            pinCode.append(digit);
            updateDots();

            if (pinCode.length() == 4) {
                new android.os.Handler().postDelayed(() -> {
                    Toast.makeText(CreatePasswordActivity.this,
                            "Пин-код создан: " + pinCode.toString(),
                            Toast.LENGTH_SHORT).show();
                    navigateToNextScreen();
                }, 300);
            }
        }
    }

    private void removeDigit() {
        if (pinCode.length() > 0) {
            pinCode.deleteCharAt(pinCode.length() - 1);
            updateDots();
        }
    }

    private void updateDots() {
        for (int i = 0; i < pinDots.size(); i++) {
            if (i < pinCode.length()) {
                pinDots.get(i).setBackgroundResource(R.drawable.pin_dot_filled);
            } else {
                pinDots.get(i).setBackgroundResource(R.drawable.pin_dot_empty);
            }
        }
    }

    private void navigateToNextScreen() {
        Intent intent = new Intent(CreatePasswordActivity.this, CreatePatientCardActivity.class);
        startActivity(intent);
    }
}