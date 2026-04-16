# gym-management-reservation-project

This repository contains my graduation project: a gym reservation management system built with `Vue 3 + Spring Boot 3 + MySQL 8`.

The goal of this project is straightforward:
- let members book classes and equipment in one place
- give administrators a practical dashboard to manage daily operations

## What Is Included

### Member Side
- Register and sign in
- Browse classes and reserve class slots
- Reserve equipment by date and time range
- View and cancel personal bookings
- Check announcements

### Admin Side
- Manage classes
- Manage equipment (including image path)
- Publish and delete announcements
- Enable or disable member accounts
- View class booking and equipment booking ledgers
- View high-level metrics in the dashboard

## Tech Stack

- Frontend: Vue 3, Vue Router, Axios, Vite
- Backend: Spring Boot 3, Spring Web, Spring Data JPA, Jakarta Validation
- Database: MySQL 8

## Project Structure

```text
gym-management-reservation-project/
  backend/
  frontend/
  docs/mysql-init.sql
  .mvn/settings.xml
  README.md
```

## Database Setup

1. Start MySQL 8.
2. Run [`docs/mysql-init.sql`](docs/mysql-init.sql).
3. If needed, update [`backend/src/main/resources/application.yml`](backend/src/main/resources/application.yml) with your own MySQL account.

Current default config:
- Database: `gym_booking`
- Port: `3306`
- Username: `root`
- Password: `root`

## Run Backend

```powershell
mvn -s .mvn/settings.xml -f backend/pom.xml spring-boot:run
```

Backend address: `http://localhost:8080`

## Run Frontend

Install dependencies:

```powershell
npm.cmd install --prefix frontend --cache .npm-cache
```

Start dev server:

```powershell
npm.cmd run dev --prefix frontend --cache .npm-cache
```

Frontend address: `http://localhost:5173`

## Build Verification

Backend package:

```powershell
mvn -q -s .mvn/settings.xml -DskipTests package -f backend/pom.xml
```

Frontend build:

```powershell
npm.cmd run build --prefix frontend --cache .npm-cache
```

## Notes For Thesis Delivery

For an enhanced defense/demo version, you can extend this project with:
- JWT + Spring Security
- Search/filter/pagination for admin lists
- ECharts-based analytics
- ER diagram and use-case diagram documents
