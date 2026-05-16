package main;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Server {

    public static void main(String[] args) throws Exception {

        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8081"));

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/", new Handler());

        server.setExecutor(null);
        server.start();

        System.out.println("Serveur lancé sur le port " + port);
    }

    static class Handler implements HttpHandler {

        @Override
        public void handle(HttpExchange exchange) throws IOException {

            String response =
                    "[\n" +
                    "  {\n" +
                    "    \"id\": 1,\n" +
                    "    \"nom\": \"Brenda\",\n" +
                    "    \"solde\": 13000\n" +
                    "  },\n" +
                    "  {\n" +
                    "    \"id\": 2,\n" +
                    "    \"nom\": \"Jean\",\n" +
                    "    \"solde\": 4000\n" +
                    "  }\n" +
                    "]";

            exchange.getResponseHeaders().add("Content-Type", "application/json");

            exchange.sendResponseHeaders(200, response.getBytes().length);

            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }
}