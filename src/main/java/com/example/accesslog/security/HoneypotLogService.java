package com.example.accesslog.security;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;

@Service
public class HoneypotLogService {

    private static final Path LOG_FILE = Path.of("logs/honeypot.log");

    public synchronized void log(String ip, String path, String userAgent) {
        try {
            Files.createDirectories(LOG_FILE.getParent());

            String logLine =
                    "[" + Instant.now() + "] " +
                    "IP=" + ip + " | " +
                    "PATH=" + path + " | " +
                    "UA=\"" + (userAgent != null ? userAgent : "Unknown") + "\"";

            Files.writeString(
                    LOG_FILE,
                    logLine + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
