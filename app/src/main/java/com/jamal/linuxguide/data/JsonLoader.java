package com.jamal.linuxguide.data;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.jamal.linuxguide.model.ReferenceData;
import java.io.InputStream;
import java.util.Map;
import java.util.Scanner;

public class JsonLoader {

    private static final String FILE = "linux_reference.json";
    private static ReferenceData cached;

    public static ReferenceData get(Context ctx) {
        if (cached == null) {
            try {
                InputStream is = ctx.getAssets().open(FILE);
                Scanner sc = new Scanner(is, "UTF-8").useDelimiter("\\A");
                String raw = sc.hasNext() ? sc.next() : "";
                sc.close();

                Gson gson = new Gson();
                JsonElement root = gson.fromJson(raw, JsonElement.class);
                cached = gson.fromJson(clean(root), ReferenceData.class);
            } catch (Exception e) {
                throw new RuntimeException("Не удалось загрузить " + FILE, e);
            }
        }
        return cached;
    }

    // Чистит хвостовые пробелы в ключах и строковых значениях,
    // чтобы Gson гарантированно связал поля даже если JSON «грязный».
    private static JsonElement clean(JsonElement el) {
        if (el == null || el.isJsonNull()) return el;
        if (el.isJsonObject()) {
            JsonObject src = el.getAsJsonObject();
            JsonObject out = new JsonObject();
            for (Map.Entry<String, JsonElement> e : src.entrySet()) {
                out.add(e.getKey().trim(), clean(e.getValue()));
            }
            return out;
        }
        if (el.isJsonArray()) {
            JsonArray src = el.getAsJsonArray();
            JsonArray out = new JsonArray();
            for (JsonElement child : src) out.add(clean(child));
            return out;
        }
        if (el.isJsonPrimitive() && el.getAsJsonPrimitive().isString()) {
            return new JsonPrimitive(el.getAsString().trim());
        }
        return el;
    }
}