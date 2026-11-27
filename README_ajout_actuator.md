Dépendance `spring-boot-starter-actuator` ajoutée aux `pom.xml` de Candidat et Job. Configuration dans `application.properties` :
`management.endpoints.web.exposure.include=health,info,metrics,loggers`, `management.endpoint.health.show-details=always`, `eureka.client.healthcheck.enabled=true`, `management.info.env.enabled=true` et les propriétés `info.app.*`.

`/actuator/info` de Candidat :

![/actuator/info de Candidat](docs/actuator-info-candidat.png)

### Partie 2 : santé de Job et panne de la base MySQL

`/actuator/health` de Job avec MySQL démarré :

![health Job UP](docs/actuator-health-job-up.png)

MySQL arrêté, `/actuator/health` de Job passe à DOWN (HTTP 503) :

![health Job DOWN](docs/actuator-health-job-down.png)

Dashboard Eureka : JOB est DOWN :

![Eureka Job DOWN](docs/eureka-job-down.png)

Après redémarrage de MySQL, JOB repasse UP.

### `/actuator/metrics` (Candidat)

| Question | Réponse |
|---|---|
| Nombre de requêtes HTTP traitées (COUNT de `http.server.requests`) | 15 requêtes |
| Durée de la requête la plus lente (MAX) | 1,88 s (1.8810023 secondes) |
| Résultat de `http.server.requests?tag=status:200` | 15 |

![metrics Candidat](docs/actuator-metrics-candidat.png)

### Niveaux de logs (`/actuator/loggers`) et HealthIndicator personnalisé

- Niveau de `com.example.candidat` passé en DEBUG puis remis à la normale sans redémarrage.
- `JobsHealthIndicator` (classe `com.example.job.JobsHealthIndicator`) : composant `jobs` visible dans `/actuator/health` de Job.

### Partie 5 : santé de Meeting (Node.js) et Notification (Python)

- Meeting : routes `GET /health` et `GET /info` (nom et version lus dans `package.json`), `healthCheckUrl` et `statusPageUrl` déclarées dans `eureka-js-client`.
- Notification : routes `GET /health` et `GET /info`, paramètres `health_check_url` et `status_page_url` de `py-eureka-client`.

![info Meeting](docs/meeting-info.png)

![registre NOTIFICATION](docs/notification-registre.png)

### Dashboard Eureka final

![Dashboard Eureka](docs/eureka-dashboard-actuator.png)
