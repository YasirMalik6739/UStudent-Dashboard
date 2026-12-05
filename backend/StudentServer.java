import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.*;

// 1. Core Java OOP Concept: Encapsulation & Model Class
class Student {
    private String id;
    private String name;
    private String course;
    private double attendance;
    private double cgpa;

    public Student(String id, String name, String course, double attendance, double cgpa) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.attendance = attendance;
        this.cgpa = cgpa;
    }

    public String toJson() {
        return String.format(
            "{\"id\":\"%s\",\"name\":\"%s\",\"course\":\"%s\",\"attendance\":%.1f,\"cgpa\":%.2f}",
            id, name, course, attendance, cgpa
        );
    }
}

public class StudentServer {
    // 2. Core Java Collections Framework
    private static final List<Student> studentList = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        // Seed initial data
        studentList.add(new Student("25SCSE1180650", "Yasir Malik", "B.Tech CSE (AI & ML)", 86.5, 8.90));
        studentList.add(new Student("25SCSE1180651", "Aarav Sharma", "B.Tech CSE", 91.0, 9.20));

        // 3. Built-in Java HTTP Server on Port 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/api/students", new StudentHandler());
        server.setExecutor(null);
        server.start();

        System.out.println("Server running at http://localhost:8080/api/students");
    }

    static class StudentHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Enable CORS so frontend HTML/JS can connect
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            if ("GET".equalsIgnoreCase(exchange.getRequestMethod())) {
                StringBuilder json = new StringBuilder("[");
                for (int i = 0; i < studentList.size(); i++) {
                    json.append(studentList.get(i).toJson());
                    if (i < studentList.size() - 1) json.append(",");
                }
                json.append("]");

                byte[] response = json.toString().getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, response.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(response);
                }
            } else if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                // Read incoming JSON/form string from frontend
                InputStream is = exchange.getRequestBody();
                String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
                
                // Simple string parsing (No external JSON library needed)
                String id = extractValue(body, "id");
                String name = extractValue(body, "name");
                String course = extractValue(body, "course");
                double attendance = Double.parseDouble(extractValue(body, "attendance"));
                double cgpa = Double.parseDouble(extractValue(body, "cgpa"));

                studentList.add(new Student(id, name, course, attendance, cgpa));

                String msg = "{\"status\":\"Student Added\"}";
                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(201, msg.length());
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(msg.getBytes(StandardCharsets.UTF_8));
                }
            }
        }

        // Helper method using Core Java String manipulation
        private String extractValue(String json, String key) {
            String pattern = "\"" + key + "\":";
            int start = json.indexOf(pattern);
            if (start == -1) return "0";
            start += pattern.length();
            if (json.charAt(start) == '"') {
                start++;
                int end = json.indexOf('"', start);
                return json.substring(start, end);
            } else {
                int end = json.indexOf(',', start);
                if (end == -1) end = json.indexOf('}', start);
                return json.substring(start, end).trim();
            }
        }
    }
}