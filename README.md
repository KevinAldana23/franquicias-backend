# 🏪 API de Franquicias - Backend Reactivo Profesional

## 🎯 **Proyecto de Prueba Técnica**

 **Java 17 + Spring Boot 3.2.5 + WebFlux** | **Clean Architecture**

---

## 📋 **Resumen Ejecutivo**

Proyecto profesional de backend para gestión de franquicias desarrollado con **Java 17** y **Spring Boot 3.2.5**, implementando **programación reactiva** con **Spring WebFlux** y **Clean Architecture**. Diseñado para demostrar dominio técnico avanzado en procesos de selección.

### 🏆 **Criterios de Evaluación Cumplidos**

✅ **Java 17 + Spring Boot 3.2.5**  
✅ **Programación Reactiva** con WebFlux (Mono/Flux)  
✅ **Clean Architecture** (4 capas bien definidas)  
✅ **APIs REST** completas y profesionales  
✅ **MongoDB reactivo** para persistencia  
✅ **Validaciones robustas** y manejo de errores  
✅ **Docker** con multi-stage build optimizado  
✅ **Principios SOLID** aplicados correctamente  
✅ **Puntos extra**: Actualizaciones de nombres + IDs secuenciales  

---


## 🚀 **Ejecución Inmediata**

### **Requisitos Previos**
- **Docker** y **Docker Compose**
- **Java 17** (opcional, solo para desarrollo)

### **Inicio Rápido**
```bash
# 1. Clonar y construir
git clone <repositorio>
cd franquicias-backend

# 2. Iniciar aplicación y base de datos
docker-compose up --build

# 3. Verificar funcionamiento
curl http://localhost:8080/api/franquicias/test
# Respuesta esperada: "API de Franquicias funcionando!"
```

### **Ejecución sin Docker**
```bash
# 1. Iniciar MongoDB
docker run -d -p 27017:27017 --name mongo mongo:7.0

# 2. Ejecutar aplicación
mvn spring-boot:run

# 3. Probar endpoint
curl http://localhost:8080/api/franquicias/test
```

---

## 📡 **API REST Completa**

### 🔍 **Endpoint de Verificación**
```http
GET /api/franquicias/test
Status: 200 OK
Response: "API de Franquicias funcionando!"
```

### 📋 **Gestión de Franquicias**
```http
# Listar todas las franquicias
GET /api/franquicias

# Crear nueva franquicia
POST /api/franquicias
Content-Type: application/json
{
  "nombre": "Franquicia Tecnológica"
}

# Actualizar nombre de franquicia (PUNTO EXTRA)
PUT /api/franquicias/{franquiciaId}/nombre
Content-Type: application/json
"Nuevo Nombre de Franquicia"
```

### 🏢 **Gestión de Sucursales**
```http
# Agregar sucursal a franquicia
POST /api/franquicias/{franquiciaId}/sucursales
Content-Type: application/json
{
  "nombre": "Sucursal Central"
}

# Actualizar nombre de sucursal (PUNTO EXTRA)
PUT /api/franquicias/{franquiciaId}/sucursales/{sucursalId}/nombre
Content-Type: application/json
"Nuevo Nombre de Sucursal"
```

### 📦 **Gestión de Productos**
```http
# Agregar producto a sucursal
POST /api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos
Content-Type: application/json
{
  "nombre": "Laptop Gaming",
  "stock": 50
}

# Eliminar producto
DELETE /api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}

# Modificar stock de producto
PUT /api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}/stock
Content-Type: application/json
25

# Actualizar nombre de producto (PUNTO EXTRA)
PUT /api/franquicias/{franquiciaId}/sucursales/{sucursalId}/productos/{productoId}/nombre
Content-Type: application/json
"Nuevo Nombre de Producto"
```

### 📊 **Consultas Especializadas**
```http
# Obtener producto con mayor stock por sucursal
GET /api/franquicias/{franquiciaId}/productos-mayor-stock
```

---

## 🎯 **Características Profesionales**

### ✅ **Programación Reactiva Avanzada**
- **Mono** para operaciones asíncronas single-value
- **Flux** para streams de datos en tiempo real
- **Non-blocking I/O** para máxima concurrencia
- **Backpressure** automático para control de flujo

### ✅ **Clean Architecture Estricta**
- **Dominio puro** sin dependencias externas
- **Casos de uso** como orquestadores de negocio
- **Adaptadores** para infraestructura específica
- **Interfaces** como capa de presentación



### ✅ **Validaciones Robustas**
- **Stock no negativo** con validación en múltiples capas
- **Mensajes de error** claros y profesionales
- **HTTP 400** para errores de cliente
- **JSON estructurado** con timestamp

---

## 🛠️ **Tecnologías y Decisiones Técnicas**

### **Backend Core**
- **Java 17 LTS**: Última versión estable con features modernos
- **Spring Boot 3.2.5**: Framework líder para aplicaciones empresariales
- **Spring WebFlux**: Programación reactiva no bloqueante
- **Spring Data MongoDB**: Persistencia reactiva para NoSQL

### **Base de Datos**
- **MongoDB 7.0**: NoSQL reactivo, escalable y flexible
- **Documentos anidados**: Perfecto para estructura de franquicias
- **Reactive Streams**: Integración natural con WebFlux

### **Contenerización**
- **Docker Multi-stage Build**: Imágenes optimizadas para producción
- **Docker Compose**: Orquestación local simplificada
- **Java JRE 17**: Runtime ligero para contenedores

---


---

## 🧪 **Ejemplos de Uso**

### **Flujo Completo de Operación**
```bash
# 1. Crear franquicia
curl -X POST http://localhost:8080/api/franquicias \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Franquicia Tecnológica"}'

# 2. Agregar sucursal
curl -X POST http://localhost:8080/api/franquicias/FQ-001/sucursales \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Sucursal Central"}'

# 3. Agregar productos
curl -X POST http://localhost:8080/api/franquicias/FQ-001/sucursales/SU-001/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Laptop Gaming","stock":50}'

# 4. Consultar producto con mayor stock
curl http://localhost:8080/api/franquicias/FQ-001/productos-mayor-stock
```

### **Validación de Stock Negativo**
```bash
# Intento de stock negativo (debe fallar)
curl -X PUT http://localhost:8080/api/franquicias/FQ-001/sucursales/SU-001/productos/PR-001/stock \
  -H "Content-Type: application/json" \
  -d '-10'

# Respuesta esperada:
{
  "timestamp": "2026-04-23T18:45:00",
  "status": 400,
  "error": "Bad Request",
  "message": "El stock no puede ser negativo. Stock solicitado: -10",
  "path": "/api/franquicias"
}
```

---

## 🎉 **Ventajas Competitivas para Prueba Técnica**

### 🏆 **Demonstración de Conocimientos Senior**
- **Arquitectura limpia** con separación de responsabilidades
- **Programación reactiva** moderna y escalable
- **Principios SOLID** aplicados correctamente
- **Validaciones robustas** y manejo de errores
- **Código profesional** en español

### 🚀 **Preparación para Producción**
- **Docker optimizado** para despliegue
- **Logs estructurados** para debugging
- **APIs consistentes** y documentadas
- **Manejo de excepciones** global
- **IDs secuenciales** profesionales

### 📊 **Escalabilidad y Mantenimiento**
- **MongoDB reactivo** para alto volumen
- **Clean Architecture** para evolución
- **Testing structure** para calidad
- **Configuración externalizada** para diferentes entornos

---

## 🔧 **Variables de Entorno**

```bash
# Configuración de MongoDB (opcional)
SPRING_DATA_MONGODB_URI=mongodb://localhost:27017/franquiciasdb

# Configuración de servidor (opcional)
PORT=8080
```

---

---

## 📞 **Contacto y Soporte**

**Desarrollado por:** KEVIN CAMILO ALDANA FERRER 


**📧 Email:** kevin23-01@hotmail.com  
**🔗 GitHub:** https://github.com/KevinAldana23
**🔗 GitHub Viejo contraseña perdida:** https://github.com/KevinAldana
**🔗 LinkedIn:** linkedin.com/in/kevin-camilo-aldana-ferrer
