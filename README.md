# Vault

Gerenciador de senhas pessoal. A criptografia acontece no navegador e o servidor guarda só dado cifrado.

## Estrutura

- `api/`: Quarkus, pacotes `auth`, `vault` e `shared` em arquitetura hexagonal enxuta, Panache e SQLite
- `web/`: React + Vite + TypeScript
- `compose.yaml`: ambiente de desenvolvimento
- `.github/workflows/ci.yml`: build e testes das duas partes

## Desenvolvimento

```bash
docker compose up
```

- Web: http://localhost:5173 (chamadas em `/api/*` vão para a API)
- API: http://localhost:8080, health em `/q/health`

Sem Docker:

```bash
cd api && ./mvnw quarkus:dev
cd web && npm install && npm run dev
```

## Testes

```bash
cd api && ./mvnw verify
cd web && npm run lint && npm test && npm run build
```
