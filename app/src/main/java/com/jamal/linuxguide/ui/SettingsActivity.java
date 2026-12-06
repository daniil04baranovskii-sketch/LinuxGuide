package com.jamal.linuxguide.ui;

import android.os.Bundle;
import android.widget.RadioGroup;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.ThemeHelper;

public class SettingsActivity extends BaseThemedActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle("Настройки");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        RadioGroup rg = findViewById(R.id.theme_group);
        String t = ThemeHelper.get(this);
        if (t.equals("dark")) rg.check(R.id.rb_dark);
        else if (t.equals("terminal")) rg.check(R.id.rb_terminal);
        else rg.check(R.id.rb_light);

        rg.setOnCheckedChangeListener((group, checkedId) -> {
            String v = checkedId == R.id.rb_dark ? "dark"
                    : checkedId == R.id.rb_terminal ? "terminal" : "light";
            if (v.equals(ThemeHelper.get(this))) return;  // защита от цикла recreate
            ThemeHelper.save(this, v);
            recreate();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}