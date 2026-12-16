package library.singleton;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Logger {

    private static Logger instance;
    private static final String LOG_FILE = "library.log";
    private final List<String> logs;
    private final DateTimeFormatter formatter;

    private Logger() {
        this.logs = new ArrayList<String>();
        this.formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void info(String message) {
        log("INFO", message);
    }

    public void warn(String message) {
        log("WARN", message);
    }

    public void error(String message) {
        log("ERROR", message);
    }

    public void log(String level, String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        String entry = "[" + timestamp + "] [" + level + "] " + message;
        logs.add(entry);

        if ("ERROR".equalsIgnoreCase(level)) {
            System.err.println(entry);
        } else {
            System.out.println(entry);
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            writer.println(entry);
        } catch (IOException ex) {
            System.err.println("[" + timestamp + "] [ERROR] Failed to write log file.");
        }
    }

    public List<String> getLogs() {
        return new ArrayList<String>(logs);
    }
}
