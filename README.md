# Inventario Fast Service

Aplicacion Java Swing para administrar productos, existencias, ventas y tickets de una tienda de alimentos.

## Tecnologias

- Java 8 o superior
- NetBeans / Apache Ant
- Swing
- XAMPP
- MySQL
- JDBC

## Base de datos

1. Abre XAMPP e inicia **MySQL**.
2. Abre `http://localhost/phpmyadmin`.
3. La aplicacion crea automaticamente la base configurada, las tablas y los productos iniciales si el usuario MySQL tiene permisos.
4. Si necesitas importar el esquema manualmente, crea o selecciona primero la base configurada en `config/inventory.properties` y luego importa `src/sql/schema.sql`.

Principales tablas:

- `products`: nombre, stock, precio e imagen.
- `cart_items`: productos actualmente en el carrito.
- `sales`: encabezado de las ventas.
- `sale_items`: detalle de cada venta.

Credenciales de MySQL y administrador:

- Archivo: `config/inventory.properties`
- Archivo modelo: `config/inventory.properties.example`
- Credenciales de demostracion iniciales del programa: `admin` / `1234`
- Usuario MySQL predeterminado: `root`
- Contraseña MySQL predeterminada: vacia

Para empezar, copia `config/inventory.properties.example` como `config/inventory.properties` y ajusta la configuracion local si hace falta. `config/inventory.properties` esta excluido de Git; no publiques ahi contrasenas personales. Las credenciales `admin` / `1234` son solo de demostracion y no deben usarse en un sistema real.

## Ejecutar en NetBeans

1. Abre NetBeans.
2. Selecciona **File > Open Project**.
3. Abre la carpeta `inventario`.
4. El conector JDBC esta incluido en `lib/mysql-connector-j-8.4.0.jar` y configurado en Libraries.
5. Inicia el proyecto con **F6**.

La clase principal es `inventario.main`.

## Imprimir o guardar el ticket

Despues de una venta, abre el ticket y pulsa **Guardar PDF**. Se abrira un selector para elegir la carpeta y el nombre del archivo; el programa guardara el PDF y mostrara su ubicacion. El comprobante incluye el folio, la fecha y hora, los productos, el total, el pago recibido y el cambio.

## Recursos y archivos antiguos

El archivo `src/sql/schema.sql` es la unica fuente para crear las tablas y los productos iniciales. La aplicacion lo ejecuta al iniciar; tambien puedes importarlo desde phpMyAdmin.

Las imagenes usadas por la aplicacion estan dentro de `src/images`, separadas en:

- `backgrounds`: fondos de las pantallas.
- `icons`: iconos de botones y navegacion.
- `products`: imagenes del catalogo.

Los archivos del almacenamiento binario anterior y las imagenes que ya no se usan se conservaron localmente en `legacy/`; no forman parte de la aplicacion actual y esa carpeta esta excluida de Git.

## Ejecutar desde terminal

Primero compila el proyecto desde NetBeans (**Clean and Build**) y luego ejecuta desde la raiz del proyecto. NetBeans genera `dist/inventario.jar` y copia el conector en `dist/lib`:

```powershell
java -jar ".\dist\inventario.jar"
```
