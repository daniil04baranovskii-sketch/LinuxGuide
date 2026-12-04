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
        h.emoji.setText(emojiFor(c.icon));
        h.title.setText(c.title);
        int count = c.commands != null ? c.commands.size()
                : (c.package_managers != null ? c.package_managers.size() : 0);
        h.subtitle.setText(count + " команд • " + c.description);
        h.itemView.setOnClickListener(v -> listener.onClick(c));
    }

    @Override public int getItemCount() { return items.size(); }

    private String emojiFor(String icon) {
        if (icon == null) return "🐧";
        switch (icon) {
            case "folder": return "📁";
            case "text_fields": return "📝";
            case "person": return "👤";
            case "settings": return "⚙️";
            case "wifi": return "🌐";
            case "download": return "📦";
            case "info": return "ℹ️";
            case "games": return "🎮";
            default: return "🐧";
        }
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView emoji, title, subtitle;
        Holder(@NonNull View v) {
            super(v);
            emoji = v.findViewById(R.id.emoji);
            title = v.findViewById(R.id.title);
            subtitle = v.findViewById(R.id.subtitle);
        }
    }
}