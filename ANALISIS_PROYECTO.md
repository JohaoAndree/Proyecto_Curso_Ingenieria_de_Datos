# Análisis del Proyecto: Sistema de Gestión de Inventarios y Facturación

## Descripción General

Aplicación de escritorio en Java Swing conectada a una base de datos **Oracle XE** para gestionar **inventario de productos** (materiales eléctricos/industriales) y **facturación**. Desarrollado para el curso de Ingeniería de Datos.

---

## Tecnologías

| Tecnología | Detalle |
|---|---|
| **Lenguaje** | Java (J2SE) |
| **IDE** | NetBeans (GUI Builder) |
| **UI** | Java Swing (`JFrame`, `JTable`, `JTextField`, `JComboBox`, `GroupLayout`) |
| **Base de Datos** | **Oracle XE** (localhost:1521, SID: `xe`, schema: `USERDB`) |
| **Driver JDBC** | `oracle.jdbc.driver.OracleDriver` (Oracle Thin) |
| **Build** | Apache Ant |

---

## Estructura del Proyecto

```
src/
├── Main/
│   └── GUI_Proyecto_Ing_De_Datos.java    Punto de entrada (main)
├── ConnectionBD/
│   ├── ConexionBD.java                   Conexión JDBC a Oracle XE
│   └── TestConexion.java                 Test de conectividad
├── Classes/                              DTOs / Lógica de negocio
│   ├── Factura.java                      DTO de factura
│   ├── Inventario.java                   DTO de producto
│   ├── GestionCategorias.java            Catálogo de productos por categoría (en memoria)
│   └── GestionCodigos.java              Mapeo nombre→código de producto (en memoria)
├── Enums/
│   ├── EnumCategorias.java               Enum de 5 categorías de producto
│   └── EnumCodigos.java                  Enum de 123 códigos de producto
├── GUI/                                  Vistas Swing
│   ├── VentanaAcceso.java                Login (validación local)
│   ├── VentanaPrincipal.java             Menú principal
│   ├── VentanaInventario.java            CRUD de productos (con ProductoDAO interno)
│   ├── VentanaFacturación.java           CRUD de facturas (con FacturaDAO interno)
│   └── AgregarProducto.java             Agregar producto a detalle de factura
└── Images/
    └── Logo.png                          Logo de la aplicación
```

---

## Base de Datos Oracle

### Conexión
```
URL:      jdbc:oracle:thin:@localhost:1521:xe
Usuario:  USERDB
Password: PASSWORD
```

### Tablas referenciadas

| Tabla | Columnas | Operaciones |
|---|---|---|
| **Producto** | `ID_Producto`, `Nombre`, `Descripcion`, `Precio`, `Stock`, `Stock_Minimo`, `Categoria`, `ID_Proveedor` | INSERT, SELECT, UPDATE, DELETE |
| **Factura** | `ID_Factura`, `Fecha`, `Estado_de_pago`, `ID_Pedido`, `ID_Empleado` | INSERT, SELECT, UPDATE, DELETE |
| **Pedido** | `ID_Pedido`, `ID_Cliente` | JOIN (lectura) |
| **Cliente** | `ID_Cliente`, `DNI` | JOIN (lectura) |
| **Persona** | `DNI`, `Nombre` | JOIN (lectura) |

### Queries SQL usadas

**Módulo Inventario (ProductoDAO):**
- `INSERT INTO Producto (ID_Producto, Nombre, Descripcion, Precio, Stock, Stock_Minimo, Categoria, ID_Proveedor) VALUES (?,?,?,?,?,?,?,?)`
- `SELECT * FROM Producto WHERE ID_PRODUCTO = ?`
- `UPDATE producto SET nombre=?, descripcion=?, precio=?, stock=?, stock_Minimo=?, categoria=?, id_proveedor=? WHERE id_producto=?`
- `DELETE FROM producto WHERE id_producto = ?`

**Módulo Facturación (FacturaDAO):**
- `INSERT INTO Factura (ID_Factura, Fecha, Estado_de_pago, ID_Pedido, ID_Empleado) VALUES (?, TO_DATE(?,'YYYY-MM-DD'), ?, ?, ?)`
- `SELECT F.Fecha, F.Estado_de_pago, F.ID_Pedido, F.ID_Empleado, C.ID_Cliente, PR.DNI, PR.Nombre FROM Factura F JOIN Pedido P ON F.ID_Pedido = P.ID_Pedido JOIN Cliente C ON P.ID_Cliente = C.ID_Cliente JOIN Persona PR ON C.DNI = PR.DNI WHERE F.ID_Factura = ?`
- `UPDATE Factura SET Fecha=TO_DATE(?,'YYYY-MM-DD'), Estado_de_pago=?, ID_Pedido=?, ID_Empleado=? WHERE ID_Factura=?`
- `DELETE FROM Factura WHERE ID_Factura = ?`

---

## Patrones y Conceptos Aplicados

| Concepto | Dónde |
|---|---|
| **DAO (Data Access Object)** | `ProductoDAO` y `FacturaDAO` como clases internas que encapsulan el acceso a BD |
| **DTO (Data Transfer Object)** | `Factura.java` e `Inventario.java` como objetos de transporte de datos |
| **JDBC con PreparedStatement** | Todas las queries usan `PreparedStatement` (prevención de SQL injection) |
| **Encapsulamiento** | Atributos privados con getters/setters en los DTOs |
| **Enumeraciones** | `EnumCategorias` y `EnumCodigos` para catálogos de productos |
| **Datos en memoria** | `GestionCategorias` y `GestionCodigos` con `HashMap` estáticos hardcodeados |
| **Clase utilitaria estática** | `ConexionBD` como punto único de conexión a Oracle |
| **Navegación entre ventanas** | Patrón de abrir nueva ventana + `dispose()` de la actual |

---

## Flujo de la Aplicación

```
main() → VentanaAcceso (login con validación local)
       → VentanaPrincipal (menú)
            ├── Inventario → CRUD completo contra tabla Producto (Oracle)
            └── Facturación → CRUD completo contra tabla Factura (Oracle)
                            → JOINs con Pedido/Cliente/Persona para consultas
                            → AgregarProducto (detalle en JTable local)
```

---

## Dominio del Negocio

El sistema gestiona productos de **materiales eléctricos/industriales** con 5 categorías:
- Insulated Terminals (67 productos)
- Cable Ties (30 productos)
- Nylon Cable Gland (13 productos)
- Brass Cable Gland (12 productos)
- PE Black Corrugate Flexible (1 producto)

Cada producto tiene un código único con prefijo según categoría (`IT_`, `CT_`, `NCG_`, `BCG_`, `PBCF_`).
