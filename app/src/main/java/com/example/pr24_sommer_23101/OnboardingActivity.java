package com.example.pr24_sommer_23101;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.ArrayList;
import java.util.List;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private TabLayout tabLayout;
    private TextView tvSkip;
    private OnboardingAdapter adapter;
    private List<OnboardingItem> items;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.viewPager);
        tabLayout = findViewById(R.id.tabLayout);
        tvSkip = findViewById(R.id.tvSkip);

        items = new ArrayList<>();
        items.add(new OnboardingItem(
                R.drawable.ic_test_tubes,
                "Анализы",
                "Экспресс сбор и получение проб"
        ));
        items.add(new OnboardingItem(
                R.drawable.ic_results,
                "Уведомления",
                "Вы быстро узнаете о результатах"
        ));
        items.add(new OnboardingItem(
                R.drawable.ic_reminder,
                "Мониторинг",
                "Наши врачи всегда наблюдают за вашими показателями здоровья"
        ));

        adapter = new OnboardingAdapter(items);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {}).attach();

        tvSkip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int currentItem = viewPager.getCurrentItem();
                if (currentItem < items.size() - 1) {
                    viewPager.setCurrentItem(currentItem + 1, true);
                } else {
                    navigateToAuth();
                }
            }
        });

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                if (position == items.size() - 1) {
                    tvSkip.setText("Завершить");
                } else {
                    tvSkip.setText("Пропустить");
                }
            }
        });
    }

    private void navigateToAuth() {
        Intent intent = new Intent(OnboardingActivity.this, AuthActivity.class);
        startActivity(intent);
        finish();
    }
}