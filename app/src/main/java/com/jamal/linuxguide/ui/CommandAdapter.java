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

public class CommandAdapter extends RecyclerView.Adapter<CommandAdapter.Holder> {

    public interface OnClick { void onClick(ReferenceData.Command command); }

    private final List<ReferenceData.Command> items;
    private final OnClick listener;

    public CommandAdapter(List<ReferenceData.Command> items, OnClick listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_command, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        ReferenceData.Command c = items.get(position);
        h.name.setText(c.name);
        h.desc.setText(c.short_desc);
        h.syntax.setText(c.syntax);

        if (c.difficulty == null) {
            h.badge.setVisibility(View.GONE);
        } else {
            h.badge.setVisibility(View.VISIBLE);
            h.badge.setText(c.difficulty);
            int color;
            switch (c.difficulty) {
                case "basic":        color = 0xFF4CAF50; break;
                case "intermediate": color = 0xFFFF9800; break;
                default:             color = 0xFFF44336; break;
            }
            h.badge.setBackgroundColor(color);
        }

        h.itemView.setOnClickListener(v -> listener.onClick(c));
    }

    @Override public int getItemCount() { return items.size(); }

    static class Holder extends RecyclerView.ViewHolder {
        TextView name, desc, syntax, badge;
        Holder(@NonNull View v) {
            super(v);
            name = v.findViewById(R.id.cmd_name);
            desc = v.findViewById(R.id.cmd_desc);
            syntax = v.findViewById(R.id.cmd_syntax);
            badge = v.findViewById(R.id.cmd_badge);
        }
    }
}