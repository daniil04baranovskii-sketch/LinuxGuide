
package com.jamal.linuxguide.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_glossary);

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle("Словарик");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ReferenceData data = JsonLoader.get(this);
        List<ReferenceData.GlossaryItem> glossary = data.glossary;
        if (glossary == null) glossary = new ArrayList<>();

        RecyclerView rv = findViewById(R.id.glossary_recycler);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new GlossaryAdapter(glossary));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}