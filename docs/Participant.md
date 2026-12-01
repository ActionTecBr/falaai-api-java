

# Participant


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**interlocutor** | **String** | Exact identifier as used in dialog (e.g. &#39;Interlocutor 1&#39;, &#39;Antonio&#39;) |  |
|**name** | **String** | Participant name (humanizes report, does not affect logic) |  [optional] |
|**role** | [**RoleEnum**](#RoleEnum) | Role (always EN-US token): agent (human operator), client (customer), bot (IVR/AI), agent_requester (B2B agent who requests the data), agent_custodian (B2B agent who holds/provides the data). Required for risk audit. |  |



## Enum: RoleEnum

| Name | Value |
|---- | -----|
| AGENT | &quot;agent&quot; |
| CLIENT | &quot;client&quot; |
| BOT | &quot;bot&quot; |
| AGENT_REQUESTER | &quot;agent_requester&quot; |
| AGENT_CUSTODIAN | &quot;agent_custodian&quot; |



