

# DiagnosticParticipant


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**interlocutor** | **String** | Exact speaker label from the dialog (e.g. &#39;Speaker 1&#39;) |  |
|**name** | **String** | Participant name (optional) |  [optional] |
|**role** | [**RoleEnum**](#RoleEnum) | Role (always EN-US token): agent | client | bot | agent_requester | agent_custodian (optional — omit/empty when unknown) |  [optional] |



## Enum: RoleEnum

| Name | Value |
|---- | -----|
| AGENT | &quot;agent&quot; |
| CLIENT | &quot;client&quot; |
| BOT | &quot;bot&quot; |
| AGENT_REQUESTER | &quot;agent_requester&quot; |
| AGENT_CUSTODIAN | &quot;agent_custodian&quot; |



