package com.example.accesslog.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        return """
            <!DOCTYPE html>
            <html lang="pt-BR">
            <head>
                <meta charset="UTF-8">
                <title>Access Log Lab</title>
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <style>
                    body {
                        font-family: Arial, Helvetica, sans-serif;
                        background: #0f172a;
                        color: #e5e7eb;
                        display: flex;
                        justify-content: center;
                        align-items: center;
                        height: 100vh;
                        margin: 0;
                    }
                    .card {
                        background: #020617;
                        border: 1px solid #1e293b;
                        border-radius: 12px;
                        padding: 32px 40px;
                        max-width: 420px;
                        box-shadow: 0 10px 30px rgba(0,0,0,.4);
                        text-align: center;
                    }
                    h1 {
                        margin: 0 0 12px;
                        font-size: 1.6rem;
                        color: #38bdf8;
                    }
                    p {
                        margin: 0 0 20px;
                        line-height: 1.5;
                        color: #cbd5f5;
                    }
                    .badge {
                        display: inline-block;
                        padding: 6px 12px;
                        border-radius: 999px;
                        background: #0ea5e9;
                        color: #020617;
                        font-weight: bold;
                        font-size: 0.8rem;
                    }
                    footer {
                        margin-top: 22px;
                        font-size: 0.7rem;
                        color: #94a3b8;
                    }
                </style>
            </head>
            <body>
                <div class="card">
                    <h1>Access Log Lab</h1>
                    <p>
                        Este serviço está ativo.<br>
                        Todos os acessos estão sendo monitorados e analisados.
                    </p>
                    <span class="badge">LOGGING ENABLED</span>
                    <footer>
                        Spring Boot • Security Lab<br>
                        Front feito com muito carinho pelo ChatGPT 😘
                    </footer>
                </div>
            </body>
            </html>
        """;
    }
}