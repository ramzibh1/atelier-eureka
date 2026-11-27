import os
from contextlib import asynccontextmanager

import py_eureka_client.eureka_client as eureka_client
import uvicorn
from fastapi import FastAPI

APP_NAME = "notification"
PORT = int(os.getenv("PORT", "8084"))                      # Tâche 2.5 : port lu depuis l'environnement
EUREKA_SERVER = os.getenv("EUREKA_SERVER", "http://localhost:8761/eureka")  # Tâche 2.3
INSTANCE_HOST = os.getenv("INSTANCE_HOST", "127.0.0.1")


@asynccontextmanager
async def lifespan(app: FastAPI):
    # Démarrage : enregistrement dans Eureka (Tâche 2.2)
    await eureka_client.init_async(
        eureka_server=EUREKA_SERVER,
        app_name=APP_NAME,            # apparaît « NOTIFICATION » dans le dashboard
        instance_host=INSTANCE_HOST,
        instance_port=PORT,
    )
    yield
    # Arrêt : désinscription d'Eureka (Tâche 2.4)
    await eureka_client.stop_async()


app = FastAPI(title="Notification Service", lifespan=lifespan)


@app.get("/api/notifications/hello")
async def hello():
    return {
        "service": "NOTIFICATION",
        "message": "Hello from Notification service (Python / FastAPI)",
        "port": PORT,
    }


if __name__ == "__main__":
    uvicorn.run(app, host="0.0.0.0", port=PORT)
