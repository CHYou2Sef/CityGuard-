# CityGuard - Guide de Démarrage Complet

## 📋 Ordre de Démarrage Recommandé

Pour garantir le bon fonctionnement de tous les services, suivez cet ordre :

1.  **PostgreSQL** (Port 5433) - Base de données requise
2.  **Service A** (SOAP - Port 8081)
3.  **Service B** (REST - Port 8082)
4.  **Service C** (GraphQL - Port 8083) - Dépend de A et B
5.  **Service D** (gRPC - Port 9094)
6.  **API Gateway** (Port 8888) - Point d'entrée unique

---

## 🚀 Guide de Démarrage Étape par Étape

Vous aurez besoin de **6 terminaux** ouverts.

### ÉTAPE 1: Démarrer PostgreSQL

**Terminal 1:**
```powershell
cd "y:\ENICar\cours\5th Sem\SOA\Work\cityguard-project\deployment"
docker-compose up
```

**Vérification:**
```powershell
netstat -ano | findstr :5433
```

---

### ÉTAPE 2: Démarrer Service A (SOAP)

**Terminal 2:**
```powershell
cd "y:\ENICar\cours\5th Sem\SOA\Work\cityguard-project\backend\service-soap-heritage"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.2"
mvn spring-boot:run
```
**URL:** `http://localhost:8081/ws/zoning.wsdl`

---

### ÉTAPE 3: Démarrer Service B (REST)

**Terminal 3:**
```powershell
cd "y:\ENICar\cours\5th Sem\SOA\Work\cityguard-project\backend\service-rest-reporting"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.2"
mvn spring-boot:run
```
**URL:** `http://localhost:8082/api/incidents`

---

### ÉTAPE 4: Démarrer Service C (GraphQL)

**Terminal 4:**
```powershell
cd "y:\ENICar\cours\5th Sem\SOA\Work\cityguard-project\backend\service-graphql-dashboard"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.2"
mvn spring-boot:run
```
**GraphiQL:** `http://localhost:8083/graphiql`

---

### ÉTAPE 5: Démarrer Service D (gRPC)

**Terminal 5:**
```powershell
cd "y:\ENICar\cours\5th Sem\SOA\Work\cityguard-project\backend\service-grpc-dispatch"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.2"
mvn spring-boot:run
```
**Port:** 9094 (gRPC)

---

### ÉTAPE 6: Démarrer API Gateway

**Terminal 6:**
```powershell
cd "y:\ENICar\cours\5th Sem\SOA\Work\cityguard-project\backend\api-gateway"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.2"
mvn spring-boot:run
```
**URL:** `http://localhost:8888`

---

## ✅ Vérification Complète

Une fois tous les services démarrés, vérifiez les ports :

```powershell
netstat -ano | findstr ":5433 :8081 :8082 :8083 :9094 :8888"
```

### Architecture Finale

```
┌────────────────────────────────────────────────────────┐
│                      Client                            │
└─────────────────────────┬──────────────────────────────┘
                          ↓
┌────────────────────────────────────────────────────────┐
│                 API Gateway (8888)                     │
└────┬──────────────┬───────────────┬────────────────┬───┘
     │              │               │                │
     ↓              ↓               ↓                ↓
┌─────────┐    ┌─────────┐    ┌─────────┐    ┌──────────────┐
│ Service │    │ Service │    │ Service │    │   Service    │
│ A (SOAP)│    │ B (REST)│    │ C (GQL) │    │   D (gRPC)   │
│  8081   │    │  8082   │    │  8083   │    │    9094      │
└────┬────┘    └────┬────┘    └────┬────┘    └──────┬───────┘
     │              │              │                │
     └──────────────┼──────────────┴────────────────┘
                    ↓
┌────────────────────────────────────────────────────────┐
│                PostgreSQL (5433)                       │
└────────────────────────────────────────────────────────┘
```
