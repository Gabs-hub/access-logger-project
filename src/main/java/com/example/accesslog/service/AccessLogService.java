package com.example.accesslog.service;

import org.springframework.stereotype.Service;
import java.nio.file.*;
import java.time.Instant;

@Service
public class AccessLogService {

    private static final Path LOG = Paths.get("logs/access.log");

    public void log(String ip, String country, String region, String city, String isp, String ua, String riskLevel, int riskScore, String reasons) {

        String line =
            "[" + Instant.now() + "] " +
            "IP=" + ip + " | " +
            "PAIS=" + n(country) + " | " +
            "ESTADO=" + n(region) + " | " +
            "CIDADE=" + n(city) + " | " +
            "ISP=" + n(isp) + " | " +
            "RISCO=" + riskLevel + " (" + riskScore + ") | " +
            "MOTIVO=" + reasons + " | " +
            "UA=\"" + n(ua) + "\"";

        try {
            Files.writeString(
                LOG,
                line + System.lineSeparator(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );
        } catch (Exception ignored) {}
    }

    private String n(String v) {
        return v != null ? v : "Unknown";
    }

}
