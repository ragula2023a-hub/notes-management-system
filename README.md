# Notes Management System (Plain Java Maven Project)

This is a plain Java microservice project for a **Notes Management System**.
It supports:
- Create note
- Read note(s)
- Update note
- Delete note
- JUnit testing
- Jenkins CI/CD
- Docker deployment
- Kubernetes deployment

## API Endpoints

- `POST /api/notes`
- `GET /api/notes`
- `GET /api/notes/{id}`
- `PUT /api/notes/{id}`
- `DELETE /api/notes/{id}`

## Run locally

```bash
mvn clean test package
java -jar target/notes-management-system-1.0.0-jar-with-dependencies.jar
```

Open:

```text
http://localhost:8080/api/notes
```

## Sample requests

Create note:

```bash
curl -X POST http://localhost:8080/api/notes -H "Content-Type: application/json" -d "{\"title\":\"My Note\",\"content\":\"Hello\"}"
```

Get all notes:

```bash
curl http://localhost:8080/api/notes
```

Update note:

```bash
curl -X PUT http://localhost:8080/api/notes/1 -H "Content-Type: application/json" -d "{\"title\":\"Updated\",\"content\":\"Updated content\"}"
```

Delete note:

```bash
curl -X DELETE http://localhost:8080/api/notes/1
```

## Docker

```bash
mvn clean package

docker build -t notes-management-system:latest .
docker run -d -p 8083:8080 --name notes-management-container notes-management-system:latest
```

Open:

```text
http://localhost:8083/api/notes
```

## Kubernetes

```bash
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml
kubectl get pods
kubectl get svc
```

Open:

```text
http://localhost:30083/api/notes
```
