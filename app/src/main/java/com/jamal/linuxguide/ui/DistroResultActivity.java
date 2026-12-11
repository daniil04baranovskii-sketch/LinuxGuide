package com.jamal.linuxguide.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.data.JsonLoader;
import com.jamal.linuxguide.model.ReferenceData;
import java.util.List;

public class DistroResultActivity extends BaseThemedActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_distro_result);

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle("Твой дистрибутив");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        List<String> top = getIntent().getStringArrayListExtra("top_ids");
        ReferenceData data = JsonLoader.get(this);
        if (top == null || top.isEmpty() || data.distros == null) { finish(); return; }

        ReferenceData.Distro winner = null;
        for (ReferenceData.Distro d : data.distros)
            if (d.id.equals(top.get(0))) { winner = d; break; }
        if (winner == null) { finish(); return; }

        ((TextView) findViewById(R.id.res_name)).setText(winner.name);
        ((TextView) findViewById(R.id.res_meta)).setText(
                "База: " + winner.base + "  •  Пакеты: " + winner.package_manager +
                        "  •  Уровень: " + diffLabel(winner.difficulty));
        ((TextView) findViewById(R.id.res_recommendation)).setText(winner.recommendation);

        fillList(R.id.pros_container, winner.pros, "✅ ");
        fillList(R.id.cons_container, winner.cons, "⚠️ ");
        fillList(R.id.bestfor_container, winner.best_for, "🎯 ");

        TextView alt = findViewById(R.id.res_alternates);
        if (top.size() > 1) {
            StringBuilder sb = new StringBuilder("Также подойдут: ");
            for (int i = 1; i < top.size(); i++) {
                for (ReferenceData.Distro d : data.distros) {
                    if (d.id.equals(top.get(i))) {
                        if (i > 1) sb.append(", ");
                        sb.append(d.name);
                    }
                }
            }
            alt.setText(sb.toString());
        } else {
            alt.setVisibility(View.GONE);
        }
    }

    private void fillList(int viewId, List<String> items, String prefix) {
        LinearLayout container = findViewById(viewId);
        if (items == null || items.isEmpty()) {
            container.setVisibility(View.GONE);
            return;
        }
        for (String s : items) {
            TextView tv = new TextView(this);
            tv.setText(prefix + s);
            tv.setTextSize(14);
            tv.setPadding(0, 6, 0, 6);
            container.addView(tv);
        }
    }

    private String diffLabel(String d) {
        if (d == null) return "";
        switch (d) {
            case "beginner": return "новичок";
            case "intermediate": return "средний";
            case "advanced": return "продвинутый";
            default: return d;
        }
    }

    @Override
    public boolean onSupportNavigateUp() { finish(); return true; }
}