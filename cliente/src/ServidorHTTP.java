import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class ServidorHTTP {

    public static volatile double temperatura = -1;
    public static volatile double umidade = -1;

    public static void iniciarServidor() throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8085), 0);

        server.createContext("/", (HttpExchange exchange) -> {

            String html = "<!DOCTYPE html>"
            + "<html>"
            + "<head><meta charset='utf-8'><title>Cliente</title></head>"
            + "<body>"
            + "<h1>Dados Coletados</h1>"
            + "<p>Temperatura: " + temperatura + " °C</p>"
            + "<p>Umidade: " + umidade + " %</p>"
            + "</body>"
            + "</html>";

            exchange.sendResponseHeaders(200, html.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(html.getBytes());
            os.close();
        });

        server.start();
        System.out.println("Cliente http://localhost:8085/");
    }
}
