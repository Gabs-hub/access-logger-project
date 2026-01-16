package com.example.accesslog.service;

import com.example.accesslog.model.RiskResult;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

@Service
public class RiskAnalyzerService {

public RiskResult analyze(HttpServletRequest request) {

    RiskResult result = new RiskResult();

    String ua = value(request.getHeader("User-Agent"));
    String path = value(request.getRequestURI());
    String query = value(request.getQueryString());

    /* USER-AGENT SUSPEITO ex: python3 -c "import requests; requests.get('url aqui') ou  curl 'url aqui' e tals */
    if (ua.matches(".*(sqlmap|nikto|nmap|curl|wget|python-requests|go-http-client).*")) {
        result.add(80, "UA_SCANNER");
    }

    /* RECON DE EXTENCOES */
    if (path.matches(".*\\.(php|sql|zip|tar|gz|rar|7z|bak|old|log|conf|ini|yaml|yml)$")) {
        result.add(30, "PATH_SUSPEITO_EXT");
    }

    /* QUERY STRING MALICIOSA */
    if (query.matches(".*(' OR 1=1 -- -|%27|%3D|UNION SELECT|\\.\\./).*")) {
        result.add(100, "PAYLOAD_SUSPEITO");
    }

    /* MÉTODO NÃO COMUM (DIFERENTE DE GET/POST) */
    String method = request.getMethod();
    if (!method.equals("GET") && !method.equals("POST")) {
        result.add(20, "METODO_NAO_COMUM");
    }

    /* HONEYPOTZIN/ROTAS SENSIVEIS chamei de honeypot pq leva pra uma rota admin q nn faz nada KKKKKKKKKKKKKK */
    if (Boolean.TRUE.equals(request.getAttribute("HONEYPOT_HIT"))) {

        String honeypotPath =
                String.valueOf(request.getAttribute("HONEYPOT_PATH"));

        int extraRisk = 80;

        result.add(extraRisk, "HONEYPOT:" + honeypotPath);
    }
        return result;
    }

    private String value(String v) {
        return v != null ? v.toLowerCase() : "";
    }
}
