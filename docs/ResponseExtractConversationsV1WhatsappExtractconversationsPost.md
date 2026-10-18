

# ResponseExtractConversationsV1WhatsappExtractconversationsPost


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Unique identifier. Prefix &#39;wc-&#39; + UUID |  |
|**_object** | [**ObjectEnum**](#ObjectEnum) | Object type. Always &#39;whatsapp_preview&#39; |  |
|**usage** | [**WhatsappUsage**](WhatsappUsage.md) | Usage and processing information |  |
|**conversations** | [**List&lt;WhatsappConversation&gt;**](WhatsappConversation.md) | Segmented conversations |  |
|**clientReferenceId** | **String** | Client-supplied ID echoed verbatim (if provided) |  [optional] |
|**meta** | [**WhatsappMeta**](WhatsappMeta.md) | Segmentation parameters and counts |  |
|**dryRun** | **Boolean** | Always true (preview: no AI call, no charge) |  |
|**creditsCharged** | **Integer** | Always 0 in preview |  |
|**creditsTotal** | **BigDecimal** | TOTAL credits &#x3D; exact SUM of the selected conversations (2 decimals, NO rounding up) |  |
|**params** | [**WhatsappPreviewParams**](WhatsappPreviewParams.md) | Filter parameters actually used (reuse them in the extraction) |  |
|**windows** | [**List&lt;WhatsappPreviewWindow&gt;**](WhatsappPreviewWindow.md) | Explicit windows used (empty when a single start/end range was used) |  |
|**items** | [**List&lt;WhatsappPreviewItem&gt;**](WhatsappPreviewItem.md) | Per-conversation detail (send back as &#x60;windows&#x60; to extract only what you want) |  |
|**warnings** | **List&lt;String&gt;** | Human-readable notices about what would be ignored |  |



## Enum: ObjectEnum

| Name | Value |
|---- | -----|
| WHATSAPP_PREVIEW | &quot;whatsapp_preview&quot; |



