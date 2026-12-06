package com.jamal.linuxguide.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class ReferenceData {

    public List<Category> categories;
    public List<GlossaryItem> glossary;

    public static class Category {
        public String id;
        public String title;
        public String icon;
        public String description;
        public List<Command> commands;
        public List<PackageManager> package_managers;
    }

    public static class PackageManager {
        public String id;
        public String name;
        public String description;
        public List<Command> commands;
    }

    public static class Command implements Serializable {
        public String name;
        public String short_desc;
        public String syntax;
        public String difficulty;
        public String full_desc;
        public List<Flag> flags;
        public List<Example> examples;
        public String tip;
        public String warning;
    }

    public static class Flag implements Serializable {
        @SerializedName(value = "flag", alternate = {"name", "short"})
        public String flag;
        @SerializedName(value = "desc", alternate = {"description", "text"})
        public String desc;
    }

    public static class Example implements Serializable {
        @SerializedName(value = "cmd", alternate = {"command", "code", "example"})
        public String cmd;
        @SerializedName(value = "desc", alternate = {"description", "text", "note"})
        public String desc;
    }

    public static class GlossaryItem implements Serializable {
        public String term;
        public String definition;
        @SerializedName(value = "related", alternate = {"tags"})
        public List<String> related;
    }
}