package com.example.moneytrack;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.switchmaterial.SwitchMaterial;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvUserName;
    private TextView tvCurrencyValue;
    private SwitchMaterial switchNotifications;

    private final String[] currencies = {"USD - $", "EUR - €", "GBP - £", "IQD - د.ع"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        View rootView = findViewById(R.id.profileRoot);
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

        tvUserName = findViewById(R.id.tvUserName);
        tvCurrencyValue = findViewById(R.id.tvCurrencyValue);
        switchNotifications = findViewById(R.id.switchNotifications);

        if (tvUserName != null) {
            tvUserName.setText("Alex Morgan");
        }

        setupPreferences();
        setupBottomNav();
    }

    private void setupPreferences() {
        LinearLayout rowCurrency = findViewById(R.id.rowCurrency);
        if (rowCurrency != null) {
            rowCurrency.setOnClickListener(v -> showCurrencyDialog());
        }

        if (switchNotifications != null) {
            updateSwitchTrackColor(switchNotifications.isChecked());
            switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
                updateSwitchTrackColor(isChecked);
                Toast.makeText(
                        this,
                        isChecked ? "Notifications enabled" : "Notifications disabled",
                        Toast.LENGTH_SHORT
                ).show();
            });
        }
    }

    private void updateSwitchTrackColor(boolean isChecked) {
        if (switchNotifications != null) {
            int trackColor = isChecked ? Color.parseColor("#10B981") : Color.parseColor("#CBD5E1");
            switchNotifications.setTrackTintList(ColorStateList.valueOf(trackColor));
        }
    }

    private void showCurrencyDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Select Currency")
                .setItems(currencies, (dialog, which) -> {
                    String chosen = currencies[which];
                    if (tvCurrencyValue != null) {
                        tvCurrencyValue.setText(chosen);
                    }
                    Toast.makeText(this, "Currency: " + chosen, Toast.LENGTH_SHORT).show();
                })
                .show();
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