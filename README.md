# Loan Decision Maker

A simple application, that evaluates loan applications and returns a decision and the maximum approved loan amount.

The project is based on Spring Boot backend and simple frontend solution.

The initial structure of the project was generated using Spring Initializr (https://start.spring.io).

---

## Design Decisions

- **Adjusted loan period display**  
  The backend always returns a loan period, but the frontend displays it only if it differs from the user’s requested period.  
  This keeps the UI clean while still making it clear when the system had to adjust the loan period to find a valid offer.

- **Debt checking**  
  Debt is handled in the controller layer before calling the decision engine, because it is a hard rejection rule.

- **Mock database**  
  Personal codes and credit modifiers are hardcoded in a mock database, as the task allows it to simulating external registries.

- **First valid period strategy**  
  If the requested period does not allow a valid loan, the system searches for the next longer period that does.  
  It returns the first period that produces a valid loan amount.

- **Frontend + backend validation**  
  Input constraints (loan amount and period) are validated both in the frontend (for better user experience) and in the backend (to ensure data integrity).

---

## Rules:

- If a person has debt → **decision = negative**, amount = 0
- If creditScore < 1 → requested amount is not approved
- The engine returns the **maximum possible loan amount**
- If no valid loan is possible for the selected period, a longer period is evaluated

---

## Constraints:

- Loan amount: **2000 € – 10000 €**
- Loan period: **12 – 60 months**

---

## Tech Stack

- Java 21
- Spring Boot
- Maven
- HTML, JavaScript
- Docker, Docker Compose

---

## Running the Application with Docker

> **Note:**
>  - Make sure Docker is installed and running.
>  - Port 8080 must be free before running the application or change it in docker-compose.yml file.

### 1. Clone the repository
```
git clone https://github.com/spaceminx/loan-decision-maker.git
```

```
cd loan-decision-maker
```

### 2. Build and run the application

```
docker compose up --build
```

### 3. Open the application

Open in browser:
- http://localhost:8080/


