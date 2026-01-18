# PA02: SQL Injection — Unsichere Implementierung

> ⚠️ **WARNUNG:** Dieses Projekt enthält absichtlich unsicheren Code und dient ausschließlich zu Lernzwecken!

##  Projektübersicht

| Attribut | Wert |
|----------|------|
| **Hochschule** | HTW Berlin |
| **Modul** | Informationssicherheit |
| **Semester** | 5 |
| **Projektaufgabe** | PA02 — SQL Injection |
| **Variante** | Unsichere Implementierung (ohne Gegenmaßnahmen) |

##  Projektziel

Dieses Projekt demonstriert verschiedene **SQL Injection Schwachstellen** in einer Webanwendung. Es dient als **"Bad Practice" Beispiel**, um zu zeigen:

- Wie SQL Injection Angriffe funktionieren
- Warum String-Konkatenation in SQL-Queries gefährlich ist
- Welche Auswirkungen unsicherer Code haben kann

##  Architektur

```
┌─────────────────┐     ┌─────────────────┐     ┌─────────────────┐
│    Frontend     │────▶│    Backend      │────▶│    Database     │
│   (Vue.js)      │     │  (Spring Boot)  │     │    (MySQL)      │
│   Port: 5174    │     │   Port: 8081    │     │   Port: 3307    │
└─────────────────┘     └─────────────────┘     └─────────────────┘
```

## 🛠️ Technologie-Stack

| Komponente | Technologie | Version |
|------------|-------------|---------|
| **Frontend** | Vue.js 3 + Vite | Node 18+ |
| **Backend** | Spring Boot | Java 17+ |
| **Datenbank** | MySQL | 8.0 |
| **Container** | Docker Compose | - |
| **API-Testing** | Postman | - |

##  Anleitung

Die vollständige Dokumentation mit Installationsanleitung, Setup und Schritt-für-Schritt Angriffs-Tutorials findest du hier:

###  [walkthrough.md](walkthrough.md)

**Inhalt:**
- Technische Voraussetzungen & Software-Installation
- Umgebung einrichten (Docker, Backend, Frontend)
- 5 verschiedene SQL Injection Angriffe
- Troubleshooting
- Fertige Postman Collection

##  Bekannte Schwachstellen

Dieses Projekt enthält **absichtlich** folgende Schwachstellen:

| Schwachstelle | Datei | Beschreibung |
|---------------|-------|--------------|
| SQL Injection (Login) | `AuthController.java` | String-Konkatenation in SELECT |
| SQL Injection (Update) | `UserController.java` | Direkte User-Input Einbettung |
| Information Disclosure | `AuthController.java` | Detaillierte Fehlermeldungen an Client |

## 📁 Projektstruktur

```
PA02_SQL_injection_insecure/
├── backend/                    # Spring Boot Backend
│   └── src/main/java/.../
│       └── controller/         # REST Controller (unsicher!)
├── frontend/                   # Vue.js Frontend
├── data/
│   ├── Images/                 # Screenshots
│   └── Postman_collection/     # Importierbare Collection
├── walkthrough.md              # 📖 Hauptanleitung
├── docker-compose.yml          # MySQL Container
└── README.md                   # Diese Datei
```

## ⚠️ Sicherheitshinweise

- ❌ **NIEMALS** in Produktionsumgebungen einsetzen
- ❌ **NIEMALS** gegen fremde Systeme verwenden
- ✅ Nur für Lernzwecke in lokaler, isolierter Umgebung

---

 *Erstellt im Rahmen des Moduls "Informationssicherheit" an der HTW Berlin.*
