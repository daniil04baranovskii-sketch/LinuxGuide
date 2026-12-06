package com.jamal.linuxguide;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.color.DynamicColors;
import com.jamal.linuxguide.data.JsonLoader;
import com.jamal.linuxguide.model.ReferenceData;
import com.jamal.linuxguide.ui.CategoryActivity;
import com.jamal.linuxguide.ui.CategoryAdapter;
import com.jamal.linuxguide.ui.CommandAdapter;
import com.jamal.linuxguide.ui.CommandDetailActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private String appliedTheme;
    private ReferenceData data;
    private RecyclerView recycler;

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

        data = JsonLoader.get(this);
        recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        showCategories();
    }

    private void showCategories() {
        recycler.setAdapter(new CategoryAdapter(data.categories, category -> {
            Intent intent = new Intent(this, CategoryActivity.class);
            intent.putExtra("category_id", category.id);
            startActivity(intent);
        }));
    }

    private void showCommands(List<ReferenceData.Command> matches) {
        recycler.setAdapter(new CommandAdapter(matches, cmd -> {
            Intent intent = new Intent(this, CommandDetailActivity.class);
            intent.putExtra("command", cmd);
            startActivity(intent);
        }));
    }

    private void filter(String query) {
        if (query == null || query.trim().isEmpty()) {
            showCategories();
            return;
        }
        String s = query.toLowerCase();
        List<ReferenceData.Command> matches = new ArrayList<>();
        for (ReferenceData.Category c : data.categories) {
            if (c.commands != null) {
                for (ReferenceData.Command cmd : c.commands) {
                    if (hit(cmd, s)) matches.add(cmd);
                }
            }
            if (c.package_managers != null) {
                for (ReferenceData.PackageManager pm : c.package_managers) {
                    if (pm.commands != null) {
                        for (ReferenceData.Command cmd : pm.commands) {
                            if (hit(cmd, s)) matches.add(cmd);
                        }
                    }
                }
            }
        }
        showCommands(matches);
    }

    private boolean hit(ReferenceData.Command cmd, String s) {
        return (cmd.name != null && cmd.name.toLowerCase().contains(s))
                || (cmd.short_desc != null && cmd.short_desc.toLowerCase().contains(s));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!ThemeHelper.get(this).equals(appliedTheme)) {
            recreate();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        MenuItem searchItem = menu.findItem(R.id.action_search);
        SearchView searchView = (SearchView) searchItem.getActionView();
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override public boolean onQueryTextSubmit(String q) { filter(q); return true; }
            @Override public boolean onQueryTextChange(String q) { filter(q); return true; }
        });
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