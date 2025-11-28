import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ThreadUmidade extends Thread {

    private final String url;

    public ThreadUmidade(String url) {
        this.url = url;
    }

    private double extrairValor(String html) {
        try {
            int iniP = html.indexOf("<p");
            if (iniP == -1) return -1;

            int iniValor = html.indexOf(">", iniP);
            if (iniValor == -1) return -1;

            iniValor++;

            int fimValor = html.indexOf("</p>", iniValor);
            if (fimValor == -1) return -1;

            return Double.parseDouble(html.substring(iniValor, fimValor).replace(",", ".").trim());
        } catch (Exception e) {
            return -1;
        }
    }

    @Override
    public void run() {
        HttpClient client = HttpClient.newHttpClient();

        while (true) {
            try {
                HttpRequest req = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .GET()
                        .build();

                HttpResponse<String> resp =
                        client.send(req, HttpResponse.BodyHandlers.ofString());

                double valor = extrairValor(resp.body());

                ServidorHTTP.umidade = valor;

                System.out.println("[Thread Umidade] " + valor + " %");

                Thread.sleep(2000);

            } catch (Exception e) {
                System.out.println("[ERRO UMID] " + e.getMessage());
            }
        }
    }
}
