

# WhatsappMeta


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**_file** | **String** | Uploaded file name |  |
|**chatTxt** | **String** | chat.txt entry name inside the export |  |
|**format** | **String** | Detected format: Android | iOS |  |
|**dateFormat** | **String** | Date order used |  |
|**timezone** | **String** | Timezone informed |  |
|**start** | **String** | Window start (ISO) |  |
|**end** | **String** | Window end (ISO) |  |
|**gapMinutes** | **BigDecimal** | Gap used to split conversations |  |
|**minMessages** | **Integer** | Minimum messages per conversation |  |
|**turns** | **Integer** | Total parsed turns |  |
|**systemLines** | **Integer** | System lines ignored |  |
|**conversationsTotal** | **Integer** | Conversations before window filter |  |
|**conversationsInWindow** | **Integer** | Conversations overlapping the window |  |
|**monologuesDropped** | **Integer** | Single-speaker conversations dropped |  |
|**conversationsSelected** | **Integer** | Final conversations returned |  |
|**voiceNote** | **Boolean** | Voice/video medias were transcribed |  |
|**expression** | **Boolean** | Visual expressions were described |  |
|**windows** | **Integer** | Explicit windows used (0 &#x3D; simple start/end range) |  |



