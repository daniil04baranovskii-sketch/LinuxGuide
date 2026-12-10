package com.jamal.linuxguide.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import com.jamal.linuxguide.MainActivity;
import com.jamal.linuxguide.R;

public class HubActivity extends BaseThemedActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hub);

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle("LinuxGuide");

        findViewById(R.id.card_commands).setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));
        findViewById(R.id.card_glossary).setOnClickListener(v ->
                startActivity(new Intent(this, GlossaryActivity.class)));
        findViewById(R.id.card_distro).setOnClickListener(v ->
                Toast.makeText(this, "Скоро будет!", Toast.LENGTH_SHORT).show());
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
                                    "• Помощник выбора дистрибутива (в разработке)\n\n" +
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
                                    "• Карточка команды открывает флаги, примеры и советы.\n\n" +
                                    "Темы и оформление — в «Настройки»."));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}