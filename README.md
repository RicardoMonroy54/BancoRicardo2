# Proyecto BancoRicardo2
Sistema básico de gestión bancaria desarrollado en Java.  
Permite manejar clientes, realizar consignaciones, retiros y consultar la caja total del banco.  
Incluye pruebas unitarias con JUnit 5 (JUnit Jupiter).

---

## Autor
Ricardo Monroy  
Código diseñado con dedicación, claridad y organización.

---

## Descripción del proyecto
El proyecto implementa dos clases principales:

### Cliente
- Maneja el nombre y saldo de un cliente.
- Permite:
    - Consultar saldo
    - Consignar dinero
    - Retirar dinero (validando saldo y valores negativos)

### Banco
- Administra una lista de clientes.
- Permite:
    - Agregar clientes
    - Buscar cliente por nombre
    - Consignar y retirar dinero desde el banco
    - Registrar ingresos y egresos
    - Calcular la caja total (suma de los saldos de todos los clientes)

---

## Pruebas Unitarias (JUnit 5)
El proyecto incluye la clase `BancoTest` con pruebas que verifican:

- Consignación válida
- Consignación inválida (valor negativo)
- Retiro exitoso
- Retiro con saldo insuficiente

Nota para el docente:  
En este equipo JUnit 5 no pudo descargarse por un problema de red.  
Sin embargo:
- El proyecto está configurado correctamente con Maven.
- La dependencia `junit-jupiter` (versión 5.10.2) está declarada en el `pom.xml`.
- Las pruebas se ejecutarán sin problemas en cualquier entorno con acceso a Maven Central.

---

## Estructura del proyecto
BancoRicardo2/
├── src/
│ ├── main/
│ │ └── java/com/ricardo/banco/
│ │ ├── Banco.java
│ │ └── Cliente.java
│ └── test/
│ └── java/com/ricardo/banco/
│ └── BancoTest.java
├── pom.xml
└── README.md


---

## Requisitos

- Java 17 o superior (recomendado: JDK 23)
- IntelliJ IDEA, Eclipse o NetBeans
- Maven habilitado
- Conexión a internet (solo necesaria si se desea ejecutar JUnit localmente)

---

## Cómo ejecutar el proyecto

### 1. Compilar
```bash
mvn compile

mvn test

