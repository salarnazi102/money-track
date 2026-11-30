package com.example.moneytrack;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

public class TransactionsActivity extends AppCompatActivity {

    private EditText etSearchTransactions;
    private MaterialCardView chipAll;
    private MaterialCardView chipIncome;
    private MaterialCardView chipExpense;
    private TextView tvChipAll;
    private TextView tvChipIncome;
    private TextView tvChipExpense;

    private LinearLayout itemFreshMarket;
    private LinearLayout itemCoffeeCo;
    private LinearLayout itemMonthlySalary;
    private LinearLayout itemCityTransit;

    private String currentFilter = "ALL";
    private String currentQuery = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transactions);

        View rootView = findViewById(R.id.transactionsRoot);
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

        bindViews();
        setupFilterChips();
        setupSearch();
        setupItemAndNavClicks();
        applyFilters();
    }

    private void bindViews() {
        etSearchTransactions = findViewById(R.id.etSearchTransactions);
        chipAll = findViewById(R.id.chipAll);
        chipIncome = findViewById(R.id.chipIncome);
        chipExpense = findViewById(R.id.chipExpense);
        tvChipAll = findViewById(R.id.tvChipAll);
        tvChipIncome = findViewById(R.id.tvChipIncome);
        tvChipExpense = findViewById(R.id.tvChipExpense);

        itemFreshMarket = findViewById(R.id.itemFreshMarket);
        itemCoffeeCo = findViewById(R.id.itemCoffeeCo);
        itemMonthlySalary = findViewById(R.id.itemMonthlySalary);
        itemCityTransit = findViewById(R.id.itemCityTransit);
    }

    private void setupFilterChips() {
        if (chipAll != null) {
            chipAll.setOnClickListener(v -> {
                currentFilter = "ALL";
                updateChipStyles();
                applyFilters();
            });
        }
        if (chipIncome != null) {
            chipIncome.setOnClickListener(v -> {
                currentFilter = "INCOME";
                updateChipStyles();
                applyFilters();
            });
        }
        if (chipExpense != null) {
            chipExpense.setOnClickListener(v -> {
                currentFilter = "EXPENSE";
                updateChipStyles();
                applyFilters();
            });
        }
    }

    private void updateChipStyles() {
        setInactiveChip(chipAll, tvChipAll);
        setInactiveChip(chipIncome, tvChipIncome);
        setInactiveChip(chipExpense, tvChipExpense);

        if ("ALL".equals(currentFilter)) {
            setActiveChip(chipAll, tvChipAll);
        } else if ("INCOME".equals(currentFilter)) {
            setActiveChip(chipIncome, tvChipIncome);
        } else if ("EXPENSE".equals(currentFilter)) {
            setActiveChip(chipExpense, tvChipExpense);
        }
    }

    private void setActiveChip(MaterialCardView chip, TextView label) {
        if (chip != null) {
            chip.setCardBackgroundColor(Color.parseColor("#D1FAE5"));
            chip.setStrokeWidth(0);
        }
        if (label != null) {
            label.setTextColor(Color.parseColor("#065F46"));
        }
    }

    private void setInactiveChip(MaterialCardView chip, TextView label) {
        if (chip != null) {
            chip.setCardBackgroundColor(Color.WHITE);
            chip.setStrokeColor(Color.parseColor("#E8EFEA"));
            chip.setStrokeWidth(dpToPx(1));
        }
        if (label != null) {
            label.setTextColor(Color.parseColor("#64748B"));
        }
    }

    private void setupSearch() {
        if (etSearchTransactions != null) {
            etSearchTransactions.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    currentQuery = s != null ? s.toString().trim().toLowerCase() : "";
                    applyFilters();
                }

                @Override
                public void afterTextChanged(Editable s) {
                }
            });
        }
    }

    private void applyFilters() {
        updateRowVisibility(itemFreshMarket, "EXPENSE", "fresh market groceries");
        updateRowVisibility(itemCoffeeCo, "EXPENSE", "coffee & co food drink");
        updateRowVisibility(itemMonthlySalary, "INCOME", "monthly salary income");
        updateRowVisibility(itemCityTransit, "EXPENSE", "city transit transport");
    }

    private void updateRowVisibility(View row, String rowType, String searchableText) {
        if (row == null) return;
        boolean matchesType = "ALL".equals(currentFilter) || currentFilter.equals(rowType);
        boolean matchesQuery = currentQuery.isEmpty() || searchableText.contains(currentQuery);
        row.setVisibility(matchesType && matchesQuery ? View.VISIBLE : View.GONE);
    }

    private void setupItemAndNavClicks() {
        MaterialCardView btnAddTop = findViewById(R.id.btnAddTop);
        LinearLayout navHome = findViewById(R.id.navHome);
        LinearLayout navTransactions = findViewById(R.id.navTransactions);
        LinearLayout navStats = findViewById(R.id.navStats);
        LinearLayout navProfile = findViewById(R.id.navProfile);

        if (btnAddTop != null) {
            btnAddTop.setOnClickListener(v ->
                    startActivity(new Intent(this, AddTransactionActivity.class))
            );
        }
        if (itemFreshMarket != null) {
            itemFreshMarket.setOnClickListener(v -> showToast("Fresh Market (-$68.40)"));
        }
        if (itemCoffeeCo != null) {
            itemCoffeeCo.setOnClickListener(v -> showToast("Coffee & Co. (-$5.50)"));
        }
        if (itemMonthlySalary != null) {
            itemMonthlySalary.setOnClickListener(v -> showToast("Monthly salary (+$4,850.00)"));
        }
        if (itemCityTransit != null) {
            itemCityTransit.setOnClickListener(v -> showToast("City transit (-$25.00)"));
        }

        if (navHome != null) {
            navHome.setOnClickListener(v ->
                    startActivity(new Intent(this, HomeActivity.class))
            );
        }
        if (navTransactions != null) {
            navTransactions.setOnClickListener(v -> showToast("Already on Transactions"));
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

    private int dpToPx(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}