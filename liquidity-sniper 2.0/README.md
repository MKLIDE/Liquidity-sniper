# Liquidity Sniper

A real-time liquidity monitoring and alerting application designed to track cryptocurrency market liquidity and provide actionable alerts.

---

## Project Structure

liquidity-sniper/
├── src/
│ └── main/
│ ├── java/
│ │ └── com/
│ │ └── sniper/
│ │ ├── LiquiditySniperApplication.java
│ │ ├── config/
│ │ │ └── AzureConfig.java (optional)
│ │ ├── controller/
│ │ │ ├── LiquidityController.java
│ │ │ └── PageController.java
│ │ ├── service/
│ │ │ ├── LiquiditySniperService.java
│ │ │ ├── AzureEventHubService.java
│ │ │ ├── WebSocketDataService.java
│ │ │ ├── ForexPollingService.java
│ │ │ └── AlertEngineService.java
│ │ └── backtest/
│ │ └── BacktestingService.java
│ └── resources/
│ ├── static/
│ │ ├── styles.css
│ │ └── app.js
│ └── templates/
│ └── index.html
├── target/
├── Dockerfile
├── pom.xml
├── .env
└── docker-compose.yml
---

## Features

- Real-time liquidity data tracking from Binance WebSocket streams
- Forex polling for cross-market insights
- Alert engine to notify of significant liquidity events
- Backtesting capabilities for strategy validation
- Basic frontend dashboard for monitoring

---

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.6+
- Docker & Docker Compose (optional, for containerized deployment)

### Running Locally

1. Clone the repository:

```bash
git clone https://github.com/MKLIDE/liquidity-sniper.git
cd liquidity-sniper
Build the project:

mvn clean install
Run the application:

mvn spring-boot:run
Access the dashboard at http://localhost:8080

Running with Docker Compose
Ensure .env file is configured with your environment variables.

Run:
docker-compose up --build
Open http://localhost:8080 to access the app.

API Endpoints
Basic REST API endpoints are available through the LiquidityController for:

Fetching liquidity data

Triggering alerts

Other service interactions

(Check the controller class for detailed endpoints.)

Contributing
Currently, this project is not open for modifications by external contributors to protect the core logic and intellectual property. However, you can access and study the source code freely.

License
This project is licensed under the Creative Commons Attribution-NonCommercial-NoDerivatives 4.0 International License (CC BY-NC-ND 4.0).

You are free to view and share the project but cannot use it commercially, modify it, or distribute derivative works without explicit permission.

Please see the [LICENSE](./LICENSE) file for full details.

Contact
For inquiries or requests for permission to modify or use the project commercially, please contact:

Motlwang Makotoko
Email: motlwang7makotoko@gmail.com
GitHub: MKLIDE

Thank you for checking out Liquidity Sniper!