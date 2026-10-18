import com.falaai.ApiClient;
import com.falaai.api.WhatsappApi;
import java.io.File;

public class WhatsappExample_periodo {
    public static void main(String[] args) throws Exception {
        ApiClient client = new ApiClient();
        client.setBasePath(System.getenv("FALAAI_BASE_URL"));
        client.setBearerToken(System.getenv("FALAAI_API_KEY"));
        client.setReadTimeout(300000);
        WhatsappApi whatsappApi = new WhatsappApi(client);

        // EXTRACAO real (debita creditos) - janela UNICA: start/end OBRIGATORIAS fora do dry_run.
        // Datas no formato do date_format (ex. day_first -> 05/03/2024 00:00).
        // REQUIRED: file (.zip/.txt export), start, end, timezone, date_format + Authorization
        // OPTIONAL: gap_minutes (default 720) | min_messages (default 2) | client_reference_id
        var result = whatsappApi.extractConversationsV1WhatsappExtractConversationsPost(
            new File("demo_whatsapp.zip"),
            "-3",
            "day_first",
            "2024-01-01 00:00",
            "2024-12-31 23:59",
            null,
            new java.math.BigDecimal(720),
            2,
            true,
            true,
            null,
            null
        );

        System.out.println(new com.google.gson.GsonBuilder().setPrettyPrinting().create().toJson(result));
    }
}
