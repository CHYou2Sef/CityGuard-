# Service C: GraphQL Dashboard - Guide de Test

## 🚀 Démarrage du Service

### Prérequis
1. ✅ Service B (REST) doit être en cours d'exécution sur le port 8082
2. ✅ Base de données PostgreSQL sur le port 5433

### Démarrer Service C

**Option 1: Avec Maven**
```powershell
cd "y:\ENICar\cours\5th Sem\SOA\Work\cityguard-project\backend\service-graphql-dashboard"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.2"
mvn spring-boot:run
```

**Option 2: Avec JAR**
```powershell
java -jar target/service-graphql-dashboard-1.0.0-SNAPSHOT.jar
```

### Vérifier le Démarrage
Vous devriez voir:
```
Started DashboardServiceApplication in X seconds
Tomcat started on port 8083 (http)
```
---
## 🎨 GraphiQL - Interface de Test Intégrée

### Accès
1. Ouvrez votre navigateur
2. Allez à: **http://localhost:8083/graphiql**
3. Vous verrez une interface avec 3 panneaux:
   - **Gauche**: Écrire vos requêtes
   - **Droite**: Voir les résultats
   - **Documentation**: Explorer le schéma (cliquez sur "Docs")

### Avantages de GraphiQL
- ✅ **Auto-complétion**: Tapez Ctrl+Espace pour suggestions
- ✅ **Documentation intégrée**: Voir tous les types et requêtes
- ✅ **Validation en temps réel**: Erreurs de syntaxe surlignées
- ✅ **Historique**: Vos requêtes précédentes sont sauvegardées

---

## 📝 Exemples de Requêtes (Queries)

### 1. Obtenir Tous les Incidents

**Requête Simple:**
```graphql
query {
  incidents {
    id
    type
    description
    status
    priority
  }
}
```

**Avec Filtres:**
```graphql
query {
  incidents(governorate: TUNIS, status: REPORTED, limit: 5) {
    id
    type
    description
    location {
      city
      governorate
      fullAddress
    }
    status
    priority
    timestamps {
      createdAt
    }
  }
}
```

**Explication:**
- `governorate: TUNIS` - Filtrer par gouvernorat
- `status: REPORTED` - Seulement les incidents signalés
- `limit: 5` - Maximum 5 résultats
- Vous choisissez exactement les champs que vous voulez!

---

### 2. Obtenir un Incident Spécifique

```graphql
query {
  incident(id: "1") {
    id
    type
    description
    location {
      latitude
      longitude
      city
      governorate
    }
    reporter {
      name
      phone
      email
    }
    status
    priority
    timestamps {
      createdAt
      updatedAt
      resolvedAt
    }
  }
}
```
---

### 3. Incidents par Gouvernorat

```graphql
query {
  incidentsByGovernorate(governorate: SFAX) {
    id
    type
    description
    location {
      city
      address
    }
    priority
  }
}
```

**Gouvernorats disponibles:**
- TUNIS, SFAX, SOUSSE, BIZERTE, KAIROUAN, ARIANA, MONASTIR, etc.

---

### 4. Incidents Urgents

```graphql
query {
  urgentIncidents {
    id
    type
    description
    location {
      city
      governorate
    }
    priority
    timestamps {
      createdAt
    }
  }
}
```
---
### 5. Incidents Récents (24h)

```graphql
query {
  recentIncidents(hours: 24) {
    id
    type
    description
    location {
      city
    }
    timestamps {
      createdAt
    }
  }
}
```

**Changer la période:**
```graphql
recentIncidents(hours: 48)  # 48 heures
recentIncidents(hours: 12)  # 12 heures
```
---

### 6. Statistiques du Dashboard ⭐

```graphql
query {
  dashboardStats {
    totalIncidents
    urgentIncidents
    incidentsByStatus {
      status
      count
    }
    incidentsByGovernorate {
      governorate
      count
    }
    incidentsByType {
      type
      count
    }
    recentIncidents {
      id
      type
      location {
        city
      }
    }
  }
}
```

**Résultat attendu:**
```json
{
  "data": {
    "dashboardStats": {
      "totalIncidents": 15,
      "urgentIncidents": 3,
      "incidentsByStatus": [
        { "status": "REPORTED", "count": 10 },
        { "status": "IN_PROGRESS", "count": 3 },
        { "status": "RESOLVED", "count": 2 }
      ],
      "incidentsByGovernorate": [
        { "governorate": "TUNIS", "count": 3 },
        { "governorate": "SFAX", "count": 3 },
        ...
      ]
    }
  }
}
```
---

### 7. Information de Zonage (Service A)

```graphql
query {
  zoningInfo(locationId: "LOC-001") {
    locationId
    zoneType
    constructionYear
    flammableDbRisk
    floodRisk
    riskLevel
  }
}
```

---

## ✏️ Exemples de Mutations (Modifications)

### 1. Créer un Nouvel Incident

```graphql
mutation {
  createIncident(input: {
    type: POTHOLE
    description: "Grand nid de poule sur Avenue Habib Bourguiba"
    latitude: 36.8065
    longitude: 10.1815
    address: "Avenue Habib Bourguiba"
    governorate: TUNIS
    city: "Tunis"
    district: "Centre Ville"
    reporterName: "Ahmed Ben Salah"
    reporterPhone: "+216 20 123 456"
    reporterEmail: "ahmed@email.tn"
  }) {
    id
    type
    description
    status
    priority
    location {
      city
      governorate
    }
    timestamps {
      createdAt
    }
  }
}
```

**Types d'incidents disponibles:**
- POTHOLE, STREET_LIGHTING, WATER_LEAK, SEWAGE_ISSUE
- FIRE, ACCIDENT, VANDALISM, ILLEGAL_DUMPING
- POLLUTION, TREE_FALLEN, FLOOD, GARBAGE_COLLECTION
- STRAY_ANIMALS, NOISE_COMPLAINT

---

### 2. Mettre à Jour le Statut

```graphql
mutation {
  updateIncidentStatus(id: "1", status: IN_PROGRESS) {
    id
    status
    timestamps {
      updatedAt
    }
  }
}
```

**Statuts disponibles:**
- REPORTED (Signalé)
- IN_PROGRESS (En cours)
- RESOLVED (Résolu)
- CLOSED (Fermé)
- REJECTED (Rejeté)

---

## 🎯 Requêtes Avancées

### Requête avec Variables

**Définir la requête:**
```graphql
query GetIncidentsByCity($city: String!, $limit: Int) {
  incidents(city: $city, limit: $limit) {
    id
    type
    description
    location {
      city
    }
  }
}
```

**Variables (panneau en bas):**
```json
{
  "city": "Tunis",
  "limit": 10
}
```

---

### Requête Nommée

```graphql
query TunisDashboard {
  tunisIncidents: incidentsByGovernorate(governorate: TUNIS) {
    id
    type
    priority
  }
  
  stats: dashboardStats {
    totalIncidents
    urgentIncidents
  }
}
```

---

### Alias pour Comparer

```graphql
query {
  tunis: incidentsByGovernorate(governorate: TUNIS) {
    id
    type
  }
  
  sfax: incidentsByGovernorate(governorate: SFAX) {
    id
    type
  }
}
```
---

## 🧪 Scénarios de Test

### Test 1: Créer et Récupérer

1. **Créer un incident:**
```graphql
mutation {
  createIncident(input: {
    type: FIRE
    description: "Test incident"
    latitude: 36.8
    longitude: 10.2
    city: "Tunis"
    reporterPhone: "+216 20 999 888"
  }) {
    id
  }
}
```

2. **Récupérer l'incident créé (utilisez l'ID retourné):**
```graphql
query {
  incident(id: "16") {
    id
    type
    description
    status
  }
}
```
---

### Test 2: Workflow Complet

1. **Créer** → 2. **Lire** → 3. **Mettre à jour** → 4. **Vérifier**

```graphql
# 1. Créer
mutation {
  createIncident(input: {
    type: WATER_LEAK
    description: "Fuite d'eau importante"
    latitude: 36.8
    longitude: 10.2
    city: "Tunis"
    reporterPhone: "+216 20 123 456"
  }) {
    id
    status
  }
}

# 2. Lire
query {
  incident(id: "ID_RETOURNÉ") {
    id
    status
  }
}

# 3. Mettre à jour
mutation {
  updateIncidentStatus(id: "ID_RETOURNÉ", status: IN_PROGRESS) {
    id
    status
  }
}

# 4. Vérifier
query {
  incident(id: "ID_RETOURNÉ") {
    id
    status
    timestamps {
      updatedAt
    }
  }
}
```

---

## 🔍 Explorer le Schéma

### Dans GraphiQL

1. Cliquez sur **"Docs"** (coin supérieur droit)
2. Vous verrez:
   - **Query**: Toutes les requêtes disponibles
   - **Mutation**: Toutes les mutations disponibles
   - **Types**: Tous les types de données

3. Cliquez sur n'importe quel type pour voir ses champs

---

## ⚡ Raccourcis GraphiQL

- **Ctrl + Espace**: Auto-complétion
- **Ctrl + Enter**: Exécuter la requête
- **Ctrl + Shift + P**: Formater la requête
- **Ctrl + /**: Commenter/Décommenter

---

## 🐛 Dépannage

### Erreur: "Cannot query field..."
**Cause**: Champ inexistant dans le schéma  
**Solution**: Vérifiez l'orthographe ou consultez la documentation

### Erreur: "Variable '$x' is never used"
**Cause**: Variable définie mais non utilisée  
**Solution**: Utilisez la variable ou supprimez-la

### Erreur: "Field requires argument..."
**Cause**: Argument requis manquant  
**Solution**: Ajoutez l'argument requis (marqué avec `!` dans le schéma)

### Service ne démarre pas
**Vérifiez:**
1. Service B est en cours d'exécution (port 8082)
2. PostgreSQL est accessible (port 5433)
3. Pas d'autre service sur le port 8083

---

## 📊 Comparaison: REST vs GraphQL

### REST (Service B)
```
GET /api/incidents?governorate=TUNIS
→ Retourne TOUS les champs (over-fetching)
```

### GraphQL (Service C)
```graphql
query {
  incidents(governorate: TUNIS) {
    id
    type
  }
}
→ Retourne SEULEMENT id et type (exact)
```

**Avantage GraphQL**: Vous contrôlez exactement ce que vous recevez!

---

## 🎓 Exercices Pratiques

### Exercice 1: Filtrage Multiple
Créez une requête qui récupère:
- Incidents de TUNIS
- Statut REPORTED
- Limite de 3
- Seulement les champs: id, type, description

<details>
<summary>Solution</summary>

```graphql
query {
  incidents(governorate: TUNIS, status: REPORTED, limit: 3) {
    id
    type
    description
  }
}
```
</details>

---

### Exercice 2: Dashboard Personnalisé
Créez un dashboard qui affiche:
- Total des incidents
- Incidents urgents
- 5 incidents les plus récents avec ville

<details>
<summary>Solution</summary>

```graphql
query {
  dashboardStats {
    totalIncidents
    urgentIncidents
    recentIncidents {
      id
      type
      location {
        city
      }
    }
  }
}
```
</details>

---

## 📚 Ressources

- **GraphiQL**: http://localhost:8083/graphiql
- **Endpoint GraphQL**: http://localhost:8083/graphql
- **Documentation Schéma**: Cliquez sur "Docs" dans GraphiQL

---

## ✅ Checklist de Test

- [ ] Service démarre sans erreur
- [ ] GraphiQL accessible
- [ ] Requête `incidents` fonctionne
- [ ] Filtres fonctionnent (governorate, city, etc.)
- [ ] `dashboardStats` retourne des données
- [ ] Mutation `createIncident` fonctionne
- [ ] Mutation `updateIncidentStatus` fonctionne
- [ ] Auto-complétion fonctionne dans GraphiQL
- [ ] Documentation accessible dans GraphiQL

---

**Bon test! 🚀**
