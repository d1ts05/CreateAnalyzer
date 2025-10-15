package com.zivalez.createanalyzer.config;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public final class ClientConfig {
    public boolean enabled = true;
    public float scale = 1.0f;
    public String theme = "dark";
    public boolean showRPM = true;
    public boolean showStress = true;
    public boolean showNodes = false;

    private static final String FILE_NAME = "createanalyzer-client.json5";
    private static ClientConfig INSTANCE;

    public static ClientConfig get() {
        if (INSTANCE == null) {
            INSTANCE = new ClientConfig();
        }
        return INSTANCE;
    }

    public static void load(Path configDir) {
        try {
            Path p = configDir.resolve(FILE_NAME);
            if (Files.exists(p)) {
                // naive parser placeholder to avoid external deps
                // replace with JSON lib / YACL later
                String s = Files.readString(p, StandardCharsets.UTF_8);
                ClientConfig cfg = new ClientConfig();
                cfg.enabled = s.contains("enabled: false") ? false : true;
                cfg.showNodes = s.contains("showNodes: true");
                cfg.showRPM = !s.contains("showRPM: false");
                cfg.showStress = !s.contains("showStress: false");
                INSTANCE = cfg;
            } else {
                save(configDir);
            }
        } catch (Exception e) {
            // fallback to defaults
            INSTANCE = new ClientConfig();
        }
    }

    public static void save(Path configDir) {
        try {
            Path p = configDir.resolve(FILE_NAME);
            String dump = 
                "// minimal config; swap to proper JSON/YACL later\n" +
                "enabled: %s\n".formatted(get().enabled) +
                "scale: %.2f\n".formatted(get().scale) +
                "theme: \"" + get().theme + "\"\n" +
                "showRPM: %s\n".formatted(get().showRPM) +
                "showStress: %s\n".formatted(get().showStress) +
                "showNodes: %s\n".formatted(get().showNodes);

            Files.createDirectories(configDir);
            Files.writeString(p, dump, StandardCharsets.UTF_8);
        } catch (Exception ignored) { }
    }
}
