# sdks/java/examples - exemplos java (canonicos)

@version 1.4.0 | criado: 15/10/2026 18:49 | atualizado: 01/12/2026 01:49

## O que e
Os 7 exemplos java (.java) - 4 endpoints + 3 variantes do WhatsApp - EXPORTADOS DA LANDING PAGE (fonte unica
de verdade). Nunca editados a mao.

## Fonte unica de verdade
- FalaAI_landing/lib/sandbox-examples.ts -> SANDBOX_EXAMPLES[<endpoint>].java
- que INTERPOLA FalaAI_landing/lib/sandbox-json-example.ts (SANDBOX_JSON_EXAMPLE = dados reais).

## Script (ferramenta)
_generate_java_examples.mjs (prefixo _ = ferramenta, nao exemplo)

| Comando                                      | Acao                                                      |
|----------------------------------------------|-----------------------------------------------------------|
| node _generate_java_examples.mjs             | Exporta (escreve os java a partir da landing + README)     |
| node _generate_java_examples.mjs --check     | Verifica (compara java x landing; exit 1 se divergir)      |

- Roda de QUALQUER pasta (resolve a landing pelo proprio caminho).
- Pre-requisito: Node (v22+).
- NUNCA edite os java nem este README a mao: edite a landing e reexecute o script.

## Ordem obrigatoria (regra)
1. Altere a FONTE (landing / SANDBOX_JSON_EXAMPLE).
2. Valide o cURL primeiro:  node _generate_java_examples.mjs --check   (exit 0 = ok)
3. So depois espelhe nas linguagens.
4. Cadeia integrada no pipeline: scripts/regenerate_all.py (T11) exporta via node.

## Relatorio da ultima execucao
| Data | Modo | Resultado |
|------|------|-----------|
| 01/12/2026 01:49 | exportacao | OK - 7 exemplos java exportados da landing. |

| Arquivo | Endpoint | Status | Gerado em |
|---------|----------|--------|-----------|
| HealthExample.java | GET  /v1/health | exportado (483 chars) | 01/12/2026 01:49 |
| TranscribeExample.java | POST /v1/audio/transcriptions | exportado (994 chars) | 01/12/2026 01:49 |
| DiagnoseExample.java | POST /v1/analyze/diagnostic | exportado (5146 chars) | 01/12/2026 01:49 |
| AuditExample.java | POST /v1/analyze/riskAudit | exportado (3969 chars) | 01/12/2026 01:49 |
| WhatsappExample_preview.java | POST /v1/whatsapp/extractConversations | exportado (1336 chars) | 01/12/2026 01:49 |
| WhatsappExample_periodo.java | POST /v1/whatsapp/extractConversations | exportado (1339 chars) | 01/12/2026 01:49 |
| WhatsappExample_janelas.java | POST /v1/whatsapp/extractConversations | exportado (1453 chars) | 01/12/2026 01:49 |

## Datas
- Criacao:     15/10/2026 18:49
- Atualizacao: 01/12/2026 01:49

Gerado automaticamente por _generate_java_examples.mjs - NAO edite a mao.
