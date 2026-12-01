

# ParticipantDiagnostic


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**interlocutor** | **String** | Exact speaker label from the dialog (e.g. &#39;Speaker 1&#39;) |  |
|**role** | [**RoleEnum**](#RoleEnum) | Role (always EN-US token): agent | client | bot | agent_requester | agent_custodian (null when not informed/inferred) |  [optional] |
|**name** | **String** | Participant name if mentioned in the dialogue |  [optional] |
|**confidence** | **String** | high | medium | low |  [optional] |
|**source** | **String** | Role source (input/inferred) |  [optional] |
|**evidence** | **String** | Primeira evidencia valida (compatibilidade; no timestamps) |  [optional] |
|**evidences** | **List&lt;String&gt;** | Ate 3 evidencias literais discriminantes do papel |  [optional] |



## Enum: RoleEnum

| Name | Value |
|---- | -----|
| AGENT | &quot;agent&quot; |
| CLIENT | &quot;client&quot; |
| BOT | &quot;bot&quot; |
| AGENT_REQUESTER | &quot;agent_requester&quot; |
| AGENT_CUSTODIAN | &quot;agent_custodian&quot; |



