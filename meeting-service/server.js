const express = require('express');
const { Eureka } = require('eureka-js-client');
const pkg = require('./package.json');

// ---------- Configuration (variables d'environnement) ----------
const APP_NAME = 'meeting';
const PORT = parseInt(process.env.PORT || '8083', 10);      // port lu depuis PORT
const HOST_NAME = process.env.HOST_NAME || 'localhost';
const IP_ADDR = process.env.IP_ADDR || '127.0.0.1';
const EUREKA_HOST = process.env.EUREKA_HOST || 'localhost';
const EUREKA_PORT = parseInt(process.env.EUREKA_PORT || '8761', 10);
const BASE_URL = `http://${HOST_NAME}:${PORT}`;

// ---------- API REST ----------
const app = express();

app.get('/api/meetings/hello', (req, res) => {
  res.json({
    service: 'MEETING',
    message: 'Hello from Meeting service (Node.js / Express)',
    port: PORT,
  });
});

// ---------- Observabilité (Tâche 1.1 et 1.2) ----------
// Santé : 200 + {"status": "UP"}
app.get('/health', (req, res) => {
  res.status(200).json({ status: 'UP' });
});

// Informations : nom et version lus dans package.json
app.get('/info', (req, res) => {
  res.json({
    name: pkg.name,
    version: pkg.version,
    description: pkg.description,
    port: PORT,
  });
});

// ---------- Client Eureka ----------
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
    // Tâche 1.3 : URL de santé et page de statut déclarées dans Eureka.
    // Le lien de l'instance dans le dashboard ouvre statusPageUrl (/info).
    healthCheckUrl: `${BASE_URL}/health`,
    statusPageUrl: `${BASE_URL}/info`,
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
  console.log(`[meeting] HTTP : ${BASE_URL}/api/meetings/hello  (santé : ${BASE_URL}/health, infos : ${BASE_URL}/info)`);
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
