# Sistema de Gestión de Inventarios y Facturación

Sistema de escritorio desarrollado en Java para la gestión de inventario de productos industriales/eléctricos y facturación, con persistencia en base de datos Oracle.

> Proyecto académico — Curso de Ingeniería de Datos, Universidad de Lima.

---

## Tabla de Contenidos

- [Características](#características)
- [Capturas](#capturas)
- [Tecnologías](#tecnologías)
- [Requisitos Previos](#requisitos-previos)
- [Instalación](#instalación)
- [Configuración de Base de Datos](#configuración-de-base-de-datos)
- [Ejecución](#ejecución)
- [Estructura del Proyecto](#estructura-del-proyecto)
- [Modelo de Datos](#modelo-de-datos)
- [Arquitectura](#arquitectura)

---

## Características

- **Módulo de Inventario**: CRUD completo de productos (insertar, consultar, editar, eliminar).
- **Módulo de Facturación**: CRUD de facturas con detalle de productos y cálculo de totales.
- **Consultas JOIN**: Obtención de datos del cliente asociado a una factura (Factura → Pedido → Cliente → Persona).
- **Catálogo de 123 productos** organizados en 5 categorías con códigos únicos.
- **Pantalla de login** con validación básica de credenciales (enfoque académico).
- **Interfaz gráfica** intuitiva con navegación entre módulos.

---

## Tecnologías

| Componente | Tecnología |
|---|---|
| Lenguaje | Java (compatible con Java 17+) |
| Interfaz gráfica | Java Swing (JFrame, JTable, JComboBox, GroupLayout) |
| Base de datos | Oracle Database XE |
| Conectividad | JDBC (`ojdbc17.jar`) |
| IDE | Apache NetBeans |
| Build | Apache Ant |

---

## Requisitos Previos

- **JDK 22** o superior
- **Oracle Database XE** (Express Edition) instalado y corriendo en `localhost:1521`
- **ojdbc17.jar** — Driver JDBC de Oracle ([descargar](https://www.oracle.com/database/technologies/appdev/jdbc-downloads.html))
- **Apache NetBeans** (recomendado) o cualquier IDE compatible con proyectos Ant

---

## Instalación

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/tu-usuario/sistema-inventarios-facturacion.git
   cd sistema-inventarios-facturacion
   ```

2. **Agregar el driver JDBC:**
   - Descargar `ojdbc17.jar` desde Oracle.
   - En NetBeans: clic derecho en el proyecto → Properties → Libraries → Add JAR/Folder → seleccionar `ojdbc17.jar`.

3. **Configurar la conexión a BD** (ver sección siguiente).

---

## Configuración de Base de Datos

### 1. Crear el schema y tablas

Conectarse a Oracle y ejecutar los scripts necesarios para crear las siguientes tablas:

```sql
-- Tablas requeridas por el sistema:
-- Persona (DNI, Nombre, ...)
-- Cliente (ID_Cliente, DNI)  → FK a Persona
-- Producto (ID_Producto, Nombre, Descripcion, Precio, Stock, Stock_Minimo, Categoria, ID_Proveedor)
-- Pedido (ID_Pedido, ID_Cliente)  → FK a Cliente
-- Factura (ID_Factura, Fecha, Estado_de_pago, ID_Pedido, ID_Empleado)  → FK a Pedido
```

### 2. Configurar credenciales

Editar el archivo `src/ConnectionBD/ConexionBD.java` con los datos de tu entorno:

```java
private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
private static final String USUARIO = "TU_USUARIO";
private static final String CONTRASENA = "TU_CONTRASEÑA";
```

---

## Ejecución

### Desde NetBeans
Abrir el proyecto → Run (F6).

### Desde terminal
```bash
# Compilar
ant compile

# Ejecutar
java -cp "build/classes;lib/ojdbc17.jar" Main.GUI_Proyecto_Ing_De_Datos
```

### Flujo de uso
1. **Login** → Ingresar usuario y contraseña.
2. **Menú Principal** → Seleccionar módulo (Inventario o Facturación).
3. **Inventario** → Consultar, agregar, editar o eliminar productos.
4. **Facturación** → Gestionar facturas, agregar productos al detalle, consultar datos del cliente.

---

## Estructura del Proyecto

```
src/
├── Main/
│   └── GUI_Proyecto_Ing_De_Datos.java   # Punto de entrada
│
├── ConnectionBD/
│   ├── ConexionBD.java                  # Conexión JDBC a Oracle XE
│   └── TestConexion.java                # Test de conectividad
│
├── Classes/
│   ├── Factura.java                     # DTO - Factura
│   ├── Inventario.java                  # DTO - Producto
│   ├── GestionCategorias.java           # Catálogo de productos por categoría
│   └── GestionCodigos.java             # Mapeo nombre → código de producto
│
├── Enums/
│   ├── EnumCategorias.java              # 5 categorías de producto
│   └── EnumCodigos.java                 # 123 códigos de producto
│
├── GUI/
│   ├── VentanaAcceso.java               # Login
│   ├── VentanaPrincipal.java            # Menú principal
│   ├── VentanaInventario.java           # CRUD de productos
│   ├── VentanaFacturación.java          # CRUD de facturas
│   └── AgregarProducto.java            # Detalle de producto en factura
│
└── Images/
    └── Logo.png
```

---

## Modelo de Datos

```
┌──────────┐     ┌──────────┐     ┌──────────┐     ┌──────────┐
│ Persona  │◄────│ Cliente  │◄────│  Pedido  │◄────│ Factura  │
│──────────│     │──────────│     │──────────│     │──────────│
│ DNI (PK) │     │ID_Cliente│     │ID_Pedido │     │ID_Factura│
│ Nombre   │     │ DNI (FK) │     │ID_Cliente│     │ Fecha    │
└──────────┘     └──────────┘     └──────────┘     │Estado_pag│
                                                    │ID_Pedido │
┌───────────┐                                       │ID_Emplead│
│ Producto  │                                       └──────────┘
│───────────│
│ID_Producto│
│ Nombre    │
│Descripcion│
│ Precio    │
│ Stock     │
│Stock_Min  │
│ Categoria │
│ID_Proveedo│
└───────────┘
```

---

## Arquitectura

El proyecto sigue una separación en capas:

| Capa | Paquete | Responsabilidad |
|---|---|---|
| **Presentación** | `GUI/` | Formularios Swing, validación de entrada, navegación |
| **Acceso a Datos** | `ConnectionBD/` + DAO internos | Conexión JDBC, queries SQL, mapeo ResultSet → objetos |
| **Modelo** | `Classes/` + `Enums/` | DTOs, catálogos de productos, enumeraciones |

**Patrones aplicados:**
- **DAO** — `ProductoDAO` y `FacturaDAO` encapsulan las operaciones SQL.
- **DTO** — `Factura` e `Inventario` transportan datos entre capas.
- **PreparedStatement** — Prevención de SQL injection en todas las queries.

---

## Aprendizajes Clave

- Diseño e implementación de aplicaciones de escritorio en Java con separación de capas.
- Uso de JDBC y PreparedStatement para acceso seguro a bases de datos Oracle.
- Modelado de datos relacional y uso de consultas JOIN para integrar información.
- Aplicación de patrones DAO y DTO para mejorar mantenibilidad.
- Desarrollo de un sistema completo de forma individual: análisis, implementación y pruebas.

## Licencia

Proyecto académico con fines educativos.
