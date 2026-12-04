package com.jamal.linuxguide.model;

import java.util.List;

public class ReferenceData {
    public List<Category> categories;

    public static class Category {
        public String id;
        public String title;
        public String icon;
        public String description;
        public List<Command> commands;
        public List<PackageManager> package_managers;
    }

    public static class Command {
        public String name;
        public String short_desc;
        public String syntax;
        public String difficulty;
    }

    public static class PackageManager {
        public List<Command> commands;
    }
}