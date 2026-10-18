import com.falaai.ApiClient;
import com.falaai.api.WhatsappApi;
import java.io.File;

public class WhatsappExample_preview {
    public static void main(String[] args) throws Exception {
        ApiClient client = new ApiClient();
        client.setBasePath(System.getenv("FALAAI_BASE_URL"));
        client.setBearerToken(System.getenv("FALAAI_API_KEY"));
        client.setReadTimeout(300000);
        WhatsappApi whatsappApi = new WhatsappApi(client);

        // PREVIEW (dry_run) - passo GRATIS: valida/segmenta o export e ESTIMA os creditos, SEM IA e SEM debito.
        // SEM start/end: a API usa o periodo REAL do export (fora do preview a janela e obrigatoria).
        // REQUIRED: file (.zip/.txt export), timezone, date_format + Authorization
        // OPTIONAL: gap_minutes (default 720) | min_messages (default 2) | client_reference_id
        var result = whatsappApi.extractConversationsV1WhatsappExtractConversationsPost(
            new File("demo_whatsapp.zip"),
            "-3",
            "day_first",
            null,
            null,
            null,
            new java.math.BigDecimal(720),
            2,
            true,
            true,
            true,
            null
        );

        System.out.println(new com.google.gson.GsonBuilder().setPrettyPrinting().create().toJson(result));
    }
}
