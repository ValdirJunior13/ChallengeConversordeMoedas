import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CriarReq {

    private HttpClient client = HttpClient.newHttpClient();
    private Gson gson = new Gson();

    private String criarUrl(String moeda) {
        //Trocar a Api Key aqui
        return "https://v6.exchangerate-api.com/v6/ApiKey/latest/" + moeda;
    }

    public Moeda consultar(String moedaBase) {
        String endereco = criarUrl(moedaBase);

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endereco))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return gson.fromJson(response.body(), Moeda.class);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Não foi possível obter a cotação: " + e.getMessage());
        }
    }
}