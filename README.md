# Estratégia do Milênio

Aplicativo Android para registrar eventos de uma partida e acompanhar uma pontuação estatística durante os primeiros 20 minutos do primeiro tempo.

## Pontuação configurada

| Evento | Pontos |
|---|---:|
| Ação na Pequena Área | +0,75 |
| Chutes ao Gol | +0,50 |
| Cruzamentos | +0,25 |
| Escanteios | +0,25 |
| Faltas | -0,25 |
| Cartão Amarelo | -0,50 |
| Cartão Vermelho | -10,00 |

Cada toque registra uma ocorrência com o tempo do cronômetro. A pontuação é calculada automaticamente pela soma dos eventos.

## Gerar o APK

O GitHub Actions executa a compilação a cada envio para a branch `main` e também pode ser iniciado manualmente em **Actions → Build Android APK → Run workflow**. Quando terminar, baixe o artefato `estrategia-do-milenio-debug`.

## Observação

Esta primeira versão é um protótipo local: os eventos ficam na memória enquanto o aplicativo está aberto. Persistência, edição/exclusão de eventos, estatísticas por partida e integração com fontes de dados ao vivo ainda não foram adicionadas.
