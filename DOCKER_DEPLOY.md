# 🐳 Docker Deployment Guide — Job Portal

## Prerequisites (you said these are already installed ✅)
- Docker Desktop for Windows — if not yet: https://www.docker.com/products/docker-desktop/
- That's all you need! Java, Maven, Node are handled inside the containers.

---

## ▶️ Deploy in 3 Commands

Open **PowerShell** or **CMD** in the project root folder (where `docker-compose.yml` is):

```powershell
# 1. Build all images and start all 3 containers
docker-compose up --build

# That's it! First run takes ~3-5 minutes to download images and build.
```

Once you see `Started SpringBootJobPortalAppApplication` in the logs:

| Service     | URL                                      |
|-------------|------------------------------------------|
| 🌐 Frontend  | http://localhost                         |
| ⚙️ Backend API | http://localhost:8080/job-posts        |
| 📖 Swagger UI | http://localhost:8080/swagger-ui.html  |
| 🗄️ MySQL     | localhost:3306 (user: root / pw: jobportal123) |

---

## 🛑 Stop Everything
```powershell
docker-compose down
```

## 🔄 Restart Without Rebuilding
```powershell
docker-compose up
```

## 🔄 Force Rebuild (after code changes)
```powershell
docker-compose up --build
```

## 🗑️ Remove Everything Including DB Data
```powershell
docker-compose down -v
```

---

## 🔑 Change the MySQL Password

Edit `docker-compose.yml` and change these 3 lines to match:
```yaml
MYSQL_ROOT_PASSWORD: your_new_password
SPRING_DATASOURCE_PASSWORD: your_new_password
```
(The `MYSQL_ROOT_PASSWORD` and `SPRING_DATASOURCE_PASSWORD` must always match.)

---

## 🐛 Troubleshooting

| Problem | Fix |
|---------|-----|
| `docker-compose` not found | Use `docker compose` (space, no hyphen) in newer Docker Desktop |
| Backend fails to start with DB error | MySQL wasn't ready yet — run `docker-compose up` again |
| Port 80 already in use | Change `"80:80"` to `"8081:80"` in docker-compose.yml |
| Port 3306 already in use | You have local MySQL running — stop it or change to `"3307:3306"` |

---

## 📁 File Structure Added
```
job-portal-mysql/
├── docker-compose.yml          ← orchestrates all 3 services
├── backend/
│   ├── Dockerfile              ← builds Spring Boot JAR in container
│   └── .dockerignore
└── frontend/
    ├── Dockerfile              ← builds React + serves via Nginx
    ├── nginx.conf              ← SPA routing + backend proxy
    └── .dockerignore
```
