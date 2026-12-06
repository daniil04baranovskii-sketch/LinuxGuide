package com.jamal.linuxguide;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jamal.linuxguide.data.JsonLoader;
import com.jamal.linuxguide.model.ReferenceData;
import com.jamal.linuxguide.ui.CategoryActivity;
import com.jamal.linuxguide.ui.CategoryAdapter;
import com.google.android.material.color.DynamicColors;

public class MainActivity extends AppCompatActivity {

    private String appliedTheme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ThemeHelper.apply(this);
        appliedTheme = ThemeHelper.get(this);
        if (!"terminal".equals(appliedTheme)) {
            DynamicColors.applyToActivityIfAvailable(this);
        }
        setContentView(R.layout.activity_main);

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle("LinuxGuide");

        ReferenceData data = JsonLoader.get(this);
        RecyclerView recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(new CategoryAdapter(data.categories, category -> {
            Intent intent = new Intent(this, CategoryActivity.class);
            intent.putExtra("category_id", category.id);
            startActivity(intent);
        }));
    }

    // ФИКС БАГА: вернулись из категории с новой темой → пересоздать главный экран
    @Override
    protected void onResume() {
        super.onResume();
        if (!ThemeHelper.get(this).equals(appliedTheme)) {
            recreate();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_theme, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.theme_light)    { ThemeHelper.save(this, "light");    recreate(); return true; }
        if (id == R.id.theme_dark)     { ThemeHelper.save(this, "dark");     recreate(); return true; }
        if (id == R.id.theme_terminal) { ThemeHelper.save(this, "terminal"); recreate(); return true; }
        return super.onOptionsItemSelected(item);
    }
}