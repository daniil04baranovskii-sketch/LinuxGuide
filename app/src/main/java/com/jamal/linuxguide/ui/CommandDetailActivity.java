package com.jamal.linuxguide.ui;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.color.MaterialColors;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.data.UserStats;
import com.jamal.linuxguide.model.ReferenceData;

public class CommandDetailActivity extends BaseThemedActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_command_detail);

        ReferenceData.Command cmd =
                (ReferenceData.Command) getIntent().getSerializableExtra("command");
        if (cmd == null) { finish(); return; }

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle(cmd.name);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        UserStats.markViewed(this, cmd.name);

        ((TextView) findViewById(R.id.cmd_name)).setText(cmd.name);

        TextView badge = findViewById(R.id.cmd_badge);
        badge.setText(diffLabel(cmd.difficulty));
        badge.setBackgroundColor(badgeColor(cmd.difficulty));

        TextView fullDesc = findViewById(R.id.cmd_full_desc);
        fullDesc.setText(cmd.full_desc != null ? cmd.full_desc : cmd.short_desc);

        ((TextView) findViewById(R.id.cmd_syntax)).setText(cmd.syntax);

        int accent = MaterialColors.getColor(findViewById(R.id.cmd_name),
                com.google.android.material.R.attr.colorPrimary);
        int muted = MaterialColors.getColor(findViewById(R.id.cmd_name),
                com.google.android.material.R.attr.colorOnSurfaceVariant);

        LinearLayout flagsContainer = findViewById(R.id.flags_container);
        TextView flagsTitle = findViewById(R.id.flags_title);
        if (cmd.flags == null || cmd.flags.isEmpty()) {
            flagsTitle.setVisibility(View.GONE);
            flagsContainer.setVisibility(View.GONE);
        } else {
            for (ReferenceData.Flag f : cmd.flags) {
                TextView tvFlag = new TextView(this);
                tvFlag.setText(f.flag);
                tvFlag.setTypeface(Typeface.MONOSPACE);
                tvFlag.setTextSize(14);
                tvFlag.setTextColor(accent);
                tvFlag.setPadding(0, 12, 0, 2);
                flagsContainer.addView(tvFlag);

                TextView tvDesc = new TextView(this);
                tvDesc.setText(f.desc);
                tvDesc.setTextSize(13);
                tvDesc.setTextColor(muted);
                tvDesc.setPadding(0, 0, 0, 8);
                flagsContainer.addView(tvDesc);
            }
        }

        LinearLayout examplesContainer = findViewById(R.id.examples_container);
        TextView examplesTitle = findViewById(R.id.examples_title);
        if (cmd.examples == null || cmd.examples.isEmpty()) {
            examplesTitle.setVisibility(View.GONE);
            examplesContainer.setVisibility(View.GONE);
        } else {
            for (ReferenceData.Example e : cmd.examples) {
                TextView tvCmd = new TextView(this);
                tvCmd.setText(e.cmd);
                tvCmd.setTypeface(Typeface.MONOSPACE);
                tvCmd.setTextSize(14);
                tvCmd.setBackgroundResource(R.drawable.bg_terminal);
                tvCmd.setTextColor(Color.parseColor("#00E676"));
                tvCmd.setPadding(24, 20, 24, 20);
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);
                lp.topMargin = 12;
                tvCmd.setLayoutParams(lp);
                examplesContainer.addView(tvCmd);

                TextView tvDesc = new TextView(this);
                tvDesc.setText(e.desc);
                tvDesc.setTextSize(13);
                tvDesc.setTextColor(muted);
                tvDesc.setPadding(0, 6, 0, 8);
                examplesContainer.addView(tvDesc);
            }
        }

        TextView tip = findViewById(R.id.tip_view);
        if (cmd.tip == null || cmd.tip.isEmpty()) tip.setVisibility(View.GONE);
        else tip.setText("💡 " + cmd.tip);

        TextView warning = findViewById(R.id.warning_view);
        if (cmd.warning == null || cmd.warning.isEmpty()) warning.setVisibility(View.GONE);
        else warning.setText("⚠️ " + cmd.warning);
    }

    private String diffLabel(String d) {
        if (d == null) return "";
        switch (d) {
            case "basic": return "Базовый";
            case "intermediate": return "Средний";
            case "advanced": return "Продвинутый";
            default: return d;
        }
    }

    private int badgeColor(String d) {
        if ("basic".equals(d)) return Color.parseColor("#4CAF50");
        if ("intermediate".equals(d)) return Color.parseColor("#FF9800");
        if ("advanced".equals(d)) return Color.parseColor("#F44336");
        return Color.GRAY;
    }

    @Override
    public boolean onSupportNavigateUp() { finish(); return true; }
}