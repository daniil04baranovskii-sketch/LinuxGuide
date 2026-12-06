package com.jamal.linuxguide.ui;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.color.DynamicColors;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.ThemeHelper;
import com.jamal.linuxguide.model.ReferenceData;

public class CommandDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ThemeHelper.apply(this);
        if (!"terminal".equals(ThemeHelper.get(this))) {
            DynamicColors.applyToActivityIfAvailable(this);
        }
        setContentView(R.layout.activity_command_detail);

        ReferenceData.Command cmd =
                (ReferenceData.Command) getIntent().getSerializableExtra("command");
        if (cmd == null) { finish(); return; }

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle(cmd.name);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ((TextView) findViewById(R.id.cmd_name)).setText(cmd.name);

        TextView badge = findViewById(R.id.cmd_badge);
        if (cmd.difficulty == null) {
            badge.setVisibility(View.GONE);
        } else {
            badge.setText(cmd.difficulty);
            badge.setBackgroundColor(colorFor(cmd.difficulty));
        }

        TextView fullDesc = findViewById(R.id.cmd_full_desc);
        fullDesc.setText(cmd.full_desc != null ? cmd.full_desc : cmd.short_desc);

        ((TextView) findViewById(R.id.cmd_syntax)).setText(cmd.syntax);

        if (cmd.flags != null && !cmd.flags.isEmpty()) {
            findViewById(R.id.flags_title).setVisibility(View.VISIBLE);
            LinearLayout container = findViewById(R.id.flags_container);
            container.setVisibility(View.VISIBLE);
            for (ReferenceData.Flag f : cmd.flags) {
                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setPadding(0, dp(3), 0, dp(3));
                TextView tf = new TextView(this);
                tf.setText(f.flag);
                tf.setTypeface(Typeface.MONOSPACE);
                tf.setTextSize(13);
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                lp.setMargins(0, 0, dp(8), 0);
                row.addView(tf, lp);
                TextView td = new TextView(this);
                td.setText(f.desc);
                td.setTextSize(13);
                row.addView(td, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
                container.addView(row);
            }
        }

        if (cmd.examples != null && !cmd.examples.isEmpty()) {
            findViewById(R.id.examples_title).setVisibility(View.VISIBLE);
            LinearLayout container = findViewById(R.id.examples_container);
            container.setVisibility(View.VISIBLE);
            for (ReferenceData.Example e : cmd.examples) {
                LinearLayout block = new LinearLayout(this);
                block.setOrientation(LinearLayout.VERTICAL);
                block.setPadding(0, dp(4), 0, dp(4));
                TextView tc = new TextView(this);
                tc.setText(e.cmd);
                tc.setTypeface(Typeface.MONOSPACE);
                tc.setTextSize(13);
                tc.setBackgroundResource(R.drawable.bg_terminal);
                tc.setTextColor(0xFF00E676);
                tc.setPadding(dp(8), dp(6), dp(8), dp(6));
                block.addView(tc);
                if (e.desc != null) {
                    TextView td = new TextView(this);
                    td.setText(e.desc);
                    td.setTextSize(12);
                    td.setPadding(dp(8), dp(2), 0, 0);
                    block.addView(td);
                }
                container.addView(block);
            }
        }

        TextView tip = findViewById(R.id.tip_view);
        if (cmd.tip != null) {
            tip.setVisibility(View.VISIBLE);
            tip.setText("💡 " + cmd.tip);
        }
        TextView warn = findViewById(R.id.warning_view);
        if (cmd.warning != null) {
            warn.setVisibility(View.VISIBLE);
            warn.setText("⚠️ " + cmd.warning);
        }
    }

    private int colorFor(String d) {
        switch (d) {
            case "basic":        return 0xFF4CAF50;
            case "intermediate": return 0xFFFF9800;
            default:             return 0xFFF44336;
        }
    }

    private int dp(int v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}