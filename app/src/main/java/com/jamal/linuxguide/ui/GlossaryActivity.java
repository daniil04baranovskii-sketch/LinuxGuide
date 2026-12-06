package com.jamal.linuxguide.ui;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.color.DynamicColors;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.ThemeHelper;
import com.jamal.linuxguide.data.JsonLoader;
import com.jamal.linuxguide.model.ReferenceData;
import java.util.ArrayList;
import java.util.List;

public class GlossaryActivity extends BaseThemedActivity {

    private GlossaryAdapter adapter;
    private List<ReferenceData.GlossaryItem> allItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_glossary);

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle("Словарик");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ReferenceData data = JsonLoader.get(this);
        allItems = data.glossary != null ? data.glossary : new ArrayList<>();

        RecyclerView rv = findViewById(R.id.glossary_recycler);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new GlossaryAdapter(allItems);
        rv.setAdapter(adapter);
    }

    private void filter(String query) {
        if (query == null || query.trim().isEmpty()) {
            adapter.updateItems(allItems);
            return;
        }
        String s = query.toLowerCase();
        List<ReferenceData.GlossaryItem> filtered = new ArrayList<>();
        for (ReferenceData.GlossaryItem item : allItems) {
            if ((item.term != null && item.term.toLowerCase().contains(s))
                    || (item.definition != null && item.definition.toLowerCase().contains(s))) {
                filtered.add(item);
            }
        }
        adapter.updateItems(filtered);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_glossary, menu);
        MenuItem searchItem = menu.findItem(R.id.action_search);
        SearchView searchView = (SearchView) searchItem.getActionView();
        searchView.setQueryHint("Поиск термина...");
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override public boolean onQueryTextSubmit(String q) { filter(q); return true; }
            @Override public boolean onQueryTextChange(String q) { filter(q); return true; }
        });
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}