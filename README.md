# Tipti - Sistema de Gestión de Inventario Empresarial

## 📋 Descripción

**Tipti** es un sistema backend completo de gestión integral de inventario y productos desarrollado con Spring Boot 2.7.4. Diseñado para empresas con múltiples sucursales, permite administrar usuarios, productos, inventarios, órdenes, proveedores, bodegas y transacciones relacionadas. El sistema implementa autenticación JWT, documentación OpenAPI/Swagger y una arquitectura REST API robusta para integración con aplicaciones frontend.

## 🚀 Tipo de Proyecto

**API REST Backend** - Sistema de Gestión de Inventario Multi-Sucursal

## 🛠️ Tecnologías Utilizadas

- **Java 11** - Lenguaje de programación
- **Spring Boot 2.7.4** - Framework principal
- **PostgreSQL** - Base de datos relacional
- **JWT (jjwt 0.9.0)** - Autenticación con tokens
- **Maven** - Gestión de dependencias y build

## 📚 Frameworks y Librerías

### Spring Ecosystem
- **Spring Boot Starter Web** - API REST
- **Spring Boot Starter Security** - Autenticación y autorización
- **Spring Data JPA** - Persistencia de datos ORM
- **Spring Boot Starter Validation** - Validaciones

### Documentación
- **SpringDoc OpenAPI 1.6.11** - Swagger/OpenAPI 3.0

### Base de Datos
- **PostgreSQL Driver** - Conector PostgreSQL
- **Hibernate JPA** - ORM

### Herramientas de Desarrollo
- **Spring Boot DevTools** - Hot reload en desarrollo
- **Maven Wrapper** - Independencia de versión Maven

## 🏗️ Arquitectura

### Patrón: Arquitectura en Capas + REST API

```
┌─────────────────────────────────────────┐
│    Cliente (Frontend/Mobile App)        │
└────────────────┬────────────────────────┘
                 │ HTTP/REST + JWT
                 ↓
┌────────────────┴────────────────────────┐
│    REST Controllers (rest/)             │
│  Usuario | Item | Producto | Bodega     │
│  Proveedor | Ordenes | Inventario       │
└────────────────┬────────────────────────┘
                 │
┌────────────────┴────────────────────────┐
│    Services (service/)                  │
│  Lógica de Negocio - 40 servicios      │
└────────────────┬────────────────────────┘
                 │
┌────────────────┴────────────────────────┐
│    Repositories (repos/)                │
│  Spring Data JPA - 42 repositories      │
└────────────────┬────────────────────────┘
                 │
┌────────────────┴────────────────────────┐
│    Domain Entities (domain/)            │
│  Entidades JPA - 42 modelos             │
└────────────────┬────────────────────────┘
                 │
┌────────────────┴────────────────────────┐
│         PostgreSQL Database             │
└─────────────────────────────────────────┘
```

**Jerarquía de Controladores:**
```
CP_Controller (Base)
├── CP_AdminController (Administración)
├── CP_AgentController (Agentes)
├── CP_VisitorController (Visitantes)
└── CP_AppController (API Externa)
```

## 📁 Estructura del Proyecto

```
be-tipti/
├── pom.xml                              # Configuración Maven
├── mvnw / mvnw.cmd                      # Maven Wrapper
├── src/
│   └── main/
│       ├── java/com/digitalsystemfroup/tipti/
│       │   ├── config/                  # Configuraciones (3 clases)
│       │   │   ├── DomainConfig.java
│       │   │   ├── JacksonConfig.java
│       │   │   └── RestExceptionHandler.java
│       │   │
│       │   ├── domain/                  # Entidades JPA (42 clases)
│       │   │   ├── Usuario.java
│       │   │   ├── Producto.java
│       │   │   ├── Empresa.java
│       │   │   ├── Proveedor.java
│       │   │   ├── Bodega.java
│       │   │   ├── Inventario.java
│       │   │   ├── Orden.java
│       │   │   └── ... (35 más)
│       │   │
│       │   ├── model/                   # DTOs (47 clases)
│       │   │   ├── UsuarioDTO.java
│       │   │   ├── ItemDTO.java
│       │   │   ├── ProductoDTO.java
│       │   │   └── ... (44 más)
│       │   │
│       │   ├── repos/                   # Repositories (42 interfaces)
│       │   │   ├── UsuarioRepository.java
│       │   │   ├── ProductoRepository.java
│       │   │   └── ... (40 más)
│       │   │
│       │   ├── rest/                    # REST Controllers (40 clases)
│       │   │   ├── UsuarioResource.java
│       │   │   ├── ItemResource.java
│       │   │   ├── ProductoResource.java
│       │   │   ├── BodegaResource.java
│       │   │   ├── ProveedorResource.java
│       │   │   └── ... (35 más)
│       │   │
│       │   ├── security/                # Seguridad JWT
│       │   │   └── JWTAuthorizationFilter.java
│       │   │
│       │   ├── service/                 # Servicios (40 clases)
│       │   │   ├── UsuarioService.java
│       │   │   ├── ItemService.java
│       │   │   ├── ProductoService.java
│       │   │   └── ... (37 más)
│       │   │
│       │   ├── utils/                   # Utilidades (5 clases)
│       │   │   ├── Cifrador.java
│       │   │   ├── EcReturn.java
│       │   │   ├── EcConstants.java
│       │   │   ├── EcMessage.java
│       │   │   └── Utils.java
│       │   │
│       │   ├── request/                 # Request Objects (7 clases)
│       │   │   ├── LoginREQUEST.java
│       │   │   ├── CreateUserREQUEST.java
│       │   │   └── ... (5 más)
│       │   │
│       │   ├── HomeController.java
│       │   └── TiptiApplication.java    # Clase principal
│       │
│       └── resources/
│           ├── application.properties   # Configuración principal
│           └── application-local.properties # Config desarrollo
│
└── target/                              # Archivos compilados
```

## ✨ Características Principales

### 🔐 Autenticación y Seguridad

**JWT (JSON Web Token):**
- Implementación con biblioteca jjwt 0.9.0
- Clave secreta: `TIPTI2022-EC-API`
- Filtro de autorización: `JWTAuthorizationFilter`
- Validación de tokens en cada request

**Spring Security:**
- CORS habilitado para acceso cross-origin
- CSRF deshabilitado (API stateless)
- Endpoints públicos y protegidos
- Cifrado de contraseñas con `Cifrador.java`

**Credenciales por Defecto:**
- Usuario: `danny`
- Contraseña: `12345`

### 📦 Gestión de Productos e Inventario

**Items y Productos:**
- Creación, actualización, desactivación de items
- Gestión de inventario por bodega
- Control de saldos y movimientos
- Categorización (categorías, subcategorías, tipos)
- Gestión de marcas

**Inventario:**
- Movimientos de entrada/salida
- Saldos por bodega
- Auditoría de cambios
- Tipos de movimiento

### 🏢 Gestión Multi-Empresa

**Empresas y Sucursales:**
- Soporte para múltiples empresas
- Gestión de sucursales por empresa
- Bodegas por sucursal
- Asignación de usuarios a bodegas

**Roles y Permisos:**
- Control de acceso basado en roles
- Tabla `Rolusuario` para permisos
- Restricciones a nivel de sucursal/bodega

### 📋 Operaciones y Transacciones

**Órdenes:**
- Creación y gestión de órdenes de compra/venta
- Seguimiento de estado
- Relación con proveedores
- Detalles de productos por orden

**Movimientos:**
- Registro de entradas y salidas
- Clasificación por tipo de movimiento
- Auditoría automática
- Cálculo de saldos

### 📊 Información Maestra

**Datos Geográficos:**
- Países, provincias, cantones
- Datos para Ecuador

**Configuraciones:**
- Impuestos (IVA)
- Unidades de medida
- Parámetros del sistema
- Módulos del sistema

### 🔍 Auditoría

**Registro de Cambios:**
- Tabla `Auditoriaentidad` - Cambios en entidades
- Tabla `Auditoriacampoentidad` - Cambios en campos específicos
- Trazabilidad completa de operaciones
- Registro de usuario y fecha

### 📖 API Documentada

**OpenAPI/Swagger:**
- Documentación interactiva en `/swagger-ui.html`
- Especificación OpenAPI 3.0
- Pruebas de endpoints directamente desde navegador
- Modelos de datos documentados

## 🔧 Instalación

### Prerrequisitos

- JDK 11 o superior
- Maven 3.6+ (o usar Maven Wrapper incluido)
- PostgreSQL 10+
- IDE recomendado: IntelliJ IDEA o Eclipse

### Pasos de Instalación

1. **Clonar el repositorio**
```bash
git clone https://github.com/dannyggg3/be-tipti.git
cd be-tipti
```

2. **Configurar base de datos**

Crear base de datos PostgreSQL:
```sql
CREATE DATABASE tipti_db;
CREATE USER tipti_user WITH PASSWORD 'tipti_password';
GRANT ALL PRIVILEGES ON DATABASE tipti_db TO tipti_user;
```

3. **Configurar aplicación**

Editar `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tipti_db
spring.datasource.username=tipti_user
spring.datasource.password=tipti_password

# Puerto de ejecución
server.port=9056

# JWT
jwt.secret=TIPTI2022-EC-API
jwt.expiration=86400000
```

O crear `application-local.properties` para desarrollo:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tipti_local
spring.datasource.username=postgres
spring.datasource.password=postgres
```

4. **Compilar el proyecto**
```bash
./mvnw clean install
```

5. **Ejecutar en modo desarrollo**
```bash
./mvnw spring-boot:run -Dspring.profiles.active=local
```

La API estará disponible en: `http://localhost:9056`

6. **Acceder a Swagger**
```
http://localhost:9056/swagger-ui.html
```

## 💻 Uso

### Desarrollo

**Perfil local (recomendado):**
```bash
./mvnw spring-boot:run -Dspring.profiles.active=local
```

**En IntelliJ IDEA:**
- Run → Edit Configurations
- VM options: `-Dspring.profiles.active=local`
- Habilitar "Modify options" para opciones avanzadas

**Hot Reload:**
Spring DevTools está incluido para recarga automática durante desarrollo.

### Build de Producción

```bash
./mvnw clean package
```

El JAR se generará en: `target/tipti-0.0.1-SNAPSHOT.jar`

### Ejecutar en Producción

```bash
java -Dspring.profiles.active=production -jar ./target/tipti-0.0.1-SNAPSHOT.jar
```

### Ejemplo: Autenticación

**Request:**
```bash
curl -X POST http://localhost:9056/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "danny",
    "password": "12345"
  }'
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "username": "danny",
  "roles": ["ROLE_ADMIN"]
}
```

### Ejemplo: Consultar Productos

**Request:**
```bash
curl -X GET http://localhost:9056/api/productos \
  -H "Authorization: Bearer {token}"
```

### Ejemplo: Crear Item

**Request:**
```bash
curl -X POST http://localhost:9056/api/items \
  -H "Authorization: Bearer {token}" \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Producto Ejemplo",
    "descripcion": "Descripción del producto",
    "categoriaId": 1,
    "precioVenta": 25.50,
    "stock": 100
  }'
```

## 🔌 API Endpoints Principales

### Autenticación
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/auth/login` | Autenticar usuario |
| POST | `/api/auth/register` | Registrar nuevo usuario |

### Productos
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/productos` | Listar productos |
| POST | `/api/productos` | Crear producto |
| GET | `/api/productos/{id}` | Obtener producto |
| PUT | `/api/productos/{id}` | Actualizar producto |
| DELETE | `/api/productos/{id}` | Eliminar producto |

### Inventario
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/inventario/bodega/{id}` | Inventario por bodega |
| POST | `/api/inventario/movimiento` | Registrar movimiento |
| GET | `/api/inventario/saldos` | Consultar saldos |

### Proveedores
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/proveedores` | Listar proveedores |
| POST | `/api/proveedores` | Crear proveedor |
| PUT | `/api/proveedores/{id}` | Actualizar proveedor |

### Órdenes
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/ordenes` | Listar órdenes |
| POST | `/api/ordenes` | Crear orden |
| GET | `/api/ordenes/{id}` | Detalle de orden |

## 📊 Estadísticas del Proyecto

| Métrica | Cantidad |
|---------|----------|
| Total Clases Java | 231 |
| Entidades (Domain) | 42 |
| Servicios | 40 |
| Repositories | 42 |
| Controllers | 40 |
| DTOs | 47 |
| Request Objects | 7 |
| Utilidades | 5 |
| Puerto | 9056 |

## 🔒 Seguridad

### Implementadas
- ✅ Autenticación JWT con tokens Bearer
- ✅ Encriptación de contraseñas
- ✅ Validación de datos con Spring Validation
- ✅ CORS configurado
- ✅ Endpoints protegidos por roles

### Recomendaciones para Producción
- [ ] Cambiar clave JWT por variable de entorno
- [ ] Implementar refresh tokens
- [ ] Configurar HTTPS obligatorio
- [ ] Rate limiting en endpoints críticos
- [ ] Auditoría de logs de seguridad
- [ ] Implementar OAuth2 para integraciones
- [ ] Configurar CORS restrictivo (solo dominios autorizados)

## 🧪 Testing

```bash
# Ejecutar tests
./mvnw test

# Ejecutar tests con cobertura
./mvnw test jacoco:report

# Ver reporte de cobertura
open target/site/jacoco/index.html
```

## 🚀 Despliegue

### Docker

Crear `Dockerfile`:
```dockerfile
FROM openjdk:11-jre-slim
WORKDIR /app
COPY target/tipti-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 9056
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build y ejecución:
```bash
docker build -t tipti-api:latest .
docker run -d -p 9056:9056 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/tipti_db \
  -e SPRING_DATASOURCE_USERNAME=tipti_user \
  -e SPRING_DATASOURCE_PASSWORD=tipti_password \
  tipti-api:latest
```

### Heroku

```bash
heroku create tipti-api
heroku addons:create heroku-postgresql:hobby-dev
git push heroku main
```

### AWS Elastic Beanstalk

```bash
eb init -p java-11 tipti-api
eb create tipti-production
eb deploy
```

## 📈 Mejoras Futuras

- [ ] Implementar caché con Redis
- [ ] Agregar WebSockets para notificaciones en tiempo real
- [ ] Implementar GraphQL como alternativa a REST
- [ ] Agregar métricas con Spring Actuator
- [ ] Implementar CQRS para operaciones complejas
- [ ] Agregar soporte para múltiples idiomas (i18n)
- [ ] Implementar versionado de API (v1, v2)
- [ ] Agregar integración con sistemas externos (ERP)

## 🛠️ Troubleshooting

| Problema | Solución |
|----------|----------|
| Puerto 9056 en uso | Cambiar `server.port` en application.properties |
| Error de conexión PostgreSQL | Verificar credenciales y que PostgreSQL esté corriendo |
| JWT inválido | Regenerar token con `/api/auth/login` |
| Swagger no carga | Verificar que SpringDoc esté en el classpath |

## 📚 Referencias

* [Maven Documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle/)
* [Spring Data JPA Reference](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
* [JWT Introduction](https://jwt.io/introduction)
* [OpenAPI Specification](https://swagger.io/specification/)

## 📄 Licencia

Este proyecto es parte del portafolio de desarrollo de dannyggg3.

## 👤 Autor

**dannyggg3**
- GitHub: [@dannyggg3](https://github.com/dannyggg3)

---

⭐ Si este proyecto te fue útil, considera darle una estrella  
