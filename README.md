# Flota Estelar Store - Sistema de Gestión de Ventas

## Descripcion General

Flota Estelar Store es una aplicación de escritorio desarrollada en Java que implementa un sistema completo de gestión de ventas e inventario. El proyecto fue desarrollado como trabajo final de un curso de Algoritmos y Estructuras de Datos, integrando conceptos fundamentales de programación orientada a objetos, manipulación de archivos y diseño de interfaces gráficas.

La aplicación permite administrar clientes, productos, ventas y generar reportes detallados sobre el estado del inventario y las transacciones realizadas.

## Tecnologias Utilizadas

- Lenguaje: Java SE
- IDE: Compatible con NetBeans, IntelliJ IDEA, Eclipse
- Interfaz Gráfica: Swing (javax.swing)
- Seguridad: BCrypt para encriptación de contraseñas
- Persistencia: Archivos de texto plano
- JDK: Java 8 o superior

## Estructura del Proyecto

```
Final/
├── src/                        # Código fuente
│   ├── arreglos/              # Clases para gestión de colecciones
│   │   ├── ArrayCliente.java
│   │   ├── ArrayProducto.java
│   │   ├── ArrayUsuarios.java
│   │   └── ArrayVenta.java
│   ├── clases/                # Clases de modelo de datos
│   │   ├── Cliente.java
│   │   ├── Producto.java
│   │   ├── Usuario.java
│   │   ├── Venta.java
│   │   ├── Reporte.java
│   │   ├── ReporteProductosImporteTotal.java
│   │   ├── ReporteProductosStockMinimo.java
│   │   ├── ReporteProductosUnidadesVendidas.java
│   │   └── ReporteVentas.java
│   ├── gui/                   # Interfaces gráficas de usuario
│   │   ├── FrmLogin.java      # Pantalla de autenticación
│   │   ├── Menu.java          # Menú principal
│   │   ├── FrmCliente.java    # Gestión de clientes
│   │   ├── FrmProducto.java   # Gestión de productos
│   │   ├── FrmAlmacen.java    # Control de almacén
│   │   ├── FrmVentas.java     # Registro de ventas
│   │   └── FrmReportes.java   # Visualización de reportes
│   ├── utils/                 # Clases de utilidad
│   │   └── Utils.java
│   ├── datos/                 # Archivos de persistencia
│   │   ├── usuarios.txt
│   │   ├── clientes.txt
│   │   ├── productos.txt
│   │   ├── ventas.txt
│   │   └── correlativos.txt
│   └── img/                   # Recursos gráficos
│       ├── slide1.jpg
│       ├── slide2.jpg
│       └── slide3.jpg
├── bin/                       # Archivos compilados
├── Final.iml                  # Archivo de configuración de IntelliJ IDEA
└── README.md                  # Este archivo
```

## Caracteristicas Principales

### 1. Autenticación de Usuarios

- Sistema de login seguro con validación de credenciales
- Contraseñas encriptadas usando BCrypt
- Interfaz intuitiva con carrusel de imágenes
- Manejo de sesiones de usuario

### 2. Gestión de Clientes

- Crear, leer, actualizar y eliminar registros de clientes
- Almacenar información personal: nombres, apellidos, dirección, teléfono y DNI
- Búsqueda rápida de clientes por código o identificador
- Persistencia de datos en archivo de texto

### 3. Gestión de Productos

- Administración completa del catálogo de productos
- Control de inventario con stock actual, mínimo y máximo
- Gestión de precios
- Alertas de stock bajo
- Búsqueda por código o nombre de producto

### 4. Gestión de Ventas

- Registro detallado de cada transacción
- Vinculación automática entre cliente, producto y venta
- Cálculo de totales con impuesto IGV (18%)
- Actualización automática del inventario
- Generación de códigos de venta correlacionales

### 5. Almacén

- Actualización de stock de productos
- Visualización del estado actual del inventario
- Alertas para productos con stock bajo
- Historial de cambios de inventario

### 6. Sistema de Reportes

El sistema incluye múltiples reportes especializados:

- **Reporte de Ventas**: Lista completa de todas las transacciones realizadas
- **Reporte de Stock Mínimo**: Productos que han alcanzado o están por debajo del stock mínimo
- **Reporte de Unidades Vendidas**: Cantidad total de unidades vendidas por producto
- **Reporte de Importe Total**: Ingresos totales acumulados por producto

Todos los reportes se pueden visualizar en tablas y contienen información detallada para análisis.

## Modelo de Datos

### Clase Usuario

```java
- codigoUsuario: int
- usuario: String
- contrasena: String (encriptada con BCrypt)
```

### Clase Cliente

```java
- codigoCliente: int
- nombres: String
- apellidos: String
- direccion: String
- telefono: String
- dni: String
```

### Clase Producto

```java
- codigoProducto: int
- nombre: String
- precio: double
- stockActual: int
- stockMinimo: int
- stockMaximo: int
```

### Clase Venta

```java
- codigoVenta: int
- codigoCliente: int
- codigoProducto: int
- cantidad: int
- precio: double
- fecha: String
- IGV: double (18%)
```

## Requisitos del Sistema

- Sistema Operativo: Windows, Linux o macOS
- Memoria RAM: Mínimo 512 MB
- Espacio en disco: 50 MB
- JDK 8 o superior instalado

## Instalación y Configuración

### Paso 1: Descargar el Proyecto

```bash
git clone <URL_del_repositorio>
cd Final
```

### Paso 2: Compilar el Proyecto

Usando línea de comandos:

```bash
javac -d bin -cp src src/*/*.java
```

O utilizando un IDE como IntelliJ IDEA:

1. Abrir el archivo Final.iml
2. El IDE detectará automáticamente la configuración del proyecto
3. Compilar mediante Build > Build Project

### Paso 3: Ejecutar la Aplicación

```bash
java -cp bin gui.FrmLogin
```

Alternativamente, desde el IDE presionar Run o F10.

## Uso de la Aplicación

### Iniciar Sesión

1. Ejecutar la aplicación
2. Ingresar usuario y contraseña en la pantalla de login
3. Las credenciales por defecto están almacenadas en `datos/usuarios.txt`

### Navegación Principal

Una vez autenticado, el menú principal ofrece las siguientes opciones:

- **Mantenimiento**: Acceder a la gestión de clientes y productos
- **Ventas**: Registrar nuevas transacciones de venta
- **Almacén**: Actualizar inventario y visualizar stock
- **Reportes**: Generar y visualizar análisis de datos
- **Sesión**: Cerrar sesión

### Operaciones Comunes

#### Agregar Cliente

1. Mantenimiento > Clientes
2. Hacer clic en "Nuevo"
3. Completar formulario con datos del cliente
4. Guardar cambios

#### Registrar Venta

1. Ventas > Ingresar Venta
2. Seleccionar cliente y producto
3. Especificar cantidad a vender
4. Confirmar transacción
5. El sistema calcula automáticamente el total con IGV

#### Generar Reporte

1. Reportes > Seleccionar tipo de reporte deseado
2. Los datos se cargan automáticamente en una tabla
3. Usar opciones de filtrado o exportación si están disponibles

## Persistencia de Datos

La aplicación utiliza archivos de texto plano para almacenar información:

- `usuarios.txt`: Credenciales de usuario
- `clientes.txt`: Información de clientes registrados
- `productos.txt`: Catálogo de productos
- `ventas.txt`: Historial de transacciones
- `correlativos.txt`: Secuencias para generación de códigos

Estos archivos se encuentran en la carpeta `datos/` y se actualizan automáticamente al realizar cambios.

## Seguridad

- Contraseñas encriptadas mediante BCrypt
- Validación de usuario antes de acceder al sistema
- Control de sesiones
- No se almacenan contraseñas en texto plano

## Mantenimiento y Extensibilidad

El proyecto está diseñado para ser mantenible y extensible:

- Separación clara entre lógica de negocio (clases) e interfaz (gui)
- Uso de abstracciones (clase Reporte abstracta)
- Estructura modular con responsabilidades bien definidas
- Fácil adición de nuevos tipos de reportes

Para agregar un nuevo reporte:

1. Crear nueva clase que extienda `Reporte`
2. Implementar método `obtenerDatos()`
3. Agregar opción en FrmReportes.java

## Limitaciones Conocidas

- Persistencia basada en archivos de texto (considerar base de datos SQL para producción)
- No incluye respaldo automático de datos
- Interfaz gráfica limitada a Swing
- No soporta concurrencia múltiple

## Mejoras Futuras Propuestas

- Implementar base de datos relacional (MySQL, PostgreSQL)
- Agregar sistema de respaldo automático
- Mejorar interfaz gráfica con frameworks modernos (JavaFX)
- Incluir autenticación de dos factores
- Implementar búsqueda y filtrado avanzado en reportes
- Agregar exportación a Excel/PDF de reportes
- Soporte para múltiples usuarios concurrentes
- Historial de auditoría completo
- Gestión de proveedores
- Sistema de devoluciones

## Dependencias

- JDK 8+
- Librería BCrypt (incluida)

## Notas de Desarrollo

El proyecto fue desarrollado bajo estándares educativos con énfasis en:

- Aplicación de algoritmos fundamentales
- Uso eficiente de estructuras de datos (ArrayList)
- Principios de POO (encapsulación, herencia)
- Manejo de eventos en interfaz gráfica
- Persistencia de datos en archivos
- Validación de entrada de usuario

## Contacto y Soporte

Para reportar problemas o sugerencias, contactar con el equipo de desarrollo a través de los canales oficiales de la institución educativa.

## Licencia

Este proyecto fue desarrollado como trabajo académico en el Ciclo 2, Módulo 1 de Algoritmos y Estructuras de Datos en el Instituto CIBERTEC.

## Autores

Proyecto grupal desarrollado como evaluación final del curso de Algoritmos y Estructuras de Datos.

- Jholby Samame
- Rafael Ponte
- Ronald Jaime
- Vicente Rodriguez
---

Última actualización: Marzo 2026

