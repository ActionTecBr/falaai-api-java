

# WhatsappPreviewItem


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**conversationId** | **String** | Stable id: yyyymmddhhmm-&lt;first speaker&gt;[-xN for &gt;2 speakers] |  |
|**firstAt** | **String** | Conversation start (ISO) |  |
|**lastAt** | **String** | Conversation end (ISO) |  |
|**durationMinutes** | **BigDecimal** | Conversation duration in minutes |  |
|**messages** | **Integer** | Messages in this conversation |  |
|**characters** | **Integer** | Characters of this conversation (estimate: media text is only replaced by tokens on extraction) |  |
|**media** | [**WhatsappPreviewItemMedia**](WhatsappPreviewItemMedia.md) | Media of this conversation |  |
|**credits** | [**WhatsappPreviewItemCredits**](WhatsappPreviewItemCredits.md) | Credits of this conversation |  |



