# DevConnect API — Lab 01

Completed Developer and Project modules for Spring Boot Lab 01.

## Requirements
- Java 17+
- Maven (or the included Maven wrapper)
- PostgreSQL

## Run locally
Create a PostgreSQL database (default: `devconnecta`), then configure environment variables before starting:

**PowerShell**
```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/devconnecta"
$env:DB_USERNAME="your_postgres_user"
$env:DB_PASSWORD="your_postgres_password"
.\mvnw.cmd spring-boot:run
```

**macOS/Linux**
```bash
export DB_URL="jdbc:postgresql://localhost:5432/devconnecta"
export DB_USERNAME="your_postgres_user"
export DB_PASSWORD="your_postgres_password"
./mvnw spring-boot:run
```

The project uses Hibernate `ddl-auto=update` for this lab environment. Never commit credentials.

## API endpoints

Base URL: `http://localhost:8080/api/v1`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/developers` | List developers |
| GET | `/developers/{id}` | Get developer |
| GET | `/developers/search?skill=Go` | Search developers by skill name |
| POST | `/developers` | Create developer |
| PUT | `/developers/{id}` | Replace editable developer fields |
| PATCH | `/developers/{id}` | Partially update supplied fields |
| GET | `/projects` | List projects |
| GET | `/projects/{id}` | Get project |
| GET | `/projects/search?skill=Go` | Search projects by tech-stack skill |
| GET | `/projects/developers/{id}` | Projects owned by or joined by developer |
| POST | `/projects` | Create project |
| PUT | `/projects/{id}` | Replace editable project fields |
| PATCH | `/projects/{id}` | Partially update supplied fields |

## Request examples

Developer:
```json
{
  "name": "Ada Lovelace",
  "email": "ada@example.com",
  "phoneNumber": "+919876543210",
  "bio": "Backend developer",
  "githubUrl": "https://github.com/ada",
  "linkedInUrl": "https://linkedin.com/in/ada",
  "yearsOfExperience": 2.0,
  "skillIds": []
}
```

Project:
```json
{
  "projectTitle": "Distributed Worker",
  "description": "A background job processing system",
  "githubUrl": "https://github.com/example/worker",
  "ownerDeveloperId": 1,
  "techStackIds": []
}
```

For PATCH, omitted fields and explicit `null` values are both treated as “leave unchanged” (the record DTO intentionally does not distinguish those cases). To clear nullable string fields, send an empty string. To clear a skill collection, send an empty array (`"skillIds": []` or `"techStackIds": []`). For PUT, omitted optional values are replaced with null and an omitted skill-ID list clears the skills. IDs and creation timestamps are server-managed. Related records are supplied by ID and represented in responses by bounded summaries.

## Response contracts
Developer responses contain `id`, profile fields, skill names, active project count, and timestamps.
Project responses contain `id`, title, description, GitHub URL, owner ID/name, tech-stack names, and creation timestamp.
Persistence entities are not exposed at controller boundaries.

## Verification checklist
- [ ] Create and retrieve a developer and project.
- [ ] List both resource types.
- [ ] PUT both resources and verify editable fields changed.
- [ ] PATCH one field and verify omitted fields remain unchanged.
- [ ] Search with matching and nonmatching skill names.
- [ ] Fetch projects by developer ID (owner and member relationship).
- [ ] Verify unknown developer/project/skill IDs return 404 and duplicate developer email/phone return 409.
- [ ] Restart the app and verify data persists.

## Notes
Skill IDs must refer to existing rows in the `skills` table. The starter repository does not include a skill-creation endpoint; seed skills directly in the database for testing. Run `./mvnw test` (Windows PowerShell: `.\mvnw.cmd test`) to execute tests. The Maven wrapper is configured for Maven 3.9.11. The test profile uses an in-memory H2 database so the application context test does not require a running PostgreSQL server; normal local runs still use PostgreSQL.


## Push your completed work to your own GitHub repository

Create an empty repository on GitHub (do not initialize it with a README), then run these commands from the extracted project folder:

```bash
git init
git add .
git commit -m "Complete DevConnect Lab 01"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

Replace the remote URL with your own repository URL. Do not push database passwords or other secrets. After pushing, open the repository on GitHub and confirm the latest commit and all source files are visible. Submit that repository URL using the assignment form.
