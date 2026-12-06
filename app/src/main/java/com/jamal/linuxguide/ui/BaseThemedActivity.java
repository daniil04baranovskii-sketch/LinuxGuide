package com.jamal.linuxguide.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.color.DynamicColors;
import com.jamal.linuxguide.ThemeHelper;

public abstract class BaseThemedActivity extends AppCompatActivity {

    private String appliedTheme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ThemeHelper.apply(this);
        appliedTheme = ThemeHelper.get(this);
        if (!"terminal".equals(appliedTheme)) {
            DynamicColors.applyToActivityIfAvailable(this);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!ThemeHelper.get(this).equals(appliedTheme)) {
            recreate();
        }
    }
}