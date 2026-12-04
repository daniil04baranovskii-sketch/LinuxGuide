package com.jamal.linuxguide.data;

import android.content.Context;
import com.google.gson.Gson;
import com.jamal.linuxguide.model.ReferenceData;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public class JsonLoader {
    private static ReferenceData cache;

    public static synchronized ReferenceData get(Context context) {
        if (cache == null) {
            try {
                InputStream is = context.getAssets().open("linux_reference.json");
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                byte[] buf = new byte[8192];
                int n;
                while ((n = is.read(buf)) != -1) bos.write(buf, 0, n);
                is.close();
                cache = new Gson().fromJson(bos.toString("UTF-8"), ReferenceData.class);
            } catch (Exception e) {
                throw new RuntimeException("Не удалось загрузить linux_reference.json", e);
            }
        }
        return cache;
    }
}