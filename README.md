# API REST – Módulo de Productos (Arquitectura Hexagonal)

## 1. Descripción

Este proyecto implementa un módulo de gestión de productos utilizando **Spring Boot** y el patrón de **Arquitectura Hexagonal (Ports & Adapters)**.

El objetivo principal es desacoplar completamente el dominio de los detalles tecnológicos, permitiendo que la lógica de negocio sea independiente de frameworks como Spring o JPA.

---

## 2. Objetivo de la Arquitectura

La arquitectura hexagonal separa el sistema en:

* **Dominio (núcleo)** → lógica de negocio pura
* **Puertos (interfaces)** → contratos del sistema
* **Adaptadores** → implementación tecnológica (REST, JPA)

Según el enunciado del laboratorio, el dominio **no debe depender de Spring ni de JPA** .

---

## 3. Estructura del Proyecto

```plaintext
com.example.hexagonal/
│
├── domain/
│   ├── model/
│   │   └── Producto.java
│   │
│   ├── port/
│   │   ├── in/
│   │   │   ├── CrearProductoUseCase.java
│   │   │   ├── ListarProductosUseCase.java
│   │   │   └── ActualizarStockUseCase.java
│   │   │
│   │   └── out/
│   │       └── ProductoRepositoryPort.java
│   │
│   └── service/
│       └── ProductoDomainService.java
│
├── adapter/
│   ├── in/
│   │   └── web/
│   │       └── ProductoController.java
│   │
│   └── out/
│       └── persistence/
│           ├── ProductoJpaEntity.java
│           ├── ProductoJpaRepository.java
│           └── ProductoRepositoryAdapter.java
│
├── config/
│   └── BeanConfiguration.java
│
└── HexagonalApplication.java
```

---

## 4. Explicación de las Capas

### 4.1 Dominio (Core)

Contiene la lógica de negocio pura:

* `Producto` → entidad de dominio
* `ProductoDomainService` → implementación de casos de uso
* NO usa anotaciones de Spring ni JPA

---

### 4.2 Puertos (Ports)

Definen los contratos del sistema:

* **Entrada (Use Cases)**

  * Crear producto
  * Listar productos
  * Actualizar stock

* **Salida (Repository Port)**

  * Define cómo el dominio interactúa con persistencia

---

### 4.3 Adaptadores (Adapters)

Implementan los puertos usando tecnología:

* **Adapter IN (REST)**

  * `ProductoController`
  * Traduce HTTP → casos de uso

* **Adapter OUT (Persistencia)**

  * `ProductoJpaEntity`
  * `ProductoJpaRepository`
  * `ProductoRepositoryAdapter`

---

### 4.4 Configuración

* `BeanConfiguration`
* Conecta el dominio con Spring mediante inyección manual

---

## 5. Tecnologías Utilizadas

* Java 17
* Spring Boot 3
* Spring Web
* Spring Data JPA
* H2 Database
* Maven

---

## 6. Ejecución del Proyecto

En la terminal:

```bash
mvn spring-boot:run
```

Servidor:

```text
http://localhost:8080
```

---

## 7. Endpoints

### 🔹 Listar productos

```http
GET /api/productos
```

---

### 🔹 Crear producto

```http
POST /api/productos
```

**Body:**

```json
{
  "nombre": "Laptop",
  "descripcion": "Gaming",
  "precio": 1500,
  "stock": 10
}
```

---

### 🔹 Buscar por ID

```http
GET /api/productos/{id}
```

---

### 🔹 Reducir stock

```http
PATCH /api/productos/{id}/stock?cantidad=5
```

---

## 8. Reglas de Negocio

* El stock no puede ser negativo
* Si se intenta reducir más del disponible → error
* Un producto está disponible si su stock > 0

---

## 9. Base de Datos

Se utiliza H2 en memoria.

Acceso:

```text
http://localhost:8080/h2-console
```

---
<img width="1640" height="1032" alt="image" src="https://github.com/user-attachments/assets/179f0d84-f5b8-44d3-a964-afd9cfff3118" />



<img width="711" height="899" alt="image" src="https://github.com/user-attachments/assets/82aefc6d-125f-4a3c-a97b-1c56ceb0b521" />




<img width="1190" height="834" alt="image" src="https://github.com/user-attachments/assets/9fb98bb6-5211-405e-9f11-037e4a9e99b7" />


## 10. Verificación del Sistema

Se valida que:

* ✔ GET retorna lista
* ✔ POST crea productos
* ✔ PATCH modifica stock
* ✔ Dominio no depende de frameworks
* ✔ Adaptadores convierten correctamente entidades

---

## 11. Conclusión

La implementación demuestra una separación clara entre dominio y tecnología, aplicando correctamente la arquitectura hexagonal.

Esto permite:

* Alta mantenibilidad
* Facilidad de pruebas
* Bajo acoplamiento
* Escalabilidad del sistema

---
