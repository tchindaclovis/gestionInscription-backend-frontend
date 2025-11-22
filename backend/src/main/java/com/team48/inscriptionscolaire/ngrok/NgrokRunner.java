//package com.team48.inscriptionscolaire.ngrok;
//
//
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
//import org.springframework.context.annotation.Bean;
//import org.springframework.core.annotation.Order;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//@Component
//@Order(3) // s'exécute après roles et admin
//public class NgrokRunner {
//
//    @Bean
//    @ConditionalOnProperty(prefix = "ngrok", name = "enabled", havingValue = "true")
//    public CommandLineRunner startNgrokAtStartup(NgrokService ngrokService,
//                                                 @Value("${ngrok.path:src/main/resources/ngrok.exe}") String ngrokPath,
//                                                 @Value("${ngrok.port:9090}") int ngrokPort,
//                                                 @Value("${ngrok.region:eu}") String ngrokRegion) {
//        return args -> {
//            ngrokService.startNgrok(ngrokPath, ngrokPort, ngrokRegion)
//                    .thenAccept(url -> {
//                        if (url != null) {
//                            System.out.println("Ngrok running at " + url);
//                            System.out.println("Webhook example: " + url + "/api/v1/payments/webhook");
//                        } else {
//                            System.err.println("Ngrok started but could not detect public URL.");
//                        }
//                    });
//        };
//    }
//}
//
