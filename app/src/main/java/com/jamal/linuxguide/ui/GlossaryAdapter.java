package com.jamal.linuxguide.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.jamal.linuxguide.R;
import com.jamal.linuxguide.data.Bookmarks;
import com.jamal.linuxguide.model.ReferenceData;
import java.util.ArrayList;
import java.util.List;

public class GlossaryAdapter extends RecyclerView.Adapter<GlossaryAdapter.Holder> {

    private List<ReferenceData.GlossaryItem> items;

    public GlossaryAdapter(List<ReferenceData.GlossaryItem> items) {
        this.items = new ArrayList<>(items);
    }

    public void updateItems(List<ReferenceData.GlossaryItem> newItems) {
        this.items = new ArrayList<>(newItems);
        notifyDataSetChanged();
    }

    @NonNull @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_glossary, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        ReferenceData.GlossaryItem item = items.get(position);
        h.term.setText(item.term);
        h.def.setText(item.definition);

        if (item.related != null && !item.related.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (String r : item.related) sb.append("#").append(r).append("  ");
            h.tags.setVisibility(View.VISIBLE);
            h.tags.setText(sb.toString().trim());
        } else {
            h.tags.setVisibility(View.GONE);
        }

        boolean bm = Bookmarks.isTermBookmarked(h.itemView.getContext(), item.term);
        h.star.setImageResource(bm
                ? android.R.drawable.btn_star_big_on
                : android.R.drawable.btn_star_big_off);
        h.star.setOnClickListener(v -> {
            Bookmarks.toggleTerm(h.itemView.getContext(), item.term);
            boolean now = Bookmarks.isTermBookmarked(h.itemView.getContext(), item.term);
            h.star.setImageResource(now
                    ? android.R.drawable.btn_star_big_on
                    : android.R.drawable.btn_star_big_off);
        });
    }

    @Override public int getItemCount() { return items.size(); }

    static class Holder extends RecyclerView.ViewHolder {
        TextView term, def, tags;
        ImageButton star;
        Holder(@NonNull View v) {
            super(v);
            term = v.findViewById(R.id.g_term);
            def = v.findViewById(R.id.g_def);
            tags = v.findViewById(R.id.g_tags);
            star = v.findViewById(R.id.g_star);
        }
    }
}