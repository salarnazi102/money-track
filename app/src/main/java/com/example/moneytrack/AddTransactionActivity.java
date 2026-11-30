package com.example.moneytrack;

import android.app.DatePickerDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddTransactionActivity extends AppCompatActivity {

    private MaterialCardView tabExpense;
    private MaterialCardView tabIncome;
    private TextView tvTabExpense;
    private TextView tvTabIncome;

    private EditText etAmount;
    private EditText etNote;
    private TextView tvSelectedDate;
    private MaterialCardView cardDatePicker;
    private MaterialButton btnSaveTransaction;
    private MaterialCardView btnBack;

    private MaterialCardView catFood;
    private MaterialCardView catShopping;
    private MaterialCardView catTransport;
    private MaterialCardView catHousing;
    private MaterialCardView catHealth;
    private MaterialCardView catOther;

    private String selectedType = "Expense";
    private String selectedCategory = "shoping";
    private final Calendar calendar = Calendar.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        View rootView = findViewById(R.id.addTxRoot);
        if (rootView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(
                        systemBars.left + dpToPx(20),
                        systemBars.top + dpToPx(18),
                        systemBars.right + dpToPx(20),
                        systemBars.bottom + dpToPx(20)
                );
                return insets;
            });
        }

        bindViews();
        setupTypeTabs();
        setupCategories();
        setupDatePicker();
        setupActions();
    }

    private void bindViews() {
        btnBack = findViewById(R.id.btnBack);
        tabExpense = findViewById(R.id.tabExpense);
        tabIncome = findViewById(R.id.tabIncome);
        tvTabExpense = findViewById(R.id.tvTabExpense);
        tvTabIncome = findViewById(R.id.tvTabIncome);

        etAmount = findViewById(R.id.etAmount);
        etNote = findViewById(R.id.etNote);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        cardDatePicker = findViewById(R.id.cardDatePicker);
        btnSaveTransaction = findViewById(R.id.btnSaveTransaction);

        catFood = findViewById(R.id.catFood);
        catShopping = findViewById(R.id.catShopping);
        catTransport = findViewById(R.id.catTransport);
        catHousing = findViewById(R.id.catHousing);
        catHealth = findViewById(R.id.catHealth);
        catOther = findViewById(R.id.catOther);
    }

    private void setupTypeTabs() {
        if (tabExpense != null) {
            tabExpense.setOnClickListener(v -> {
                selectedType = "Expense";
                tabExpense.setCardBackgroundColor(Color.WHITE);
                tabExpense.setCardElevation(dpToPx(2));
                tvTabExpense.setTextColor(Color.parseColor("#0F172A"));

                if (tabIncome != null) {
                    tabIncome.setCardBackgroundColor(Color.TRANSPARENT);
                    tabIncome.setCardElevation(0);
                }
                if (tvTabIncome != null) {
                    tvTabIncome.setTextColor(Color.parseColor("#64748B"));
                }
            });
        }

        if (tabIncome != null) {
            tabIncome.setOnClickListener(v -> {
                selectedType = "Income";
                tabIncome.setCardBackgroundColor(Color.WHITE);
                tabIncome.setCardElevation(dpToPx(2));
                tvTabIncome.setTextColor(Color.parseColor("#0F172A"));

                if (tabExpense != null) {
                    tabExpense.setCardBackgroundColor(Color.TRANSPARENT);
                    tabExpense.setCardElevation(0);
                }
                if (tvTabExpense != null) {
                    tvTabExpense.setTextColor(Color.parseColor("#64748B"));
                }
            });
        }
    }

    private void setupCategories() {
        selectCategory(catShopping, "shoping");

        if (catFood != null) catFood.setOnClickListener(v -> selectCategory(catFood, "Food"));
        if (catShopping != null) catShopping.setOnClickListener(v -> selectCategory(catShopping, "shoping"));
        if (catTransport != null) catTransport.setOnClickListener(v -> selectCategory(catTransport, "Transport"));
        if (catHousing != null) catHousing.setOnClickListener(v -> selectCategory(catHousing, "Housing"));
        if (catHealth != null) catHealth.setOnClickListener(v -> selectCategory(catHealth, "Health"));
        if (catOther != null) catOther.setOnClickListener(v -> selectCategory(catOther, "Other"));
    }

    private void selectCategory(MaterialCardView activeCard, String categoryName) {
        selectedCategory = categoryName;
        MaterialCardView[] allCards = {catFood, catShopping, catTransport, catHousing, catHealth, catOther};

        for (MaterialCardView card : allCards) {
            if (card != null) {
                card.setCardBackgroundColor(Color.WHITE);
                card.setStrokeColor(Color.parseColor("#E8EFEA"));
                card.setStrokeWidth(dpToPx(1));
            }
        }

        if (activeCard != null) {
            activeCard.setCardBackgroundColor(Color.parseColor("#D1FAE5"));
            activeCard.setStrokeColor(Color.parseColor("#10B981"));
            activeCard.setStrokeWidth(dpToPx(2));
        }
    }

    private void setupDatePicker() {
        if (cardDatePicker != null) {
            cardDatePicker.setOnClickListener(v -> {
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int day = calendar.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog dialog = new DatePickerDialog(
                        this,
                        (view, y, m, d) -> {
                            calendar.set(y, m, d);
                            SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.US);
                            if (tvSelectedDate != null) {
                                tvSelectedDate.setText(sdf.format(calendar.getTime()));
                            }
                        },
                        year, month, day
                );
                dialog.show();
            });
        }
    }

    private void setupActions() {
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        if (btnSaveTransaction != null) {
            btnSaveTransaction.setOnClickListener(v -> {
                String rawAmount = etAmount != null ? etAmount.getText().toString().replace("$", "").trim() : "";
                String note = etNote != null ? etNote.getText().toString().trim() : "";
                String dateText = tvSelectedDate != null ? tvSelectedDate.getText().toString() : "";

                if (rawAmount.isEmpty()) {
                    Toast.makeText(this, "Please enter an amount", Toast.LENGTH_SHORT).show();
                    return;
                }

                String summary = selectedType + " • $" + rawAmount + " • " + selectedCategory
                        + (note.isEmpty() ? "" : " (" + note + ")") + " on " + dateText;
                Toast.makeText(this, summary, Toast.LENGTH_LONG).show();
            });
        }
    }

    private int dpToPx(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}