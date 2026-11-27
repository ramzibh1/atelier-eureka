const express = require('express');
const { Eureka } = require('eureka-js-client');

// ---------- Configuration (variables d'environnement) ----------
const APP_NAME = 'meeting';
const PORT = parseInt(process.env.PORT || '8083', 10);      // Tâche 1.3 : port lu depuis PORT
const HOST_NAME = process.env.HOST_NAME || 'localhost';
const IP_ADDR = process.env.IP_ADDR || '127.0.0.1';
const EUREKA_HOST = process.env.EUREKA_HOST || 'localhost';
const EUREKA_PORT = parseInt(process.env.EUREKA_PORT || '8761', 10);

// ---------- API REST ----------
const app = express();

app.get('/api/meetings/hello', (req, res) => {
  res.json({
    service: 'MEETING',
    message: 'Hello from Meeting service (Node.js / Express)',
    port: PORT,
  });
});

// ---------- Client Eureka (Tâche 1.1 et 1.2) ----------
const eurekaClient = new Eureka({
  instance: {
    app: APP_NAME,                                   // apparaît « MEETING » dans le dashboard
    // instanceId unique par instance : sans lui, deux instances lancées sur la
    // même machine s'écraseraient mutuellement dans le registre.
    instanceId: `${HOST_NAME}:${APP_NAME}:${PORT}`,
    hostName: HOST_NAME,
    ipAddr: IP_ADDR,
    port: { $: PORT, '@enabled': true },
    vipAddress: APP_NAME,
    statusPageUrl: `http://${HOST_NAME}:${PORT}/api/meetings/hello`,
    dataCenterInfo: {
      '@class': 'com.netflix.appinfo.InstanceInfo$DefaultDataCenterInfo',
      name: 'MyOwn',
    },
  },
  eureka: {
    host: EUREKA_HOST,
    port: EUREKA_PORT,
    servicePath: '/eureka/apps/',
    maxRetries: 10,
    requestRetryDelay: 2000,
  },
});

const server = app.listen(PORT, () => {
  console.log(`[meeting] HTTP : http://localhost:${PORT}/api/meetings/hello`);
  eurekaClient.start((error) => {
    console.log(
      error
        ? `[meeting] Échec de l'enregistrement Eureka : ${error}`
        : '[meeting] Enregistré dans Eureka sous le nom MEETING'
    );
  });
});

// ---------- Arrêt propre : se désinscrire d'Eureka ----------
function shutdown() {
  console.log('[meeting] Arrêt : désinscription d\'Eureka...');
  setTimeout(() => process.exit(0), 5000).unref();   // garde-fou
  eurekaClient.stop(() => server.close(() => process.exit(0)));
}
process.on('SIGINT', shutdown);
process.on('SIGTERM', shutdown);
