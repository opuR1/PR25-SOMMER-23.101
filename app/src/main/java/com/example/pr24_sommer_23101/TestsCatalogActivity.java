package com.example.pr24_sommer_23101;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class TestsCatalogActivity extends AppCompatActivity {

    private EditText etSearch;
    private TextView tvPopular, tvCovid, tvComplex;
    private LinearLayout popularContainer, covidContainer, complexContainer;
    private String currentCategory = "Популярные";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tests_catalog);

        initViews();
        setupCategoryTabs();
        setupSearch();
        setupBottomMenu();

        showCategory(currentCategory);
    }

    private void initViews() {
        etSearch = findViewById(R.id.etSearch);
        tvPopular = findViewById(R.id.tvPopular);
        tvCovid = findViewById(R.id.tvCovid);
        tvComplex = findViewById(R.id.tvComplex);
        popularContainer = findViewById(R.id.popularContainer);
        covidContainer = findViewById(R.id.covidContainer);
        complexContainer = findViewById(R.id.complexContainer);
    }

    private void setupCategoryTabs() {
        View.OnClickListener tabListener = v -> {
            tvPopular.setBackground(ContextCompat.getDrawable(this, R.drawable.tab_bg));
            tvCovid.setBackground(ContextCompat.getDrawable(this, R.drawable.tab_bg));
            tvComplex.setBackground(ContextCompat.getDrawable(this, R.drawable.tab_bg));
            tvPopular.setTextColor(ContextCompat.getColor(this, android.R.color.black));
            tvCovid.setTextColor(ContextCompat.getColor(this, android.R.color.black));
            tvComplex.setTextColor(ContextCompat.getColor(this, android.R.color.black));

            v.setBackgroundColor(ContextCompat.getColor(this, R.color.light_blue));
            ((TextView) v).setTextColor(ContextCompat.getColor(this, R.color.blue));

            if (v.getId() == R.id.tvPopular) {
                currentCategory = "Популярные";
                showCategory(currentCategory);
            } else if (v.getId() == R.id.tvCovid) {
                currentCategory = "Covid";
                showCategory(currentCategory);
            } else {
                currentCategory = "Комплексные";
                showCategory(currentCategory);
            }

            applySearchFilter();
        };

        tvPopular.setOnClickListener(tabListener);
        tvCovid.setOnClickListener(tabListener);
        tvComplex.setOnClickListener(tabListener);

        tvPopular.setBackgroundColor(ContextCompat.getColor(this, R.color.light_blue));
        tvPopular.setTextColor(ContextCompat.getColor(this, R.color.blue));
    }

    private void showCategory(String category) {
        popularContainer.setVisibility(View.GONE);
        covidContainer.setVisibility(View.GONE);
        complexContainer.setVisibility(View.GONE);

        if (category.equals("Популярные")) {
            popularContainer.setVisibility(View.VISIBLE);
        } else if (category.equals("Covid")) {
            covidContainer.setVisibility(View.VISIBLE);
        } else if (category.equals("Комплексные")) {
            complexContainer.setVisibility(View.VISIBLE);
        }
    }

    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                applySearchFilter();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void applySearchFilter() {
        String query = etSearch.getText().toString().trim().toLowerCase();

        if (!query.isEmpty()) {
            Toast.makeText(this, "Поиск: " + query, Toast.LENGTH_SHORT).show();
        }
    }

    private void setupBottomMenu() {
        findViewById(R.id.menu_analyses).setOnClickListener(v -> {
            Toast.makeText(this, "Вы уже на экране Анализы", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.menu_results).setOnClickListener(v -> {
            Intent intent = new Intent(TestsCatalogActivity.this, MainActivity.class);
            intent.putExtra("title", "Результаты");
            startActivity(intent);
        });

        findViewById(R.id.menu_support).setOnClickListener(v -> {
            Intent intent = new Intent(TestsCatalogActivity.this, MainActivity.class);
            intent.putExtra("title", "Поддержка");
            startActivity(intent);
        });

        findViewById(R.id.menu_profile).setOnClickListener(v -> {
            Intent intent = new Intent(TestsCatalogActivity.this, MainActivity.class);
            intent.putExtra("title", "Профиль");
            startActivity(intent);
        });
    }
}