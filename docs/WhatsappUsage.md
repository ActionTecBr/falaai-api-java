

# WhatsappUsage


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**conversations** | **Integer** | Number of conversations returned |  |
|**characters** | **Integer** | Total characters across conversations |  |
|**expressions** | **Integer** | Chargeable expression occurrences (figurinha+GIF+emoji); 0 quando expression&#x3D;false |  |
|**expressionsFigurinha** | **Integer** | Figurinha occurrences (cobra 0.8 cada quando expression&#x3D;true) |  |
|**expressionsGif** | **Integer** | GIF occurrences (cobra 0.8 cada quando expression&#x3D;true) |  |
|**expressionsEmoji** | **Integer** | Emoji occurrences (cobra 0.5 cada quando expression&#x3D;true) |  |
|**voiceNotes** | **Integer** | Voice notes (PTT) resolved to text |  |
|**conversationCredits** | **BigDecimal** | Credits for conversations (0.8 each) |  |
|**expressionCredits** | **BigDecimal** | Credits for expressions (figurinha 0.8 / GIF 0.8 / emoji 0.5) |  |
|**audioCredits** | **BigDecimal** | Credits for transcribed voice seconds (1.6 per second, piso 5 s so quando ha audio; 0 quando voice_note&#x3D;false) |  |
|**creditsConsumed** | **BigDecimal** | Total credits &#x3D; round(conversation_credits + expression_credits + audio_credits, 2) |  |
|**processingMs** | **Integer** | Total processing time in milliseconds |  |



