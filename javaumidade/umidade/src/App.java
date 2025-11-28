import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.net.InetSocketAddress;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class App {
    public static void main(String[] args) throws Exception {

        String portEnv = System.getenv("PORT");
        int port = (portEnv != null) ? Integer.parseInt(portEnv) : 8080;

        String sensorName = System.getenv().getOrDefault("SENSOR", "Umidade");

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", (HttpExchange exchange) -> {

            double value = 15.0 + Math.random() * 15.0;

            String body =
                "<!DOCTYPE html>" +
                "<html><head><meta charset='utf-8'><title>" + sensorName + "</title></head>" +
                "<body>" +
                "<h1>" + sensorName + "</h1>" +
                "<p>" +
                String.format("%.2f", value) +
                "</p>" +
                "</body></html>";

            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders().add("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, bytes.length);

            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        });

        server.start();
        System.out.println(sensorName + " na porta " + port);
        System.out.println("Umidade http://localhost:8082");
    }
}
