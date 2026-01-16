package com.example.accesslog.filter;

import com.example.accesslog.service.AccessLogService;
import com.example.accesslog.service.GeoIPService;
import com.example.accesslog.security.HoneypotDetector;
import com.example.accesslog.service.RiskAnalyzerService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class AccessLogFilter extends OncePerRequestFilter {

    private final AccessLogService logService;
    private final GeoIPService geo;
    private final RiskAnalyzerService riskAnalyzer;


    public AccessLogFilter(AccessLogService logService, GeoIPService geo,RiskAnalyzerService riskAnalyzer) {
        this.logService = logService;
        this.geo = geo;
        this.riskAnalyzer = riskAnalyzer;
    }


    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain) {

        String ip = getClientIp(req);
        String ua = req.getHeader("User-Agent");
        
        if (HoneypotDetector.isHoneypot(req)) {
            req.setAttribute("HONEYPOT_HIT", true);
            req.setAttribute("HONEYPOT_PATH", req.getRequestURI());
        }

        String country = null;
        String region = null;
        String city = null;
        String isp = null;

        if (!isLocalhost(ip)) {
            var g = geo.lookup(ip);
            if (g != null) {
                country = g.country;
                region = g.regionName;
                city = g.city;
                isp = g.isp;
            }
        } else {
            country = "LOCAL";
            region = "LOCAL";
            city = "LOCAL";
            isp = "LOCAL";
        }
        var risk = riskAnalyzer.analyze(req);
        logService.log(ip, country,region, city, isp, ua, risk.level(), risk.getScore(), String.join(",", risk.getReasons()));

        try {
            chain.doFilter(req, res);
        } catch (Exception ignored) {}
    }

    private String getClientIp(HttpServletRequest request) {

        String ip;

        ip = request.getHeader("X-Forwarded-For");
        if (ip != null && !ip.isBlank()) {
            return ip.split(",")[0].trim();
        }

        ip = request.getHeader("X-Real-IP");
        if (ip != null && !ip.isBlank()) {
            return ip.trim();
        }

        ip = request.getHeader("CF-Connecting-IP");
        if (ip != null && !ip.isBlank()) {
            return ip.trim();
        }

        return request.getRemoteAddr();
    }

    private boolean isLocalhost(String ip) {
        return ip.equals("127.0.0.1")
            || ip.equals("::1")
            || ip.equals("0:0:0:0:0:0:0:1");
    }
}