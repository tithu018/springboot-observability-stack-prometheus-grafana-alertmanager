# 🚀 End-to-End Spring Boot Observability Stack using Prometheus, Grafana & Alertmanager

A containerized observability platform built using Spring Boot, Prometheus, Grafana, Node Exporter, and Alertmanager, implementing centralized metrics collection, real-time visualization, infrastructure monitoring, and automated email alerting.

The project demonstrates modern DevOps and Site Reliability Engineering (SRE) practices by integrating application monitoring and infrastructure monitoring into a unified solution using Docker Compose.

## 📖 Overview

This project implements a complete metrics-based observability pipeline capable of monitoring infrastructure and applications in real time.

The stack provides:

- Infrastructure Monitoring
- Application Performance Monitoring
- Custom Business Metrics
- Real-Time Dashboards
- Automated Email Alerting
- Failure Detection & Recovery Monitoring
- Secure Credential Management
- Persistent Monitoring Data Storage

The solution follows production-inspired monitoring practices commonly used in cloud-native environments.

## 🏗️ Architecture

![System Architecture](Spring%20Boot%20Observability%20Architecture%20Diagram.png)

## ⚙️ Technology Stack

| Category | Technologies |
|---|---|
| Programming Language | Java 17 |
| Backend Framework | Spring Boot |
| Application Monitoring | Spring Boot Actuator |
| Metrics Instrumentation | Micrometer |
| Monitoring | Prometheus |
| Visualization | Grafana |
| Infrastructure Monitoring | Node Exporter |
| Alerting | Alertmanager |
| Notifications | Gmail SMTP |
| Containerization | Docker |
| Container Management | Docker Compose |
| Query Language | PromQL |
| Build Tool | Maven |
| Security | Docker Secrets, TLS |

## 🏛️ Infrastructure

The environment consists of five containerized services connected through a dedicated Docker bridge network.

| Service | Purpose |
|---|---|
| Spring Boot | Order Management REST API |
| Prometheus | Metrics Collection & Storage |
| Grafana | Visualization & Dashboards |
| Node Exporter | Infrastructure Metrics |
| Alertmanager | Alert Management & Email Notifications |

Persistent Docker volumes are used to retain monitoring data, Grafana dashboards, and Alertmanager state across container restarts.

## 📊 Metrics Collection

Prometheus continuously collects metrics from:

- Spring Boot Actuator
- Micrometer
- Node Exporter
- Prometheus Internal Metrics
- Alertmanager Internal Metrics

Metrics include:

- CPU Usage
- Memory Usage
- Disk Usage
- Network Traffic
- JVM Heap Memory
- JVM Thread Count
- HTTP Request Rate
- HTTP Error Rate
- Average Response Time
- P95 Response Latency
- Application Availability
- Application Uptime

All collected metrics are stored in the Prometheus Time-Series Database (TSDB).

## 🖥️ Application Monitoring

A Spring Boot-based Order Management REST API exposes application metrics through Spring Boot Actuator and Micrometer.

Available endpoints include:

- `/api/orders`
- `/api/orders/{id}`
- `/api/orders/slow`
- `/api/orders/error`
- `/actuator/health`
- `/actuator/metrics`
- `/actuator/prometheus`

Application metrics are automatically scraped by Prometheus and visualized in Grafana.

## 📉 Custom Business Metrics

Custom metrics are implemented using Micrometer to monitor business-level operations.

| Metric | Type | Purpose |
|---|---|---|
| `orders_total` | Counter | Total Orders Created |
| `orders_active` | Gauge | Current Stored Orders |
| `orders_processing_seconds` | Timer | Order Processing Duration |

These metrics provide visibility into business operations alongside system and application performance.

## 📈 Dashboards

Two dedicated Grafana dashboards were created for application and infrastructure monitoring.

### 🟢 Application Monitoring Dashboard

- Application Availability
- HTTP Request Rate
- HTTP Error Rate
- Average Response Time
- P95 Response Latency
- JVM Memory Usage
- JVM Thread Monitoring
- Process CPU Utilization
- Custom Business Metrics
- Application Uptime

### 🔵 Infrastructure Monitoring Dashboard

- System CPU Utilization
- CPU Core Count
- Memory Usage
- Available Memory
- Disk Utilization
- Network Receive Traffic
- Network Transmit Traffic
- System Uptime
- Node Exporter Availability

## 🚨 Alerting

Prometheus alert rules are configured to detect application failures and infrastructure anomalies.

Implemented alert rules include:

| Alert Rule | Severity |
|---|---|
| ApplicationDown | 🔴 Critical |
| NodeExporterDown | 🔴 Critical |
| HighErrorRate | 🔴 Critical |
| HighLatency | 🟡 Warning |
| HighCPUUsage | 🟡 Warning |
| HighMemoryUsage | 🟡 Warning |
| HighDiskUsage | 🟡 Warning |

Alertmanager handles:

- Alert Grouping
- Alert Deduplication
- Alert Routing
- Alert Silencing
- Notification Delivery
- Recovery Notifications

Alerts are routed to Gmail through SMTP for automated incident notification.

## 📧 Email Notifications

The notification system integrates Alertmanager with Gmail SMTP.

Features include:

- Automated Incident Notifications
- Application Failure Alerts
- Infrastructure Failure Alerts
- Resource Utilization Alerts
- Repeated Alert Notifications
- Automated Recovery Notifications

🔴 **Firing Notification:** Triggered when an alert condition remains active for the configured duration.

🟢 **Resolved Notification:** Triggered when a previously firing alert condition is resolved.

## 🔐 Security & Credential Management

The project incorporates security practices for protecting sensitive credentials.

- Docker Compose Secrets
- Gmail App Password Authentication
- TLS-Encrypted SMTP Communication
- Dedicated Docker Bridge Network
- Localhost-Bound Service Ports
- Sensitive File Exclusion
- Separation of Credentials from Source Code

SMTP credentials are stored in a private secret file rather than hardcoded into configuration files.

## 🧪 Failure Simulation

Several controlled failure scenarios are included to validate the monitoring and alerting pipeline.

Examples include:

- Spring Boot Application Failure
- Node Exporter Failure
- HTTP 500 Error Simulation
- High Response Latency
- Custom Metric Changes
- Alert Silencing
- Application Recovery
- Infrastructure Recovery
- Monitoring Data Persistence

These scenarios demonstrate automated failure detection, alert generation, notification delivery, and service recovery.

## 🔄 Observability Workflow

### Metrics Collection & Visualization

```text
Spring Boot Application       Node Exporter
          │                        │
          ▼                        ▼
Actuator + Micrometer     Infrastructure Metrics
          │                        │
          └───────────┬────────────┘
                      ▼
                Prometheus
                      │
                      ▼
             Time-Series Storage
                      │
                      ▼
              Grafana Dashboards
```

### Alerting & Notification Pipeline

```text
Prometheus
     │
     ▼
Alert Rule Evaluation
     │
     ▼
Alertmanager
     │
     ▼
Gmail SMTP
     │
     ▼
Email Notifications
```

### Recovery Workflow

```text
Service Recovery
      │
      ▼
Prometheus
      │
      ▼
Alert Resolved
      │
      ▼
Alertmanager
      │
      ▼
Recovery Email
```

## 🚀 Key Features

- End-to-End Metrics-Based Observability
- Spring Boot Application Monitoring
- Infrastructure Monitoring
- Custom Prometheus Metrics
- Actuator & Micrometer Integration
- PromQL Queries
- Real-Time Grafana Dashboards
- JVM Performance Monitoring
- P95 Latency Monitoring
- Automated Email Alerting
- Alert Grouping & Deduplication
- Alert Silencing
- Failure Simulation
- Automated Recovery Notifications
- Docker Compose Deployment
- Persistent Monitoring Data
- Secure Credential Management

## 📚 Key Learning Outcomes

Through this project, I gained hands-on experience with:

- Site Reliability Engineering (SRE)
- DevOps & Observability
- Prometheus
- Grafana
- PromQL
- Node Exporter
- Alertmanager
- Spring Boot Actuator
- Micrometer Instrumentation
- Custom Business Metrics
- Application Performance Monitoring
- Infrastructure Monitoring
- SMTP Email Integration
- Docker Networking
- Docker Volumes
- Docker Secrets
- Incident Detection & Recovery

## 🛠️ Challenges Faced

- Configuring Prometheus Scrape Targets
- Docker Container Networking
- Implementing Custom Micrometer Metrics
- Writing PromQL Queries
- Calculating HTTP Error Rates
- Histogram-Based Latency Calculation
- Grafana Dashboard Design
- Prometheus Alert Rule Configuration
- Alertmanager Integration
- Alert Silencing Configuration
- Secure SMTP Credential Management
- Monitoring Data Persistence
- Alert Rule Debugging

## ⚠️ Current Scope

The project runs in a local Docker Compose environment. Application data is stored in memory, and Node Exporter monitors the Linux environment within Docker Desktop rather than the complete native Windows host.

The current implementation focuses on metrics, visualization, and alerting.

## 🔮 Future Improvements

- AWS EC2 Deployment
- Kubernetes Monitoring
- Centralized Logging with Grafana Loki
- Grafana Alloy Integration
- Grafana Tempo for Distributed Tracing
- OpenTelemetry Integration
- PostgreSQL Monitoring
- Container Monitoring with cAdvisor
- Terraform Deployment
- Automated Grafana Provisioning
- CI/CD Pipeline Integration
- High Availability Prometheus
- Long-Term Metrics Storage
- Slack & PagerDuty Integration

## 👨‍💻 Author

**Tithurshan**

Aspiring Software Engineer

Backend Development | DevOps | Cloud Computing | Site Reliability Engineering (SRE)

---

⭐ If you found this project useful, consider giving it a Star!
