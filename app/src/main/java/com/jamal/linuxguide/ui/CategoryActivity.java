package com.jamal.linuxguide.ui;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.data.JsonLoader;
import com.jamal.linuxguide.model.ReferenceData;
import java.util.ArrayList;
import java.util.List;

public class CategoryActivity extends AppCompatActivity {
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

        // тулбар: заголовок категории + стрелка назад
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
        rv.setAdapter(new CommandAdapter(commands, cmd ->
                Toast.makeText(this, cmd.name, Toast.LENGTH_SHORT).show()));
    }

    // клик по стрелке "назад" в тулбаре
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}