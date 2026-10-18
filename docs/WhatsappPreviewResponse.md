

# WhatsappPreviewResponse


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**_object** | [**ObjectEnum**](#ObjectEnum) | Object type. Always &#39;whatsapp_preview&#39; |  |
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



