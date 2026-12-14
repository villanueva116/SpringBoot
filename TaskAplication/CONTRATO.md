# Contrato de API: TaskTracker
 
Base URL: http://localhost:8080
Prefijo: /api/tasks
Formato: JSON (Content-Type: application/json)

# Formato de error

Todos los errores se devuelven en el siguiente formato:

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Task with id 3f6c2a1e-8b7d-4c2e-9a51-6d0f2b9e7c14 not found",
  "timestamp": "2026-12-14T13:30:00.000"
}
```

## Endpoints

## 1. crear tarea
POST /api/tasks

body:
{ "title": "prueba"}

Respuestas:
201: devuelve la tarea
400: bad request
## 2. listar tareas
GET /api/tasks

Respuestas:
200: devuelve tareas

## 3. listar tarea por id

GET /api/tasks/{id}

Respuestas:
200: devuelve tarea
404: no se encontro
## 4. completar tarea

PATCH /api/tasks/{id}/complete

Respuestas:
200: devuelve la tarea modificada
404: no se encontro
## 5. eliminar tarea

DELETE /api/tasks/{id}

Respuestas:
204: tarea eliminada sin devolver body
404: no se encontro
