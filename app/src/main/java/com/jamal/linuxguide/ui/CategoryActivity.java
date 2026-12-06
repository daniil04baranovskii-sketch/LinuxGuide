package com.jamal.linuxguide.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.data.JsonLoader;
import com.jamal.linuxguide.model.ReferenceData;
import java.util.ArrayList;
import java.util.List;

public class CategoryActivity extends BaseThemedActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        String id = getIntent().getStringExtra("category_id");
        ReferenceData data = JsonLoader.get(this);
        ReferenceData.Category cat = null;
        for (ReferenceData.Category c : data.categories) {
            if (c.id.equals(id)) { cat = c; break; }
        }
        if (cat == null) { finish(); return; }

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle(cat.title);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        List<ReferenceData.Command> commands = cat.commands;
        if (commands == null) {
            commands = new ArrayList<>();
            if (cat.package_managers != null) {
                for (ReferenceData.PackageManager pm : cat.package_managers) {
                    if (pm.commands != null) commands.addAll(pm.commands);
                }
            }
        }

        RecyclerView rv = findViewById(R.id.cat_recycler);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new CommandAdapter(commands, cmd -> {
            Intent intent = new Intent(this, CommandDetailActivity.class);
            intent.putExtra("command", cmd);
            startActivity(intent);
        }));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_theme, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}