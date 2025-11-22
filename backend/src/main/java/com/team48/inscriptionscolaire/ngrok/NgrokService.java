//package com.team48.inscriptionscolaire.ngrok;
//
//
//import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
//import org.springframework.stereotype.Service;
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//import java.net.HttpURLConnection;
//import java.net.URL;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.time.Duration;
//import java.util.concurrent.CompletableFuture;
//
///**
// * Lance ngrok non-bloquant si ngrok.enabled=true.
// * Appelle l'API locale de ngrok (http://127.0.0.1:4040/api/tunnels) pour récupérer l'URL publique.
// */
//@Service
//@ConditionalOnProperty(prefix = "ngrok", name = "enabled", havingValue = "true")
//public class NgrokService {
//
//    // Lance ngrok de manière asynchrone
//    public CompletableFuture<String> startNgrok(String ngrokPath, int port, String region) {
//        return CompletableFuture.supplyAsync(() -> {
//            try {
//                Path exe = Path.of(ngrokPath);
//                if (!Files.exists(exe)) {
//                    System.err.println("ngrok executable not found at: " + ngrokPath);
//                    return null;
//                }
//
//                ProcessBuilder pb;
//                if (region != null && !region.isBlank()) {
//                    pb = new ProcessBuilder(ngrokPath, "http", String.valueOf(port), "--region=" + region);
//                } else {
//                    pb = new ProcessBuilder(ngrokPath, "http", String.valueOf(port));
//                }
//                pb.redirectErrorStream(true);
//                Process p = pb.start();
//
//                // démarre la lecture de sortie pour éviter blocage
//                new Thread(() -> {
//                    try (BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
//                        String line;
//                        while ((line = r.readLine()) != null) {
//                            // Optionnel : filtrer ou logger
//                            // System.out.println("[ngrok] " + line);
//                        }
//                    } catch (Exception ignored) {}
//                }).start();
//
//                // attente raisonnable pour que ngrok initialise le tunnel
//                Thread.sleep(Duration.ofSeconds(3).toMillis());
//
//                // Tentatives pour récupérer l'URL publique
//                for (int i = 0; i < 10; i++) {
//                    String url = fetchNgrokUrl();
//                    if (url != null) {
//                        System.out.println("Ngrok public URL: " + url);
//                        return url;
//                    }
//                    Thread.sleep(1000);
//                }
//
//                System.err.println("Impossible de récupérer l'URL ngrok via l'API locale.");
//            } catch (Exception e) {
//                System.err.println("Erreur lors du démarrage de ngrok: " + e.getMessage());
//            }
//            return null;
//        });
//    }
//
//    private String fetchNgrokUrl() {
//        try {
//            URL url = new URL("http://127.0.0.1:4040/api/tunnels");
//            HttpURLConnection con = (HttpURLConnection) url.openConnection();
//            con.setRequestMethod("GET");
//            con.setConnectTimeout(1500);
//            con.setReadTimeout(1500);
//
//            try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
//                StringBuilder sb = new StringBuilder();
//                String s;
//                while ((s = in.readLine()) != null) sb.append(s);
//                String json = sb.toString();
//                if (json.contains("public_url")) {
//                    // extraction rapide (tu peux remplacer par JSONObject si tu veux)
//                    int idx = json.indexOf("\"public_url\":\"");
//                    if (idx != -1) {
//                        int start = idx + "\"public_url\":\"".length();
//                        int end = json.indexOf("\"", start);
//                        return json.substring(start, end).replace("\\u0026", "&");
//                    }
//                }
//            }
//        } catch (Exception ignored) { }
//        return null;
//    }
//}
