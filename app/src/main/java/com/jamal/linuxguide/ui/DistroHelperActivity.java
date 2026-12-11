package com.jamal.linuxguide.ui;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.color.MaterialColors;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.data.JsonLoader;
import com.jamal.linuxguide.model.ReferenceData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DistroHelperActivity extends BaseThemedActivity {

    private ReferenceData data;
    private ReferenceData.DistroQuiz quiz;
    private final Map<String, String> singleChoice = new HashMap<>();
    private final Map<String, Set<String>> multiChoice = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_distro_helper);

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle("Подбор дистрибутива");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        data = JsonLoader.get(this);
        quiz = data.distro_quiz;
        LinearLayout container = findViewById(R.id.quiz_container);

        if (quiz == null || quiz.questions == null || quiz.questions.isEmpty()) {
            Toast.makeText(this, "Данные квиза не найдены", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        TextView title = new TextView(this);
        title.setText(quiz.title);
        title.setTextSize(20);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(color(com.google.android.material.R.attr.colorPrimary));
        container.addView(title);

        if (quiz.description != null) {
            TextView desc = new TextView(this);
            desc.setText(quiz.description);
            desc.setTextSize(14);
            desc.setPadding(0, 8, 0, 8);
            desc.setTextColor(color(com.google.android.material.R.attr.colorOnSurfaceVariant));
            container.addView(desc);
        }

        int index = 0;
        for (ReferenceData.Question q : quiz.questions) {
            index++;
            TextView qText = new TextView(this);
            qText.setText(index + ". " + q.text);
            qText.setTextSize(16);
            qText.setTypeface(null, Typeface.BOLD);
            qText.setTextColor(color(com.google.android.material.R.attr.colorOnSurface));
            LinearLayout.LayoutParams qp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            qp.topMargin = 24;
            qText.setLayoutParams(qp);
            container.addView(qText);

            if ("multiple".equals(q.type)) {
                multiChoice.put(q.id, new HashSet<>());
                LinearLayout box = new LinearLayout(this);
                box.setOrientation(LinearLayout.VERTICAL);
                for (ReferenceData.Answer a : q.answers) {
                    CheckBox cb = new CheckBox(this);
                    cb.setText(a.text);
                    cb.setTextSize(14);
                    cb.setOnCheckedChangeListener((v, checked) -> {
                        Set<String> set = multiChoice.get(q.id);
                        if (checked) set.add(a.id); else set.remove(a.id);
                    });
                    box.addView(cb);
                }
                container.addView(box);
            } else {
                RadioGroup rg = new RadioGroup(this);
                rg.setOrientation(RadioGroup.VERTICAL);
                for (ReferenceData.Answer a : q.answers) {
                    RadioButton rb = new RadioButton(this);
                    rb.setText(a.text);
                    rb.setTextSize(14);
                    rb.setOnCheckedChangeListener((v, checked) -> {
                        if (checked) singleChoice.put(q.id, a.id);
                    });
                    rg.addView(rb);
                }
                container.addView(rg);
            }
        }

        Button btn = new Button(this);
        btn.setText("Подобрать дистрибутив 🐧");
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        bp.topMargin = 32;
        btn.setLayoutParams(bp);
        btn.setOnClickListener(v -> calculate());
        container.addView(btn);
    }

    private int color(int attr) {
        return MaterialColors.getColor(this, attr, 0);
    }

    private void calculate() {
        for (ReferenceData.Question q : quiz.questions) {
            if (!"multiple".equals(q.type) && !singleChoice.containsKey(q.id)) {
                Toast.makeText(this, "Ответь на вопрос: " + q.text, Toast.LENGTH_LONG).show();
                return;
            }
        }

        Map<String, Integer> scores = new HashMap<>();
        if (data.distros != null)
            for (ReferenceData.Distro d : data.distros) scores.put(d.id, 0);

        for (ReferenceData.Question q : quiz.questions) {
            Set<String> selected = new HashSet<>();
            if ("multiple".equals(q.type)) {
                Set<String> set = multiChoice.get(q.id);
                if (set != null) selected.addAll(set);
            } else if (singleChoice.containsKey(q.id)) {
                selected.add(singleChoice.get(q.id));
            }

            for (ReferenceData.Answer a : q.answers) {
                if (!selected.contains(a.id) || a.scores == null) continue;
                for (Map.Entry<String, Integer> e : a.scores.entrySet()) {
                    scores.put(e.getKey(), scores.getOrDefault(e.getKey(), 0) + e.getValue());
                }
            }
        }

        // Сортировка по баллам; List.sort устойчивый → при равенстве сохраняется порядок из JSON
        List<String> ordered = new ArrayList<>();
        if (data.distros != null)
            for (ReferenceData.Distro d : data.distros) ordered.add(d.id);
        ordered.sort((a, b) -> scores.get(b) - scores.get(a));

        Intent intent = new Intent(this, DistroResultActivity.class);
        intent.putStringArrayListExtra("top_ids",
                new ArrayList<>(ordered.subList(0, Math.min(3, ordered.size()))));
        startActivity(intent);
    }

    @Override
    public boolean onSupportNavigateUp() { finish(); return true; }
}