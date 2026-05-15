package com.example.pr24_sommer_23101;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class VerificationCodeActivity extends AppCompatActivity {

    private List<EditText> codeFields = new ArrayList<>();
    private TextView tvTimer;
    private ImageView ivBack;
    private String correctCode;
    private String email;
    private CountDownTimer timer;
    private long timeLeftInMillis = 60000; // 60 секунд
    private int currentFieldIndex = 0;

    private TextView tvKey0, tvKey1, tvKey2, tvKey3, tvKey4,
            tvKey5, tvKey6, tvKey7, tvKey8, tvKey9;
    private ImageView ivDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verification_code);

        correctCode = getIntent().getStringExtra("verification_code");
        email = getIntent().getStringExtra("email");

        initViews();
        setupCodeFields();
        setupKeyboard();
        startTimer();
    }

    private void initViews() {
        tvTimer = findViewById(R.id.tvTimer);
        ivBack = findViewById(R.id.ivBack);

        codeFields.add(findViewById(R.id.etCode1));
        codeFields.add(findViewById(R.id.etCode2));
        codeFields.add(findViewById(R.id.etCode3));
        codeFields.add(findViewById(R.id.etCode4));

        tvKey0 = findViewById(R.id.tvKey0);
        tvKey1 = findViewById(R.id.tvKey1);
        tvKey2 = findViewById(R.id.tvKey2);
        tvKey3 = findViewById(R.id.tvKey3);
        tvKey4 = findViewById(R.id.tvKey4);
        tvKey5 = findViewById(R.id.tvKey5);
        tvKey6 = findViewById(R.id.tvKey6);
        tvKey7 = findViewById(R.id.tvKey7);
        tvKey8 = findViewById(R.id.tvKey8);
        tvKey9 = findViewById(R.id.tvKey9);
        ivDelete = findViewById(R.id.ivDelete);

        ivBack.setOnClickListener(v -> finish());
    }

    private void setupCodeFields() {
        for (int i = 0; i < codeFields.size(); i++) {
            final int index = i;
            EditText field = codeFields.get(i);

            field.setOnFocusChangeListener((v, hasFocus) -> {
                if (hasFocus) {
                    currentFieldIndex = index;
                }
            });

            field.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    if (s.length() == 1 && index < 3) {
                        codeFields.get(index + 1).requestFocus();
                    }
                    checkCodeComplete();
                }

                @Override
                public void afterTextChanged(Editable s) {}
            });
        }
    }

    private void setupKeyboard() {
        View.OnClickListener numberClickListener = v -> {
            String number = ((TextView) v).getText().toString();
            insertDigit(number);
        };

        tvKey0.setOnClickListener(numberClickListener);
        tvKey1.setOnClickListener(numberClickListener);
        tvKey2.setOnClickListener(numberClickListener);
        tvKey3.setOnClickListener(numberClickListener);
        tvKey4.setOnClickListener(numberClickListener);
        tvKey5.setOnClickListener(numberClickListener);
        tvKey6.setOnClickListener(numberClickListener);
        tvKey7.setOnClickListener(numberClickListener);
        tvKey8.setOnClickListener(numberClickListener);
        tvKey9.setOnClickListener(numberClickListener);

        ivDelete.setOnClickListener(v -> deleteDigit());
    }

    private void insertDigit(String digit) {
        for (int i = 0; i < codeFields.size(); i++) {
            if (codeFields.get(i).getText().toString().isEmpty()) {
                codeFields.get(i).setText(digit);
                if (i < 3) {
                    codeFields.get(i + 1).requestFocus();
                }
                currentFieldIndex = i;
                checkCodeComplete();
                return;
            }
        }
        codeFields.get(3).setText(digit);
        checkCodeComplete();
    }

    private void deleteDigit() {
        for (int i = 3; i >= 0; i--) {
            if (!codeFields.get(i).getText().toString().isEmpty()) {
                codeFields.get(i).setText("");
                codeFields.get(i).requestFocus();
                currentFieldIndex = i;
                return;
            }
        }
        codeFields.get(0).requestFocus();
        currentFieldIndex = 0;
    }

    private void checkCodeComplete() {
        StringBuilder enteredCode = new StringBuilder();
        for (EditText field : codeFields) {
            enteredCode.append(field.getText().toString());
        }

        if (enteredCode.length() == 4) {
            if (enteredCode.toString().equals(correctCode)) {
                timer.cancel();
                Toast.makeText(this, "Код верный", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(VerificationCodeActivity.this, CreatePasswordActivity.class);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Неверный код", Toast.LENGTH_SHORT).show();
                for (EditText field : codeFields) {
                    field.setText("");
                }
                codeFields.get(0).requestFocus();
            }
        }
    }

    private void startTimer() {
        timer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                int seconds = (int) (millisUntilFinished / 1000);
                tvTimer.setText(String.format("Отправить код повторно можно будет через %d секунд", seconds));
            }

            @Override
            public void onFinish() {
                tvTimer.setText("Отправить код повторно");
                tvTimer.setTextColor(getResources().getColor(R.color.blue_primary));
                tvTimer.setClickable(true);
                tvTimer.setOnClickListener(v -> resendCode());
            }
        }.start();
    }

    private void resendCode() {
        java.util.Random random = new java.util.Random();
        int newCode = 1000 + random.nextInt(9000);
        correctCode = String.valueOf(newCode);

        Toast.makeText(this,
                "Новый код подтверждения: " + newCode,
                Toast.LENGTH_LONG).show();

        timeLeftInMillis = 60000;
        tvTimer.setTextColor(getResources().getColor(R.color.gray_text));
        tvTimer.setClickable(false);
        startTimer();

        for (EditText field : codeFields) {
            field.setText("");
        }
        codeFields.get(0).requestFocus();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) {
            timer.cancel();
        }
    }
}