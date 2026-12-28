# fincore-plsql-spring-reconciliation
DB-centric Spring Boot 3 &amp; Oracle PL/SQL engine featuring SimpleJdbcCall, FOR UPDATE locking, Packages, Audit Triggers &amp; Bulk processing.
 # 🏦 FinCore-PL: Enterprise Collection & Accounting Reconciliation Engine
# 🏦 FinCore-PL: Kurumsal Tahsilat ve Muhasebe Mutabakat Motoru

![Area](https://img.shields.io/badge/Area-Enterprise%20Backend-blue)
![Database](https://img.shields.io/badge/Database-Oracle%20PL%2FSQL-red)
![Framework](https://img.shields.io/badge/Framework-Spring%20Boot%203.x-brightgreen)
![Integration](https://img.shields.io/badge/Integration-SimpleJdbcCall-orange)
![Domain](https://img.shields.io/badge/Domain-FinTech%20%26%20Banking-purple)

---

## 🇬🇧 English Documentation

### 📌 Summary
**FinCore-PL** is an enterprise-grade financial transaction and end-of-day reconciliation engine designed specifically for Oracle-centric banking and consulting environments. Instead of pulling heavy data sets into the Java application layer, this architecture delegates critical business logic, row-level locking, commission calculation, and atomic transfers directly to **Oracle PL/SQL Packages & Stored Procedures**, using **Spring Boot** strictly for REST API orchestration and connection pooling.

### 🚨 Problem Statement
In traditional ORM-heavy (JPA/Hibernate) Java applications, handling high-volume financial transactions often leads to:
* **Excessive Network Latency:** Pulling millions of rows into the JVM memory for processing and pushing them back.
* **Concurrency & Race Conditions:** Risk of double-spending or inconsistent balances when multiple requests hit the same account simultaneously.
* **Fragmented Auditability:** Business rules scattered across application code rather than being enforced centrally at the database layer.

### 💡 Solution Approach
FinCore-PL solves these bottlenecks by shifting the heavy lifting to the **Database Layer**:
* **DB-Centric Execution:** Core transfer logic runs inside compiled Oracle PL/SQL Packages (`PKG_TRANSFER_YONETIMI`), drastically reducing network round-trips.
* **Strict Concurrency Control:** Uses `SELECT ... FOR UPDATE` row-level locking inside PL/SQL to prevent race conditions.
* **Bulk Processing:** End-of-day batch reconciliations utilize `CURSOR`, `BULK COLLECT`, and `FORALL` for high-throughput execution.
* **Clean Integration:** Spring Boot communicates with PL/SQL via `SimpleJdbcCall` (Spring JDBC), capturing custom `OUT` parameters and mapping Oracle exceptions (`ORA-20001+`) to clean REST HTTP responses.

### 🎯 Goals & Objectives
* **Goal:** To build a production-ready, high-performance, and auditable financial reconciliation system following enterprise Oracle consulting standards.
* **Objectives:**
  1. Design a normalized relational schema with strict integrity constraints (PK, FK, CHECK, Indexes).
  2. Encapsulate financial business rules within modular PL/SQL Packages, Procedures, Functions, and Triggers.
  3. Integrate Spring Boot 3.x with Oracle Database Free / XE using HikariCP and `SimpleJdbcCall`.
  4. Implement automated audit logging and custom exception handling across both DB and API layers.

### 🗺️ Comprehensive Methodology & Roadmap
| Phase | Focus Area | Key Deliverables |
| :--- | :--- | :--- |
| **Phase 1** | **Infrastructure & Schema** | Dockerized Oracle DB Free/XE, DDL scripts (`MUSTERI`, `HESAPLAR`, `ISLEMLER`, `ISLEM_LOG`), Sequences & Indexes. |
| **Phase 2** | **PL/SQL Core Engine** | `PKG_TRANSFER_YONETIMI` (Spec & Body), `FOR UPDATE` locking, Commission Function, Audit Trigger, `BULK COLLECT` Batch Job. |
| **Phase 3** | **Spring Boot Orchestration** | REST API, `SimpleJdbcCall` Repository, HikariCP tuning, `@RestControllerAdvice` for `ORA-20xxx` errors, Swagger/OpenAPI. |
| **Phase 4** | **QA & Consulting Polish** | Integration tests, execution plan checks, sample seed data (`init.sql`), architectural diagrams. |

### 🚀 Key Features
* **Atomic Money Transfers:** Guaranteed `COMMIT`/`ROLLBACK` transaction integrity within PL/SQL.
* **Custom Error Handling:** Business exceptions raised via `RAISE_APPLICATION_ERROR` and gracefully mapped to HTTP `400`/`409` JSON responses in Java.
* **Automated Audit Trail:** `AFTER UPDATE` triggers automatically record balance changes (old vs. new values) without Java intervention.
* **High-Speed Batch Reconciliation:** End-of-day settlement engine powered by Oracle Bulk Binding (`FORALL`).
* **Interactive API Docs:** Built-in Swagger UI for instant endpoint testing.

---

## 🇹🇷 Dokümantasyon

### 📌 Özet
**FinCore-PL**, özellikle Oracle odaklı bankacılık, finans ve teknoloji danışmanlığı ekosistemleri için tasarlanmış kurumsal düzeyde bir tahsilat ve gün sonu muhasebe mutabakat motorudur. Veriyi Java uygulama katmanına çekip bellekte işlemek yerine; kritik iş mantığını, satır kilitleme (row-level locking), komisyon hesaplama ve atomik para transferi işlemlerini doğrudan **Oracle PL/SQL Package ve Stored Procedure** katmanına devreder. **Spring Boot** ise yalnızca REST API orkestrasyonu ve bağlantı havuzu (Connection Pool) yönetimi için kullanılır.

### 🚨 Sorun Kaynağı
Klasik ORM (JPA/Hibernate) ağırlıklı Java projelerinde yüksek hacimli finansal işlemler yürütülürken şu sorunlar ortaya çıkar:
* **Ağ Gecikmesi (Network Latency):** Milyonlarca satır verinin işlenmek üzere JVM belleğine çekilip tekrar veritabanına gönderilmesi.
* **Eşzamanlılık ve Yarış Durumu (Race Condition):** Aynı hesaba aynı anda gelen birden fazla işlemde çift harcama veya bakiye tutarsızlığı riski.
* **Dağınık Denetim (Audit) Yapısı:** İş kurallarının uygulama koduna dağılması nedeniyle veritabanı seviyesinde merkezi bütünlüğün sağlanamaması.

### 💡 Çözüm Şekli
FinCore-PL bu darboğazları iş yükünü **Veritabanı Katmanına (DB-Centric)** kaydırarak çözer:
* **Veritabanı Merkezli Çalışma:** Transfer ve mutabakat mantığı derlenmiş Oracle PL/SQL paketlerinde (`PKG_TRANSFER_YONETIMI`) çalışır; ağ trafiği en aza iner.
* **Katı Eşzamanlılık Kontrolü:** Yarış durumlarını önlemek için PL/SQL içinde `SELECT ... FOR UPDATE` ile satır bazlı kilitleme uygulanır.
* **Toplu Veri İşleme (Bulk Processing):** Gün sonu mutabakatları yüksek performans için `CURSOR`, `BULK COLLECT` ve `FORALL` yapılarıyla koşturulur.
* **Temiz Entegrasyon:** Spring Boot, PL/SQL prosedürleriyle `SimpleJdbcCall` üzerinden konuşur; `OUT` parametrelerini ve özel Oracle hata kodlarını (`ORA-20001+`) yakalayıp anlamlı HTTP yanıtlarına dönüştürür.

### 🎯 Hedef ve Amaç
* **Hedef:** Kurumsal Oracle danışmanlığı standartlarına uygun, yüksek performanslı, denetlenebilir ve hataya dayanıklı bir finansal mutabakat sistemi geliştirmek.
* **Amaç:**
  1. Katı veri bütünlüğü kısıtlarına (PK, FK, CHECK, Index) sahip normalize edilmiş bir ilişkisel veritabanı şeması kurmak.
  2. Finansal iş kurallarını modüler PL/SQL Package, Procedure, Function ve Trigger yapılarında toplamak.
  3. Spring Boot 3.x uygulamasını HikariCP ve `SimpleJdbcCall` ile Oracle Database Free / XE'ye bağlamak.
  4. Hem veritabanı hem de API katmanında otomatik denetim kaydı (audit log) ve özel hata yönetimi kurmak.

### 🗺️ Kapsamlı Yöntem ve Yol Haritası
| Faz | Odak Alanı | Temel Çıktılar |
| :--- | :--- | :--- |
| **Faz 1** | **Altyapı ve Şema** | Docker üzerinde Oracle DB Free/XE, DDL scriptleri (`MUSTERI`, `HESAPLAR`, `ISLEMLER`, `ISLEM_LOG`), Sequence ve Index yapıları. |
| **Faz 2** | **PL/SQL Çekirdek Motoru** | `PKG_TRANSFER_YONETIMI` (Spec & Body), `FOR UPDATE` kilitleme, Komisyon Fonksiyonu, Audit Trigger, `BULK COLLECT` Batch Prosedürü. |
| **Faz 3** | **Spring Boot Orkestrasyonu** | REST API, `SimpleJdbcCall` Repository, HikariCP ayarları, `ORA-20xxx` için `@RestControllerAdvice`, Swagger/OpenAPI. |
| **Faz 4** | **Kalite ve Vitrin** | Entegrasyon testleri, örnek veri (`init.sql`), performans/execution plan kontrolleri ve mimari dokümantasyon. |

### 🚀 Temel Nitelikler
* **Atomik Para Transferleri:** PL/SQL içinde garanti altına alınmış `COMMIT`/`ROLLBACK` işlem bütünlüğü.
* **Özel Hata Yönetimi:** `RAISE_APPLICATION_ERROR` ile fırlatılan iş kurallarının Java tarafında HTTP `400`/`409` JSON yanıtlarına çevrilmesi.
* **Otomatik Denetim İzi (Audit Trail):** Bakiye değişikliklerinin (eski/yeni değer) Java müdahalesi olmadan `AFTER UPDATE` trigger'ları ile kaydedilmesi.
* **Yüksek Hızlı Gün Sonu Motoru:** Oracle Bulk Binding (`FORALL`) destekli toplu mutabakat yapısı.
* **İnteraktif API Dokümantasyonu:** Anlık test için entegre Swagger UI arayüzü.

---

## 🛠️ Tech Stack / Teknoloji Yığını
* **Backend:** Java 21, Spring Boot 3.x, Spring JDBC (`SimpleJdbcCall`), Maven
* **Database:** Oracle Database 23ai Free / 21c XE, PL/SQL
* **Tools:** Docker, DBeaver / Oracle SQL Developer, Swagger (OpenAPI 3), Git

---
*Developed as a portfolio showcase demonstrating enterprise Oracle PL/SQL & Spring Boot integration.*
