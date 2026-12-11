package com.jamal.linuxguide.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.jamal.linuxguide.MainActivity;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.data.JsonLoader;
import com.jamal.linuxguide.data.UserStats;
import com.jamal.linuxguide.model.ReferenceData;
import java.util.ArrayList;
import java.util.List;

public class HubActivity extends BaseThemedActivity {

    private final List<ReferenceData.Command> allCommands = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hub);

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle("LinuxGuide");

        ReferenceData data = JsonLoader.get(this);
        for (ReferenceData.Category c : data.categories) {
            if (c.commands != null) allCommands.addAll(c.commands);
            if (c.package_managers != null)
                for (ReferenceData.PackageManager pm : c.package_managers)
                    if (pm.commands != null) allCommands.addAll(pm.commands);
        }

        findViewById(R.id.card_commands).setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));
        findViewById(R.id.card_glossary).setOnClickListener(v ->
                startActivity(new Intent(this, GlossaryActivity.class)));
        findViewById(R.id.card_distro).setOnClickListener(v ->
                startActivity(new Intent(this, DistroHelperActivity.class)));
        findViewById(R.id.card_history).setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));
        findViewById(R.id.card_bookmarks).setOnClickListener(v ->
                startActivity(new Intent(this, BookmarksActivity.class)));

        long day = System.currentTimeMillis() / 86400000L;

        if (!allCommands.isEmpty()) {
            ReferenceData.Command dc = allCommands.get((int) (day % allCommands.size()));
            ((TextView) findViewById(R.id.day_cmd_name)).setText(dc.name);
            ((TextView) findViewById(R.id.day_cmd_desc)).setText(dc.short_desc);
            findViewById(R.id.card_day_command).setOnClickListener(v -> {
                Intent i = new Intent(this, CommandDetailActivity.class);
                i.putExtra("command", dc);
                startActivity(i);
            });
        } else {
            findViewById(R.id.card_day_command).setVisibility(View.GONE);
        }

        List<ReferenceData.GlossaryItem> glossary =
                data.glossary != null ? data.glossary : new ArrayList<>();
        if (!glossary.isEmpty()) {
            ReferenceData.GlossaryItem dt = glossary.get((int) (day % glossary.size()));
            ((TextView) findViewById(R.id.day_term_name)).setText(dt.term);
            ((TextView) findViewById(R.id.day_term_desc)).setText(dt.definition);
            findViewById(R.id.card_day_term).setOnClickListener(v ->
                    startActivity(new Intent(this, GlossaryActivity.class)));
        } else {
            findViewById(R.id.card_day_term).setVisibility(View.GONE);
        }

        updateProgress();
    }

    private void updateProgress() {
        int total = allCommands.size();
        int viewed = UserStats.viewedCount(this);
        ((TextView) findViewById(R.id.progress_text))
                .setText("Изучено " + viewed + " из " + total + " команд");
        ProgressBar pb = findViewById(R.id.progress_bar);
        pb.setMax(Math.max(total, 1));
        pb.setProgress(viewed);
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateProgress();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_hub, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        }
        if (id == R.id.action_about) {
            startActivity(new Intent(this, TextActivity.class)
                    .putExtra(TextActivity.EXTRA_TITLE, "О приложении")
                    .putExtra(TextActivity.EXTRA_BODY,
                            "LinuxGuide — карманный справочник по Linux для новичков.\n\n" +
                                    "• Справочник команд по категориям\n" +
                                    "• Словарь терминов\n" +
                                    "• Помощник выбора дистрибутива\n\n" +
                                    "Автор: Барановский Даниил, 1 курс\nВерсия 1.0 • 2026"));
            return true;
        }
        if (id == R.id.action_faq) {
            startActivity(new Intent(this, TextActivity.class)
                    .putExtra(TextActivity.EXTRA_TITLE, "FAQ")
                    .putExtra(TextActivity.EXTRA_BODY,
                            "❓ Нужен ли интернет?\nНет, все данные встроены в приложение.\n\n" +
                                    "❓ Как сменить тему?\n⋮ → Настройки.\n\n" +
                                    "❓ Как искать команду?\nРаздел «Команды» → лупа сверху."));
            return true;
        }
        if (id == R.id.action_help) {
            startActivity(new Intent(this, TextActivity.class)
                    .putExtra(TextActivity.EXTRA_TITLE, "Справка")
                    .putExtra(TextActivity.EXTRA_BODY,
                            "• «Команды» — справочник по категориям, поиск по имени и описанию.\n" +
                                    "• «Словарь» — термины с поиском.\n" +
                                    "• «Выбор дистрибутива» — квиз из 8 вопросов подберёт дистрибутив под тебя.\n" +
                                    "• Прогресс считает уникальные открытые команды.\n\n" +
                                    "Темы и оформление — в «Настройки»."));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}