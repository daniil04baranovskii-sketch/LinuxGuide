package com.jamal.linuxguide.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

public class ReferenceData implements Serializable {

    public Meta meta;
    public List<Hotkey> hotkeys;
    public List<GlossaryItem> glossary;
    public List<Category> categories;
    public List<Distro> distros;
    public DistroQuiz distro_quiz;
    public List<DistroComparison> distro_comparison;
    public List<LabScenario> lab_scenarios;
    public List<QuizCard> quiz_cards;

    public static class Meta implements Serializable {
        public String version, release_date, author, description;
    }

    public static class Hotkey implements Serializable {
        public String shortcut, action, category;
    }

    public static class GlossaryItem implements Serializable {
        public String term;
        public String definition;
        @SerializedName(value = "related", alternate = {"tags"})
        public List<String> related;
    }

    public static class Category implements Serializable {
        public String id, title, icon, description;
        public List<Command> commands;
        public List<PackageManager> package_managers;
    }

    public static class PackageManager implements Serializable {
        public String id, name, description;
        public List<Command> commands;
    }

    public static class Command implements Serializable {
        public String name;
        @SerializedName(value = "short_desc", alternate = {"summary"})
        public String short_desc;
        @SerializedName(value = "full_desc", alternate = {"description"})
        public String full_desc;
        public String syntax;
        public String difficulty;
        public List<Flag> flags;
        public List<Example> examples;
        public String tip;
        public String warning;
        public List<String> tags;
        public List<String> related_commands;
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

    public static class Distro implements Serializable {
        public String id, name, base, difficulty, release_model, package_manager, default_desktop;
        public List<String> available_desktops;
        public int min_ram_mb, recommended_ram_mb;
        public List<String> best_for, pros, cons;
        public String recommendation, official_url, wiki_url;
    }

    public static class DistroQuiz implements Serializable {
        public String title, description;
        public List<Question> questions;
    }

    public static class Question implements Serializable {
        public String id, text, type;
        public List<Answer> answers;
    }

    public static class Answer implements Serializable {
        public String id, text;
        public Map<String, Integer> scores;
    }

    public static class DistroComparison implements Serializable {
        public String id, title;
        public List<String> distros;
        public List<Criterion> criteria;
    }

    public static class Criterion implements Serializable {
        public String name;
        public Map<String, String> values;
    }

    public static class LabScenario implements Serializable {
        public String id, title, description, difficulty, warning, bonus_task;
        public List<LabStep> steps;
        public List<String> commands_used;
    }

    public static class LabStep implements Serializable {
        public int step_number;
        public String instruction, command, explanation;
    }

    public static class QuizCard implements Serializable {
        public String id, question, correct_answer, explanation, category_id, difficulty, related_command;
        public List<String> wrong_answers;
    }
}