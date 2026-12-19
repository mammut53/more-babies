package io.github.mammut53.more_babies.legacy;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import io.github.mammut53.more_babies.config.MoreBabiesConfig;

import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.file.Files;
import java.nio.file.Path;

// Older releases lack a common MidnightLib build. Use the same options and limits on both loaders.
public abstract class LegacyConfig {
    public @interface Comment {
        String category();
        boolean centered() default false;
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface Entry {
        String category();
        boolean isSlider();
        float min();
        float max();
    }

    public static void load(Path directory) {
        var path = directory.resolve("more_babies.json");
        var gson = new GsonBuilder().setPrettyPrinting().create();
        try {
            var json = Files.exists(path) ? gson.fromJson(Files.readString(path), JsonObject.class) : new JsonObject();
            for (var field : MoreBabiesConfig.class.getFields()) {
                var entry = field.getAnnotation(Entry.class);
                if (entry == null) continue;
                if (json.has(field.getName())) {
                    var value = json.get(field.getName()).getAsFloat();
                    if (Float.isFinite(value)) field.setFloat(null, Math.max(entry.min(), Math.min(entry.max(), value)));
                }
                json.addProperty(field.getName(), field.getFloat(null));
            }
            if (Files.notExists(path)) {
                Files.createDirectories(directory);
                Files.writeString(path, gson.toJson(json));
            }
        } catch (IOException | IllegalAccessException | RuntimeException exception) {
            org.slf4j.LoggerFactory.getLogger("more_babies").warn("Could not load {}", path, exception);
        }
    }
}
