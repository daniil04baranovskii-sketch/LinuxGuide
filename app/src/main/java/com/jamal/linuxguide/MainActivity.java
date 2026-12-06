package com.jamal.linuxguide;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jamal.linuxguide.data.JsonLoader;
import com.jamal.linuxguide.model.ReferenceData;
import com.jamal.linuxguide.ui.CategoryActivity;
import com.jamal.linuxguide.ui.CategoryAdapter;
import com.jamal.linuxguide.ThemeHelper;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ThemeHelper.apply(this);
        setContentView(R.layout.activity_main);
        setContentView(R.layout.activity_main);


        ReferenceData data = JsonLoader.get(this);

        RecyclerView recycler = findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(new CategoryAdapter(data.categories, category -> {
            Intent intent = new Intent(this, CategoryActivity.class);
            intent.putExtra("category_id", category.id);
            startActivity(intent);
        }));
    }
}