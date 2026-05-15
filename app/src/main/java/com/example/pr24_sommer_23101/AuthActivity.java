package com.example.pr24_sommer_23101;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import java.util.Random;

public class AuthActivity extends AppCompatActivity {

    private EditText etEmail;
    private Button btnNext;
    private Button btnYandex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        etEmail = findViewById(R.id.etEmail);
        btnNext = findViewById(R.id.btnNext);
        btnYandex = findViewById(R.id.btnYandex);

        btnNext.setEnabled(false);

        etEmail.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                validateEmailField();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateEmail()) {
                    sendVerificationCode();
                }
            }
        });

        btnYandex.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AuthActivity.this,
                        "Вход через Яндекс временно недоступен",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void validateEmailField() {
        String email = etEmail.getText().toString().trim();
        boolean isValid = !TextUtils.isEmpty(email) &&
                android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches();

        btnNext.setEnabled(isValid);

        if (isValid) {
            btnNext.setBackgroundTintList(ColorStateList.valueOf(
                    ContextCompat.getColor(this, R.color.blue_primary)));
        } else {
            btnNext.setBackgroundTintList(ColorStateList.valueOf(
                    ContextCompat.getColor(this, R.color.gray_disabled)));
        }
    }

    private boolean validateEmail() {
        String email = etEmail.getText().toString().trim();

        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Введите E-mail");
            return false;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Введите корректный E-mail");
            return false;
        }

        return true;
    }

    private void sendVerificationCode() {
        Random random = new Random();
        int code = 1000 + random.nextInt(9000);

        Toast.makeText(this,
                "Код подтверждения: " + code,
                Toast.LENGTH_LONG).show();

        Intent intent = new Intent(AuthActivity.this, VerificationCodeActivity.class);
        intent.putExtra("verification_code", String.valueOf(code));
        intent.putExtra("email", etEmail.getText().toString().trim());
        startActivity(intent);
    }
}