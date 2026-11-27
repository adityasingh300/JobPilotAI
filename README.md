# 🚀 JobPilotAI — Enterprise Job Application Tracker & AI Career Copilot

<p align="center">
  <img src="src/main/resources/images/icon.png" width="120" alt="JobPilotAI Logo" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white"/>
  <img src="https://img.shields.io/badge/JavaFX-21-0082C8?style=for-the-badge&logo=java&logoColor=white"/>
  <img src="https://img.shields.io/badge/SQLite-003B57?style=for-the-badge&logo=sqlite&logoColor=white"/>
  <img src="https://img.shields.io/badge/Apache_POI-D22128?style=for-the-badge&logo=apache&logoColor=white"/>
  <img src="https://img.shields.io/badge/Playwright-2EAD33?style=for-the-badge&logo=playwright&logoColor=white"/>
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white"/>
  <img src="https://img.shields.io/badge/License-MIT-brightgreen?style=for-the-badge"/>
</p>

<p align="center">
  <strong>JobPilotAI</strong> is a desktop application built with <strong>Java 21 + JavaFX 21</strong> for tracking job applications, scoring resume-to-JD compatibility, generating cover letters &amp; Excel reports, automating Easy Apply workflows via Playwright, and monitoring activity logs — backed locally by SQLite with full offline fallback support.
</p>

---

## ✨ Features

| Feature | Description |
|---|---|
| 🎨 **Multi-Theme UI** | Dark, Light, Blue, Midnight, Ocean, Emerald, and ProBlue CSS themes with smooth switching. |
| 📋 **Application CRUD & History** | Add, edit, search, filter, import/export CSV, and manage job applications with status badges. |
| 🤖 **AI Copilot (Gemini + Groq + Offline Fallback)** | Extract structured resume/JD data, rotate API keys automatically, or fall back seamlessly to deterministic local scoring. |
| 📊 **Match Engine** | Computes resume-vs-JD compatibility scores via LLM or built-in keyword-overlap heuristics (`MatchEngine.calculateOfflineMatch`). |
| ✉️ **Cover Letter Generator** | Generates tailored cover letters and exports formatted `.docx` documents via Apache POI. |
| 📈 **Excel Reports** | One-click Manual, Hourly, and Final `.xlsx` reports with styled headers, status colours, and metadata sheets. |
| 🌐 **Browser Automation** | Playwright-based LinkedIn search and Easy Apply queue workflow with session persistence and verification handling. |
| 🔔 **Notifications & Logs** | Native system tray alerts, daily rotating log files, in-app log viewer, and encrypted credential storage. |
| 🧪 **JUnit 5 Test Suite** | Unit tests covering `JobApplication`, `AppConfig`, `ApplicationService` validation, and `MatchEngine` offline scoring. |

---

## 🏗️ Architecture

```
JobPilotAI/
├── src/main/java/com/jobpilotai/
│   ├── app/            # MainApp (JavaFX Application) + AppLauncher
│   ├── ai/             # AiClient (Gemini & Groq key rotation + offline fallback)
│   ├── automation/     # Playwright BrowserManager, QueueService, LinkedIn strategies
│   ├── config/         # AppConfig (constants), PathConfig (filesystem paths)
│   ├── controller/     # FXML controllers (Dashboard, Applications, AI, Analytics, Settings...)
│   ├── coverletter/    # CoverLetterGenerator (AI + Apache POI DOCX export)
│   ├── database/       # DatabaseManager & SQLite schema migrations
│   ├── excel/          # ExcelReportGenerator (Apache POI .xlsx)
│   ├── export/         # CSVExporter & CSVImporter
│   ├── matching/       # MatchEngine (AI + local offline keyword overlap scorer)
│   ├── model/          # JobApplication, Report, LogEntry, SavedSession, UserProfile
│   ├── repository/     # PreparedStatement DAO layer
│   ├── security/       # EncryptionService (API keys & webhook URLs)
│   ├── service/        # Business logic services
│   ├── themes/         # ThemeEngine
│   └── viewmodel/      # Observable JavaFX ViewModels
├── src/main/resources/
│   ├── css/            # 8 stylesheets (base, dark, light, blue, emerald, midnight, ocean, problue)
│   ├── fxml/           # 15 JavaFX FXML views
│   └── images/         # Application icons
├── src/test/java/      # JUnit 5 unit test suite
├── .env.example        # Optional integration environment reference
├── pom.xml             # Maven build configuration (Java 21, JavaFX 21, JUnit 5)
└── LICENSE             # MIT License
```

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Java 21 (LTS) |
| **Desktop UI** | JavaFX 21 + FXML + CSS |
| **Build & Dependencies** | Apache Maven 3.9+ |
| **Database** | SQLite (`sqlite-jdbc` 3.45.1.0) |
| **AI & NLP** | Google Gemini API / Groq API + Offline Heuristic Engine |
| **Automation** | Microsoft Playwright for Java 1.41.0 |
| **Documents & Reports** | Apache POI 5.2.5 (`.xlsx`, `.docx`) & Apache PDFBox 3.0.2 |
| **JSON** | Jackson Databind 2.17.1 |
| **Testing** | JUnit Jupiter 5.11.0 |

---

## 🚀 Getting Started

### Prerequisites

- **JDK 21+** (Eclipse Temurin / OpenJDK recommended)
- **Apache Maven 3.9+**
- **OS:** Windows 10 / 11 (64-bit) — also runs on macOS/Linux for core tracking & AI tools

### 1 — Clone the Repository

```bash
git clone https://github.com/adityasingh300/JobPilotAI.git
cd JobPilotAI
```

### 2 — Compile & Run Tests

```bash
mvn test
```

### 3 — Launch the Desktop Application

```bash
mvn javafx:run
```

### 4 — Package as an Executable Fat JAR

```bash
mvn clean package
java -jar target/JobPilotAI-1.0.0.jar
```

---

## 🔧 Key Upgrades

- **Resilient `AiClient` Key Rotation & Security**: Switched Gemini key transmission from URL query params to the `x-goog-api-key` header, added 30s request timeouts, fixed JSON error detection so failed Gemini keys properly rotate to backup keys / Groq, and upgraded `offlineFallback` with useful deterministic templates.
- **Deterministic Offline `MatchEngine`**: Added `MatchEngine.calculateOfflineMatch()` token-overlap scorer so compatibility scoring works offline with zero API keys.
- **Domain Model Integrity**: Added `id`-based `equals`/`hashCode` on `JobApplication` and centralized author metadata in `AppConfig`.
- **Unit Test Suite**: Added JUnit 5 tests (`JobApplicationTest`, `AppConfigTest`, `ApplicationServiceValidationTest`, `MatchEngineTest`).

---

## 🗂️ My Other Projects

| Project | Description |
|---|---|
| [AI YouTube Assistant](https://github.com/adityasingh300/AI-YouTube-Assistant) | Chat with any YouTube video using hybrid RAG |
| [AI Research Assistant](https://github.com/adityasingh300/AI-Research-Assistant) | Multi-document RAG research tool |
| [DocChatAI](https://github.com/adityasingh300/DocChatAI) | Chat with PDFs, Word docs, and Markdown files |
| [ElectroRec AI](https://github.com/adityasingh300/Ecommerce-Recommender) | AI product recommendations for e-commerce |
| [ShopSense AI](https://github.com/adityasingh300/Ecommerce-product-recommendation-system) | Personalised shopping recommendation engine |
| [Chatter](https://github.com/adityasingh300/chatter) | Real-time full-stack chat application |
| [Airline Booking System](https://github.com/adityasingh300/Airline_Booking_Reservation_System) | Microservices airline reservation backend |
| [Startup Software](https://github.com/adityasingh300/Startup-Software) | Next.js 13 & Tailwind CSS startup/SaaS template |

---

## 👨‍💻 Author

<table>
  <tr>
    <td align="center" width="140">
      <strong>Aditya Kumar</strong><br/>
      <sub>Full-Stack &amp; AI/ML Engineer</sub>
    </td>
    <td>
      <ul>
        <li>🎓 B.Tech Computer Science</li>
        <li>🤖 Passionate about AI, ML, LLM agents, and scalable software systems</li>
        <li>🛠️ Experienced with Java, Python, TypeScript, Spring Boot, JavaFX, Next.js, FastAPI</li>
        <li>☁️ Cloud-native enthusiast — Docker, Kubernetes, GCP</li>
      </ul>
      <p>
        <a href="https://www.linkedin.com/in/aditya-kumar6/">
          <img src="https://img.shields.io/badge/LinkedIn-aditya--kumar6-0A66C2?style=flat-square&logo=linkedin&logoColor=white"/>
        </a>
        &nbsp;
        <a href="https://github.com/adityasingh300">
          <img src="https://img.shields.io/badge/GitHub-adityasingh300-181717?style=flat-square&logo=github&logoColor=white"/>
        </a>
      </p>
    </td>
  </tr>
</table>

---

## 📄 License

```text
MIT License

Copyright (c) 2026 Aditya Kumar

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

<p align="center">Made with ❤️ in India &nbsp;|&nbsp; <a href="https://www.linkedin.com/in/aditya-kumar6/">Connect on LinkedIn</a></p>
