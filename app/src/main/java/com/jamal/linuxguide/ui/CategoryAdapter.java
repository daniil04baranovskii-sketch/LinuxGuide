package com.jamal.linuxguide.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.model.ReferenceData;
import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.Holder> {

    public interface OnClick { void onClick(ReferenceData.Category category); }

    private final List<ReferenceData.Category> items;
    private final OnClick listener;

    public CategoryAdapter(List<ReferenceData.Category> items, OnClick listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_category, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        ReferenceData.Category c = items.get(position);
        h.icon.setText(emoji(c.icon, c.title));
        h.title.setText(c.title);

        int count = 0;
        if (c.commands != null) {
            count = c.commands.size();
        } else if (c.package_managers != null) {
            for (ReferenceData.PackageManager pm : c.package_managers) {
                if (pm.commands != null) count += pm.commands.size();
            }
        }
        h.desc.setText(count + " команд • " + c.description);

        h.itemView.setOnClickListener(v -> listener.onClick(c));
    }

    @Override public int getItemCount() { return items.size(); }

    private static String emoji(String name, String title) {
        if (name != null) {
            switch (name) {
                case "folder":
                    return "📁";
                case "text_fields":
                    return "📝";
                case "person":
                    return "👤";
                case "settings":
                    return "⚙️";
                case "wifi":
                case "lan":
                case "network":
                    return "🌐";
            }
        }
        String t = title == null ? "" : title.toLowerCase();
        if (t.contains("пакет")) return "📦";
        if (t.contains("информа")) return "ℹ️";
        if (t.contains("игр") || t.contains("прикол")) return "🎮";
        if (t.contains("сет")) return "🌐";
        if (t.contains("файл")) return "📁";
        if (t.contains("текст")) return "📝";
        if (t.contains("пользовател") || t.contains("прав")) return "👤";
        if (t.contains("процесс") || t.contains("систем")) return "⚙️";
        return "🐧";
    }
    static class Holder extends RecyclerView.ViewHolder {
        TextView icon, title, desc;
        Holder(@NonNull View v) {
            super(v);
            icon = v.findViewById(R.id.cat_icon);
            title = v.findViewById(R.id.cat_title);
            desc = v.findViewById(R.id.cat_desc);
        }
    }
}