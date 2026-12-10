package com.jamal.linuxguide.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.data.JsonLoader;
import com.jamal.linuxguide.data.UserStats;
import com.jamal.linuxguide.model.ReferenceData;
import java.util.ArrayList;
import java.util.List;

public class HistoryActivity extends BaseThemedActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle("История просмотра");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ReferenceData data = JsonLoader.get(this);
        List<ReferenceData.Command> all = new ArrayList<>();
        for (ReferenceData.Category c : data.categories) {
            if (c.commands != null) all.addAll(c.commands);
            if (c.package_managers != null)
                for (ReferenceData.PackageManager pm : c.package_managers)
                    if (pm.commands != null) all.addAll(pm.commands);
        }

        List<ReferenceData.Command> shown = new ArrayList<>();
        for (String name : UserStats.getHistory(this))
            for (ReferenceData.Command c : all)
                if (c.name != null && c.name.equals(name)) { shown.add(c); break; }

        if (shown.isEmpty())
            Toast.makeText(this, "История пуста — открой любую команду", Toast.LENGTH_SHORT).show();

        RecyclerView rv = findViewById(R.id.cat_recycler);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new CommandAdapter(shown, cmd -> {
            Intent i = new Intent(this, CommandDetailActivity.class);
            i.putExtra("command", cmd);
            startActivity(i);
        }));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}