package com.jamal.linuxguide.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.data.Bookmarks;
import com.jamal.linuxguide.data.JsonLoader;
import com.jamal.linuxguide.model.ReferenceData;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BookmarksActivity extends BaseThemedActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookmarks);

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle("Закладки");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        ReferenceData data = JsonLoader.get(this);
        Set<String> cmdNames = Bookmarks.commands(this);
        Set<String> termNames = Bookmarks.terms(this);

        List<ReferenceData.Command> cmds = new ArrayList<>();
        for (ReferenceData.Category c : data.categories) {
            if (c.commands != null)
                for (ReferenceData.Command cmd : c.commands)
                    if (cmdNames.contains(cmd.name)) cmds.add(cmd);
            if (c.package_managers != null)
                for (ReferenceData.PackageManager pm : c.package_managers)
                    if (pm.commands != null)
                        for (ReferenceData.Command cmd : pm.commands)
                            if (cmdNames.contains(cmd.name)) cmds.add(cmd);
        }

        List<ReferenceData.GlossaryItem> terms = new ArrayList<>();
        if (data.glossary != null)
            for (ReferenceData.GlossaryItem g : data.glossary)
                if (termNames.contains(g.term)) terms.add(g);

        findViewById(R.id.bm_empty).setVisibility(
                cmds.isEmpty() && terms.isEmpty() ? View.VISIBLE : View.GONE);
        findViewById(R.id.bm_header_commands).setVisibility(
                cmds.isEmpty() ? View.GONE : View.VISIBLE);
        findViewById(R.id.bm_header_terms).setVisibility(
                terms.isEmpty() ? View.GONE : View.VISIBLE);

        RecyclerView rvCmd = findViewById(R.id.bm_commands);
        rvCmd.setNestedScrollingEnabled(false);
        rvCmd.setLayoutManager(new LinearLayoutManager(this));
        rvCmd.setVisibility(cmds.isEmpty() ? View.GONE : View.VISIBLE);
        rvCmd.setAdapter(new CommandAdapter(cmds, cmd -> {
            Intent i = new Intent(this, CommandDetailActivity.class);
            i.putExtra("command", cmd);
            startActivity(i);
        }));

        RecyclerView rvTerm = findViewById(R.id.bm_terms);
        rvTerm.setNestedScrollingEnabled(false);
        rvTerm.setLayoutManager(new LinearLayoutManager(this));
        rvTerm.setVisibility(terms.isEmpty() ? View.GONE : View.VISIBLE);
        rvTerm.setAdapter(new GlossaryAdapter(terms));
    }

    @Override
    public boolean onSupportNavigateUp() { finish(); return true; }
}