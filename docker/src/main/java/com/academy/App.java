
package com.academy;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;

public class App {

    public static String getVersion() {
        return "1.0.0";
    }

    public static void main(String[] args) throws IOException {

        int port = Integer.parseInt(
            System.getenv().getOrDefault("PORT", "80")
        );

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", port), 0
        );

        server.createContext("/", exchange -> {

            try (InputStream input =
                App.class.getResourceAsStream("/index.html")) {

                if (input == null) {
                    exchange.sendResponseHeaders(500, -1);
                    exchange.close();
                    return;
                }

                String html = new String(
                    input.readAllBytes(),
                    StandardCharsets.UTF_8
                );

                html = html.replace(
                    "{{VERSION}}", getVersion()
                );

                html = html.replace(
                    "{{HOSTNAME}}",
                    InetAddress.getLocalHost().getHostName()
                );

                byte[] response =
                    html.getBytes(StandardCharsets.UTF_8);

                exchange.getResponseHeaders().set(
                    "Content-Type", "text/html; charset=UTF-8"
                );

                exchange.sendResponseHeaders(
                    200, response.length
                );

                try (OutputStream output =
                    exchange.getResponseBody()) {
                    output.write(response);
                }
            }
        });

        server.createContext("/health", exchange -> {

            byte[] response =
                "UP".getBytes(StandardCharsets.UTF_8);

            exchange.sendResponseHeaders(
                200, response.length
            );

            try (OutputStream output =
                exchange.getResponseBody()) {
                output.write(response);
            }
        });

        server.start();

        System.out.println(
            "DevOps Academy running on port " + port
        );
    }
}

