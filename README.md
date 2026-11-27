# Atelier « Eureka Server » — AWD

## Faite par

- Ramzi Ben Hmida

## Architecture

Tous les microservices s'enregistrent auprès du même serveur Eureka et se retrouvent grâce à leur nom.

| Microservice  | Technologie          | Port | Nom dans Eureka |
|---------------|----------------------|------|-----------------|
| Eureka Server | Spring Boot          | 8761 | –               |
| Candidat      | Spring Boot + H2     | 8081 | CANDIDAT        |
| Job           | Spring Boot + MySQL  | 8082 | JOB             |
| Candidature   | Spring Boot + MySQL  | 8085 | CANDIDATURE     |
| Meeting       | Node.js / Express    | 8083 | MEETING         |
| Notification  | Python / FastAPI     | 8084 | NOTIFICATION    |

## Structure du dépôt

```
eureka-server/          Partie 1 : serveur Eureka (Spring Boot)
spring-clients/         Partie 2 : extraits à fusionner dans Candidat / Job / Candidature
meeting-service/        Partie 3 : Node.js / Express + eureka-js-client
notification-service/   Partie 3 : Python / FastAPI + py-eureka-client
docs/                   Captures d'écran
```
(Ajouter à la racine les dossiers `candidat/`, `job/` et `candidature/` avec le code des microservices Spring.)

## Lancement (dans cet ordre)

1. **Eureka** : `cd eureka-server && mvn spring-boot:run` → http://localhost:8761
2. **Candidat / Job / Candidature** : depuis IntelliJ (ou `mvn spring-boot:run`)
3. **Meeting** :
   ```
   cd meeting-service
   npm install
   npm start
   ```
   2e instance : `PORT=8093 npm start` (PowerShell : `$env:PORT=8093; npm start` — cmd : `set "PORT=8093" && npm start`)
4. **Notification** :
   ```
   cd notification-service
   python -m venv .venv
   .venv\Scripts\activate          (Linux/macOS : source .venv/bin/activate)
   pip install -r requirements.txt
   python main.py
   ```
   2e instance : `PORT=8094 python main.py` (PowerShell : `$env:PORT=8094; python main.py`)

## Vérification

- Dashboard : http://localhost:8761
- http://localhost:8083/api/meetings/hello
- http://localhost:8084/api/notifications/hello

## Capture du dashboard Eureka

![Dashboard Eureka](docs/eureka-dashboard.png)
