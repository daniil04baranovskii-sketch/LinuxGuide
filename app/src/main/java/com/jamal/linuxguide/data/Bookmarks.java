package com.jamal.linuxguide.data;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;

public class Bookmarks {

    private static final String PREFS = "settings";
    private static final String KEY_COMMANDS = "bookmarked_commands";
    private static final String KEY_TERMS = "bookmarked_terms";

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static Set<String> commands(Context c) {
        return new HashSet<>(prefs(c).getStringSet(KEY_COMMANDS, new HashSet<>()));
    }

    public static Set<String> terms(Context c) {
        return new HashSet<>(prefs(c).getStringSet(KEY_TERMS, new HashSet<>()));
    }

    public static boolean isCommandBookmarked(Context c, String name) {
        return commands(c).contains(name);
    }

    public static boolean isTermBookmarked(Context c, String term) {
        return terms(c).contains(term);
    }

    public static void toggleCommand(Context c, String name) {
        Set<String> set = commands(c);
        if (!set.remove(name)) set.add(name);
        prefs(c).edit().putStringSet(KEY_COMMANDS, set).apply();
    }

    public static void toggleTerm(Context c, String term) {
        Set<String> set = terms(c);
        if (!set.remove(term)) set.add(term);
        prefs(c).edit().putStringSet(KEY_TERMS, set).apply();
    }
}