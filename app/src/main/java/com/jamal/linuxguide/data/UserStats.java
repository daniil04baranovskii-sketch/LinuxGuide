package com.jamal.linuxguide.data;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UserStats {

    private static final String PREFS = "settings";
    private static final String KEY_VIEWED = "viewed_commands";
    private static final String KEY_HISTORY = "command_history";
    private static final int HISTORY_MAX = 10;
    private static final Gson GSON = new Gson();

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static void markViewed(Context c, String name) {
        if (name == null) return;
        SharedPreferences p = prefs(c);
        Set<String> viewed = new HashSet<>(p.getStringSet(KEY_VIEWED, new HashSet<>()));
        viewed.add(name);
        List<String> history = getHistory(c);
        history.remove(name);
        history.add(0, name);
        while (history.size() > HISTORY_MAX) history.remove(history.size() - 1);
        p.edit()
                .putStringSet(KEY_VIEWED, viewed)
                .putString(KEY_HISTORY, GSON.toJson(history))
                .apply();
    }

    public static int viewedCount(Context c) {
        return prefs(c).getStringSet(KEY_VIEWED, new HashSet<>()).size();
    }

    public static List<String> getHistory(Context c) {
        String json = prefs(c).getString(KEY_HISTORY, null);
        if (json == null) return new ArrayList<>();
        Type t = new TypeToken<List<String>>() {}.getType();
        List<String> list = GSON.fromJson(json, t);
        return list != null ? list : new ArrayList<>();
    }
}