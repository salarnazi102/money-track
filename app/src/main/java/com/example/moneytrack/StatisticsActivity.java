package com.example.moneytrack;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.NumberFormat;
import java.util.Locale;

public class StatisticsActivity extends AppCompatActivity {

    private TextView tvSelectedMonth;
    private TextView tvTotalSpent;
    private TextView tvWeeklyTotal;
    private DonutChartView donutChart;
    private WeeklyBarChartView weeklyBarChart;

    private final String[] months = {"October 2026", "November 2026", "December 2026"};
    private int currentMonthIndex = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistics);

        View rootView = findViewById(R.id.statsRoot);
        if (rootView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(
                        systemBars.left,
                        systemBars.top,
                        systemBars.right,
                        systemBars.bottom
                );
                return insets;
            });
        }

        tvSelectedMonth = findViewById(R.id.tvSelectedMonth);
        tvTotalSpent = findViewById(R.id.tvTotalSpent);
        tvWeeklyTotal = findViewById(R.id.tvWeeklyTotal);
        donutChart = findViewById(R.id.donutChart);
        weeklyBarChart = findViewById(R.id.weeklyBarChart);

        bindStatistics(2340.50, 445.90);
        setupMonthControls();
        setupBottomNav();
    }

    private void bindStatistics(double totalSpent, double weeklyTotal) {
        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);
        if (tvSelectedMonth != null) {
            tvSelectedMonth.setText(months[currentMonthIndex]);
        }
        if (tvTotalSpent != null) {
            tvTotalSpent.setText(currency.format(totalSpent));
        }
        if (tvWeeklyTotal != null) {
            tvWeeklyTotal.setText(currency.format(weeklyTotal));
        }
        if (donutChart != null) {
            donutChart.setSlices(
                    new float[]{45f, 25f, 20f, 10f},
                    new int[]{
                            0xFF10B981,
                            0xFF3B82F6,
                            0xFFF59E0B,
                            0xFFA78BFA
                    }
            );
        }
        if (weeklyBarChart != null) {
            weeklyBarChart.setWeeklyData(
                    new float[]{0.32f, 0.58f, 0.28f, 0.88f, 0.52f, 0.38f, 0.56f},
                    3
            );
        }
    }

    private void setupMonthControls() {
        TextView btnPrev = findViewById(R.id.btnPrevMonth);
        TextView btnNext = findViewById(R.id.btnNextMonth);

        if (btnPrev != null) {
            btnPrev.setOnClickListener(v -> {
                if (currentMonthIndex > 0) {
                    currentMonthIndex--;
                    tvSelectedMonth.setText(months[currentMonthIndex]);
                }
            });
        }

        if (btnNext != null) {
            btnNext.setOnClickListener(v -> {
                if (currentMonthIndex < months.length - 1) {
                    currentMonthIndex++;
                    tvSelectedMonth.setText(months[currentMonthIndex]);
                }
            });
        }
    }

    private void setupBottomNav() {
        LinearLayout navHome = findViewById(R.id.navHome);
        LinearLayout navTransactions = findViewById(R.id.navTransactions);
        LinearLayout navStats = findViewById(R.id.navStats);
        LinearLayout navProfile = findViewById(R.id.navProfile);

        if (navHome != null) {
            navHome.setOnClickListener(v -> Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show());
        }
        if (navTransactions != null) {
            navTransactions.setOnClickListener(v -> Toast.makeText(this, "Transactions", Toast.LENGTH_SHORT).show());
        }
        if (navStats != null) {
            navStats.setOnClickListener(v -> Toast.makeText(this, "Stats", Toast.LENGTH_SHORT).show());
        }
        if (navProfile != null) {
            navProfile.setOnClickListener(v -> Toast.makeText(this, "Profile", Toast.LENGTH_SHORT).show());
        }
    }
}