package com.example.moneytrack;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView tvBalanceAmount;
    private ProgressBar pbBudgetBar;
    private MaterialButton btnGetStarted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(
                        systemBars.left + dpToPx(24),
                        systemBars.top + dpToPx(24),
                        systemBars.right + dpToPx(24),
                        systemBars.bottom + dpToPx(24)
                );
                return insets;
            });
        }

        tvBalanceAmount = findViewById(R.id.tvBalanceAmount);
        pbBudgetBar = findViewById(R.id.pbBudgetBar);
        btnGetStarted = findViewById(R.id.btnGetStarted);

        setBalanceOverview(12450.80, 72);

        if (btnGetStarted != null) {
            btnGetStarted.setOnClickListener(v ->
                    Toast.makeText(this, "Get Started clicked", Toast.LENGTH_SHORT).show()
            );
        }
    }

    private void setBalanceOverview(double amount, int progress) {
        if (tvBalanceAmount != null) {
            NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.US);
            tvBalanceAmount.setText(currencyFormat.format(amount));
        }
        if (pbBudgetBar != null) {
            pbBudgetBar.setProgress(progress);
        }
    }

    private int dpToPx(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}