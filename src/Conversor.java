import modelo.TaxaDeConversao;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Properties;

public class Conversor {

    private static final String API_KEY;
    private static final String BASE_URL;

    // Bloco estático para carregar a chave de API de uma única vez
    static {
        Properties prop = new Properties();
        // Melhoria A: Usamos getSystemResourceAsStream para carregar o arquivo
        // de propriedades, garantindo que funcione mesmo após empacotar em JAR.
        try (InputStream input = ClassLoader.getSystemResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("ERRO FATAL: Arquivo 'config.properties' não encontrado. Verifique se ele está na raiz do projeto e no seu classpath.");
            }
            prop.load(input);

            API_KEY = prop.getProperty("api.key");

            if (API_KEY == null || API_KEY.trim().isEmpty()) {
                throw new RuntimeException("ERRO FATAL: A chave 'api.key' não está definida ou está vazia no arquivo 'config.properties'.");
            }

            BASE_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/";

        } catch (IOException ex) {
            // Se houver erro de IO (leitura), lançamos uma exceção clara
            throw new RuntimeException("ERRO: Falha ao ler o arquivo 'config.properties'.", ex);
        }
    }

    // Metodo principal para obter a taxa de câmbio
    // Melhoria D: O método agora Lança a exceção customizada em caso de erro, 
    // forçando a classe Main a tratar o problema.
    public double buscarTaxa(String moedaOrigem, String moedaDestino) throws ConversaoException {
        String url = BASE_URL + moedaOrigem + "/" + moedaDestino;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // 1. Verifica se houve erro HTTP (ex: 404, 403)
            if (response.statusCode() != 200) {
                // Lança exceção para erros HTTP
                throw new ConversaoException("Falha na API. Código de Status HTTP: " + response.statusCode() + ". Corpo da Resposta: " + response.body());
            }

            // 2. Análise da Resposta JSON com Gson
            Gson gson = new Gson();
            // Mapeia o JSON para o objeto TaxaDeConversao (usando o getter do Record: .conversion_rate())
            TaxaDeConversao taxaObj = gson.fromJson(response.body(), TaxaDeConversao.class);

            // Acesso ao valor via método gerado pelo record
            return taxaObj.conversion_rate();

        } catch (IOException e) {
            // Lança exceção para erros de conexão (rede, timeout, etc.)
            throw new ConversaoException("Erro de I/O (Rede) ao comunicar com a API.", e);
        } catch (InterruptedException e) {
            // Lança exceção se a thread for interrompida (uso avançado)
            Thread.currentThread().interrupt(); // Boa prática: re-interromper a thread
            throw new ConversaoException("A requisição foi interrompida.", e);
        }
    }
}
