package com.jamal.linuxguide;

import android.app.Activity;
import android.content.Context;

public class ThemeHelper {
    private static final String PREFS = "settings";
    private static final String KEY = "theme";

    public static String get(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, "light");
    }

    public static void save(Context c, String value) {
        c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY, value).apply();
    }

    public static void apply(Activity a) {
        String t = get(a);
        int style;
        switch (t) {
            case "dark":     style = R.style.Theme_LinuxGuide_Dark; break;
            case "terminal": style = R.style.Theme_LinuxGuide_Terminal; break;
            default:         style = R.style.Theme_LinuxGuide_Light; break;
        }
        a.setTheme(style);
    }
}