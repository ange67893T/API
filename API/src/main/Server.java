package main;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Server {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/comptes", new Handler());

        server.start();

        System.out.println("Serveur démarré sur http://localhost:8080/comptes");
    }

    static class Handler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {

            String response = """
                [
                  {"id":1,"nom":"Brenda","solde":13000},
                  {"id":2,"nom":"Jean","solde":4000}
                ]
            """;

            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length());

            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }
}