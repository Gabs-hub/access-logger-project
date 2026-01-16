package com.example.accesslog.security;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HoneypotController {

    private final HoneypotLogService honeypotLogService;

    public HoneypotController(HoneypotLogService honeypotLogService) {
        this.honeypotLogService = honeypotLogService;
    }

    @RequestMapping({
            "/admin",
            "/login",
            "/wp-admin",
            "/phpmyadmin",
            "/api/login",
            "/config",
            "/.env",
            "/.git",
            "/teste"
    })
    public ResponseEntity<String> honeypot(HttpServletRequest request) {

        String ip = getClientIp(request);
        String userAgent = request.getHeader("User-Agent");
        String path = request.getRequestURI();

        honeypotLogService.log(ip, path, userAgent);

        request.setAttribute("HONEYPOT_HIT", true);
        request.setAttribute("HONEYPOT_PATH", path);

        return ResponseEntity
                .ok()
                .header("Content-Type", "text/html; charset=UTF-8")
                .body("""
                    <!DOCTYPE html>
                    <html lang="en">
                    <head>
                        <meta charset="UTF-8">
                        <title>Admin Panel</title>
                        <style>
                            body {
                                font-family: Arial, Helvetica, sans-serif;
                                background: linear-gradient(135deg, #1e3c72, #2a5298);
                                height: 100vh;
                                display: flex;
                                align-items: center;
                                justify-content: center;
                                margin: 0;
                            }

                            .login-box {
                                background: #ffffff;
                                padding: 30px;
                                width: 340px;
                                border-radius: 8px;
                                box-shadow: 0 10px 25px rgba(0, 0, 0, 0.25);
                            }

                            .login-box h1 {
                                font-size: 22px;
                                margin-bottom: 20px;
                                text-align: center;
                                color: #1e3c72;
                            }

                            .login-box label {
                                font-size: 14px;
                                color: #333;
                            }

                            .login-box input {
                                width: 100%;
                                padding: 10px;
                                margin-top: 6px;
                                margin-bottom: 15px;
                                border: 1px solid #cbd5e1;
                                border-radius: 4px;
                                font-size: 14px;
                            }

                            .login-box input:focus {
                                outline: none;
                                border-color: #2a5298;
                                box-shadow: 0 0 0 1px #2a5298;
                            }

                            .login-box button {
                                width: 100%;
                                padding: 11px;
                                background-color: #2a5298;
                                color: white;
                                border: none;
                                border-radius: 4px;
                                font-size: 15px;
                                cursor: pointer;
                                font-weight: bold;
                            }

                            .login-box button:hover {
                                background-color: #1e3c72;
                            }

                            .footer {
                                margin-top: 16px;
                                font-size: 11px;
                                color: #6b7280;
                                text-align: center;
                            }
                        </style>
                    </head>
                    <body>
                        <div class="login-box">
                            <h1>Administrator Login</h1>
                            <form method="post">
                                <label>Username</label>
                                <input type="text" name="username" placeholder="admin">

                                <label>Password</label>
                                <input type="password" name="password" placeholder="********">

                                <button type="submit">Login</button>
                            </form>
                            <div class="footer">
                                Restricted area · Unauthorized access prohibited<br>
                                100% seguro real oficial, foi feito pelo ChatGPT 💙
                            </div>
                        </div>
                    </body>
                    </html>
                """);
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
}