# Sistema de Historial de Pacientes

## Requisitos
- Java 21 (la aplicación fue compilada con Java 21)
- PostgreSQL

## Cómo ejecutar la aplicación
1. Asegúrate de tener Java 21 instalado
2. Configura PostgreSQL según application.properties
3. Ejecuta desde la línea de comandos:
   ```
   cd d:\historial
   .\mvnw.cmd spring-boot:run
   ```

## Endpoints disponibles
- GET /api/pacientes - Obtener todos los pacientes
- GET /api/pacientes/{id} - Obtener paciente por ID
- GET /api/pacientes/nombre/{nombre} - Buscar pacientes por nombre
- GET /api/pacientes/apellido/{apellido} - Buscar pacientes por apellido
- GET /api/pacientes/ordenar-por-apellido - Obtener pacientes ordenados por apellido
- POST /api/pacientes - Crear nuevo paciente
- PUT /api/pacientes/{id} - Actualizar paciente existente
- DELETE /api/pacientes/{id} - Eliminar paciente

## Nota importante
La aplicación requiere Java 21 para ejecutarse correctamente. Si estás usando Java 17, necesitarás recompilar el proyecto.