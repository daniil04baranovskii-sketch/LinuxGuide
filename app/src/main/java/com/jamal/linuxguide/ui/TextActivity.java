package com.jamal.linuxguide.ui;

import android.os.Bundle;
import android.widget.TextView;
import com.jamal.linuxguide.R;

public class TextActivity extends BaseThemedActivity {

    public static final String EXTRA_TITLE = "title";
    public static final String EXTRA_BODY = "body";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text);

        setSupportActionBar(findViewById(R.id.toolbar));
        getSupportActionBar().setTitle(getIntent().getStringExtra(EXTRA_TITLE));
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        String body = getIntent().getStringExtra(EXTRA_BODY);
        ((TextView) findViewById(R.id.text_body)).setText(body != null ? body : "");
    }

    @Override public boolean onSupportNavigateUp() { finish(); return true; }
}