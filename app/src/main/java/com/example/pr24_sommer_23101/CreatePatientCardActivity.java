package com.example.pr24_sommer_23101;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class CreatePatientCardActivity extends AppCompatActivity {

    private EditText etFirstName, etMiddleName, etLastName, etBirthDate;
    private Spinner spinnerGender;
    private Button btnCreate;
    private String selectedGender = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_patient_card);

        initViews();
        setupGenderSpinner();
        setupDatePicker();
        setupTextWatchers();
    }

    private void initViews() {
        etFirstName = findViewById(R.id.etFirstName);
        etMiddleName = findViewById(R.id.etMiddleName);
        etLastName = findViewById(R.id.etLastName);
        etBirthDate = findViewById(R.id.etBirthDate);
        spinnerGender = findViewById(R.id.spinnerGender);
        btnCreate = findViewById(R.id.btnCreate);

        btnCreate.setOnClickListener(v -> createPatientCard());
    }

    private void setupGenderSpinner() {
        String[] genders = {"Пол", "Мужской", "Женский"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                genders
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGender.setAdapter(adapter);

        spinnerGender.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    selectedGender = genders[position];
                } else {
                    selectedGender = "";
                }
                validateFields();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedGender = "";
                validateFields();
            }
        });
    }

    private void setupDatePicker() {
        etBirthDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    CreatePatientCardActivity.this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {
                        String date = selectedDay + " " +
                                getMonthName(selectedMonth) + " " +
                                selectedYear;
                        etBirthDate.setText(date);
                        validateFields();
                    },
                    year, month, day
            );
            datePickerDialog.show();
        });
    }

    private String getMonthName(int month) {
        String[] months = {
                "января", "февраля", "марта", "апреля", "мая", "июня",
                "июля", "августа", "сентября", "октября", "ноября", "декабря"
        };
        return months[month];
    }

    private void setupTextWatchers() {
        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                validateFields();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        etFirstName.addTextChangedListener(textWatcher);
        etMiddleName.addTextChangedListener(textWatcher);
        etLastName.addTextChangedListener(textWatcher);
    }

    private void validateFields() {
        boolean isValid = !TextUtils.isEmpty(etFirstName.getText().toString().trim())
                && !TextUtils.isEmpty(etMiddleName.getText().toString().trim())
                && !TextUtils.isEmpty(etLastName.getText().toString().trim())
                && !TextUtils.isEmpty(etBirthDate.getText().toString().trim())
                && !TextUtils.isEmpty(selectedGender);

        btnCreate.setEnabled(isValid);
    }

    private void createPatientCard() {
        String firstName = etFirstName.getText().toString().trim();
        String middleName = etMiddleName.getText().toString().trim();
        String lastName = etLastName.getText().toString().trim();
        String birthDate = etBirthDate.getText().toString().trim();

        String message = "Карта пациента создана:\n" +
                firstName + " " + middleName + " " + lastName + "\n" +
                birthDate + "\n" +
                selectedGender;

        Toast.makeText(this, message, Toast.LENGTH_LONG).show();

        Intent intent = new Intent(CreatePatientCardActivity.this, TestsCatalogActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}