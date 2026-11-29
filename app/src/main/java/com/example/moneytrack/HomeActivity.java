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

import com.google.android.material.card.MaterialCardView;

import java.text.NumberFormat;
import java.util.Locale;

public class HomeActivity extends AppCompatActivity {

    private TextView tvGreeting;
    private TextView tvTotalBalanceValue;
    private TextView tvMonthlyGrowth;
    private TextView tvIncomeValue;
    private TextView tvExpensesValue;
    private TextView tvSavingsTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        View rootView = findViewById(R.id.homeRoot);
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

        tvGreeting = findViewById(R.id.tvGreeting);
        tvTotalBalanceValue = findViewById(R.id.tvTotalBalanceValue);
        tvMonthlyGrowth = findViewById(R.id.tvMonthlyGrowth);
        tvIncomeValue = findViewById(R.id.tvIncomeValue);
        tvExpensesValue = findViewById(R.id.tvExpensesValue);
        tvSavingsTitle = findViewById(R.id.tvSavingsTitle);

        bindHomeData("Alex", 12450.80, 8.2, 4850.00, 2340.50, 52);
        setupClickListeners();
    }

    private void bindHomeData(
            String userName,
            double totalBalance,
            double growthPercent,
            double income,
            double expenses,
            int savedPercent
    ) {
        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);

        if (tvGreeting != null) {
            tvGreeting.setText("Hello, " + userName);
        }
        if (tvTotalBalanceValue != null) {
            tvTotalBalanceValue.setText(currency.format(totalBalance));
        }
        if (tvMonthlyGrowth != null) {
            tvMonthlyGrowth.setText("↑ " + growthPercent + "% this month");
        }
        if (tvIncomeValue != null) {
            tvIncomeValue.setText(currency.format(income));
        }
        if (tvExpensesValue != null) {
            tvExpensesValue.setText(currency.format(expenses));
        }
        if (tvSavingsTitle != null) {
            tvSavingsTitle.setText("You saved " + savedPercent + "% of your income");
        }
    }

    private void setupClickListeners() {
        MaterialCardView btnNotification = findViewById(R.id.btnNotification);
        TextView tvSeeAll = findViewById(R.id.tvSeeAll);
        MaterialCardView fabAdd = findViewById(R.id.fabAddTransaction);
        LinearLayout navHome = findViewById(R.id.navHome);
        LinearLayout navTransactions = findViewById(R.id.navTransactions);
        LinearLayout navStats = findViewById(R.id.navStats);
        LinearLayout navProfile = findViewById(R.id.navProfile);

        if (btnNotification != null) {
            btnNotification.setOnClickListener(v -> showToast("Notifications"));
        }
        if (tvSeeAll != null) {
            tvSeeAll.setOnClickListener(v -> showToast("See all transactions"));
        }
        if (fabAdd != null) {
            fabAdd.setOnClickListener(v -> showToast("Add new transaction"));
        }
        if (navHome != null) {
            navHome.setOnClickListener(v -> showToast("Home"));
        }
        if (navTransactions != null) {
            navTransactions.setOnClickListener(v -> showToast("Transactions"));
        }
        if (navStats != null) {
            navStats.setOnClickListener(v -> showToast("Stats"));
        }
        if (navProfile != null) {
            navProfile.setOnClickListener(v -> showToast("Profile"));
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}