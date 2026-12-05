# Projet DevSecOps : democyber

Pipeline CI/CD sécurisé + supervision, basé sur les TP2, TP3 et TP4.

```
push -> Gitleaks -> Maven (build + tests) -> SonarCloud -> Docker build + test
     -> DAST OWASP ZAP -> Trivy (bloque si CRITICAL/HIGH) -> push Docker Hub
     -> docker compose : app + Prometheus + Alertmanager + Grafana
```

## Contenu

| Fichier | Rôle | TP |
|---|---|---|
| `.github/workflows/ci.yml` | pipeline GitHub Actions | 2, 3 |
| `Dockerfile` | build en 2 étapes, utilisateur non-root | 2 |
| `docker-compose.yml` | app + Prometheus + Grafana | 4 |
| `monitoring/prometheus.yml` | collecte des métriques | 4 |
| `monitoring/alert-rules.yml` | 5 alertes | 4 (amélioration) |
| `monitoring/grafana/provisioning/` | source Prometheus automatique | 4 |
| `.github/workflows/ci.yml` (étapes SBOM, Trivy fs, ZAP) | **partie avancée** : SCA, SBOM, DAST | avancé |
| `monitoring/alertmanager*.yml` | **partie avancée** : envoi des alertes (Telegram) | avancé |
| `.env.example` | modèle du fichier `.env` (jamais commit) | - |

## Secrets GitHub à créer

`DOCKERHUB_USERNAME`, `DOCKERHUB_TOKEN`, `SONAR_TOKEN`, `SONAR_ORGANIZATION`, `SONAR_PROJECT_KEY`

## Lancer en local

```
cp .env.example .env        # puis modifier les valeurs
docker compose up -d --build
```

- Application : http://localhost:8080
- Prometheus : http://localhost:9090
- Alertmanager : http://localhost:9093
- Grafana : http://localhost:3001 (dashboard à importer : ID 11378)

Le guide complet étape par étape est dans le document « Projet DevSecOps ».

Demo pipeline DevSecOps
