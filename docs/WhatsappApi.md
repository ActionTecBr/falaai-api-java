# WhatsappApi

All URIs are relative to *https://api01-falaai.action.tec.br*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**extractConversationsV1WhatsappExtractConversationsPost**](WhatsappApi.md#extractConversationsV1WhatsappExtractConversationsPost) | **POST** /v1/whatsapp/extractConversations | Extract and segment WhatsApp conversations from an export |


<a id="extractConversationsV1WhatsappExtractConversationsPost"></a>
# **extractConversationsV1WhatsappExtractConversationsPost**
> ResponseExtractConversationsV1WhatsappExtractconversationsPost extractConversationsV1WhatsappExtractConversationsPost(_file, timezone, dateFormat, start, end, windows, gapMinutes, minMessages, voiceNote, expression, dryRun, clientReferenceId)

Extract and segment WhatsApp conversations from an export

Extracts and segments the conversations of a WhatsApp export (.zip or .txt containing chat.txt in UTF-8 with at least one turn) and, unless it is a preview, resolves each selected conversation with AI by transcribing voice/audio/video notes and describing visual expressions, returning the segmented conversations with speakers, dialogs, counts and usage. Use dry_run&#x3D;true for a PREVIEW: it validates the file, segments the conversations, counts media and ESTIMATES the credits WITHOUT calling the AI and WITHOUT charging (credits_charged&#x3D;0), returning object whatsapp_preview with credits_total, the params actually used, the windows, per-conversation items and warnings. The window is given either as a single start/end pair or as windows, a JSON string holding a non-empty list of sub-objects each with start and end; windows must not be combined with start/end, and a windows selection is the deduplicated chronological union of the overlaps, which bypasses the noise filter and keeps conversations that are monologues or below min_messages, while for a single window sending only one of start/end is rejected and empty/all-zeros values select the real period of the export, both being allowed to be omitted in dry_run while outside dry_run both absent is rejected. timezone and date_format are required, where date_format must be day_first, month_first or year_first. gap_minutes is optional (default 720) and splits conversations on idle gaps, min_messages is optional (default 2) and is the minimum messages kept per conversation outside the explicit windows selection, voice_note is optional (default true) and turns voice/audio/video media into text, expression is optional (default true) and describes visual expressions (figurinha, GIF, emoji), and client_reference_id is optional, echoed verbatim, charset A-Za-z0-9 space _/:.- up to 60 chars. Billing outside the preview follows GET /v1/pricing (group whatsapp) - credits per conversation, per figurinha, per GIF, per emoji (only with expression&#x3D;true) and per second of voice/audio/video (only with voice_note&#x3D;true) - rounded to 2 decimals with no rounding up, and the preview credits_total is the same exact sum with 2 decimals; files are limited to 1GB and the endpoint is stateless (export and media processed in memory, temporary files removed, nothing persisted), returning object conversations with id (wc-), usage and the conversations (conversation_id, first_at, last_at, duration_seconds, speakers, dialog, message_count, characters) plus meta.

### Example
```java
// Import classes:
import com.falaai.ApiClient;
import com.falaai.ApiException;
import com.falaai.Configuration;
import com.falaai.auth.*;
import com.falaai.models.*;
import com.falaai.api.WhatsappApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("https://api01-falaai.action.tec.br");
    
    // Configure HTTP bearer authorization: ApiKeyAuth
    HttpBearerAuth ApiKeyAuth = (HttpBearerAuth) defaultClient.getAuthentication("ApiKeyAuth");
    ApiKeyAuth.setBearerToken("BEARER TOKEN");

    WhatsappApi apiInstance = new WhatsappApi(defaultClient);
    File _file = new File("/path/to/file"); // File | 
    String timezone = "timezone_example"; // String | 
    String dateFormat = "dateFormat_example"; // String | 
    String start = "start_example"; // String | Inicio da janela. Obrigatorio fora do dry_run; no dry_run ausente = primeiro turno do export.
    String end = "end_example"; // String | Fim da janela. Obrigatorio fora do dry_run; no dry_run ausente = ultimo turno do export.
    String windows = "windows_example"; // String | Selecao explicita por varias janelas: JSON [{\\\"start\\\":\\\"...\\\",\\\"end\\\":\\\"...\\\"}]. Nao combinar com 'start'/'end'.
    BigDecimal gapMinutes = new BigDecimal("720"); // BigDecimal | 
    Integer minMessages = 2; // Integer | 
    Boolean voiceNote = true; // Boolean | Transcrever mensagens de voz/video gravadas na hora?
    Boolean expression = true; // Boolean | Descrever expressoes visuais (figurinha/GIF/imagem)?
    Boolean dryRun = false; // Boolean | So analisa o arquivo: valida, segmenta e ESTIMA os creditos SEM chamar a IA e SEM debitar (credits_charged=0).
    String clientReferenceId = "clientReferenceId_example"; // String | 
    try {
      ResponseExtractConversationsV1WhatsappExtractconversationsPost result = apiInstance.extractConversationsV1WhatsappExtractConversationsPost(_file, timezone, dateFormat, start, end, windows, gapMinutes, minMessages, voiceNote, expression, dryRun, clientReferenceId);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling WhatsappApi#extractConversationsV1WhatsappExtractConversationsPost");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **_file** | **File**|  | |
| **timezone** | **String**|  | |
| **dateFormat** | **String**|  | |
| **start** | **String**| Inicio da janela. Obrigatorio fora do dry_run; no dry_run ausente &#x3D; primeiro turno do export. | [optional] |
| **end** | **String**| Fim da janela. Obrigatorio fora do dry_run; no dry_run ausente &#x3D; ultimo turno do export. | [optional] |
| **windows** | **String**| Selecao explicita por varias janelas: JSON [{\\\&quot;start\\\&quot;:\\\&quot;...\\\&quot;,\\\&quot;end\\\&quot;:\\\&quot;...\\\&quot;}]. Nao combinar com &#39;start&#39;/&#39;end&#39;. | [optional] |
| **gapMinutes** | **BigDecimal**|  | [optional] [default to 720] |
| **minMessages** | **Integer**|  | [optional] [default to 2] |
| **voiceNote** | **Boolean**| Transcrever mensagens de voz/video gravadas na hora? | [optional] [default to true] |
| **expression** | **Boolean**| Descrever expressoes visuais (figurinha/GIF/imagem)? | [optional] [default to true] |
| **dryRun** | **Boolean**| So analisa o arquivo: valida, segmenta e ESTIMA os creditos SEM chamar a IA e SEM debitar (credits_charged&#x3D;0). | [optional] [default to false] |
| **clientReferenceId** | **String**|  | [optional] |

### Return type

[**ResponseExtractConversationsV1WhatsappExtractconversationsPost**](ResponseExtractConversationsV1WhatsappExtractconversationsPost.md)

### Authorization

[ApiKeyAuth](../README.md#ApiKeyAuth)

### HTTP request headers

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successful Response |  -  |
| **422** | Validation Error |  -  |

