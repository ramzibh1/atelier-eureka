import os
from contextlib import asynccontextmanager

import py_eureka_client.eureka_client as eureka_client
import uvicorn
from fastapi import FastAPI

APP_NAME = "notification"
APP_VERSION = "1.0.0"
PORT = int(os.getenv("PORT", "8084"))                      # port lu depuis l'environnement
EUREKA_SERVER = os.getenv("EUREKA_SERVER", "http://localhost:8761/eureka")
INSTANCE_HOST = os.getenv("INSTANCE_HOST", "127.0.0.1")
BASE_URL = f"http://{INSTANCE_HOST}:{PORT}"


@asynccontextmanager
async def lifespan(app: FastAPI):
    # Démarrage : enregistrement dans Eureka
    await eureka_client.init_async(
        eureka_server=EUREKA_SERVER,
        app_name=APP_NAME,            # apparaît « NOTIFICATION » dans le dashboard
        instance_host=INSTANCE_HOST,
        instance_port=PORT,
        # Tâche 2.2 : URL de santé et page de statut déclarées dans Eureka.
        # Le lien de l'instance dans le dashboard ouvre status_page_url (/info).
        health_check_url=f"{BASE_URL}/health",
        status_page_url=f"{BASE_URL}/info",
    )
    yield
    # Arrêt : désinscription d'Eureka
    await eureka_client.stop_async()


app = FastAPI(title="Notification Service", version=APP_VERSION, lifespan=lifespan)


@app.get("/api/notifications/hello")
async def hello():
    return {
        "service": "NOTIFICATION",
        "message": "Hello from Notification service (Python / FastAPI)",
        "port": PORT,
    }


# ---------- Observabilité (Tâche 2.1) ----------
@app.get("/health")
async def health():
    return {"status": "UP"}


@app.get("/info")
async def info():
    return {
        "name": APP_NAME,
        "version": app.version,
        "description": "Microservice de notifications (Python / FastAPI)",
        "port": PORT,
    }


if __name__ == "__main__":
    uvicorn.run(app, host="0.0.0.0", port=PORT)
