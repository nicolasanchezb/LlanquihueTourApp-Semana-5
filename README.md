# 📌 LlanquihueTourApp

## 📖 Descripción del proyecto

**LlanquihueTourApp** es una aplicación desarrollada en Java que permite gestionar información de personas vinculadas a una agencia de turismo en la Región de Los Lagos, Chile.

El sistema permite cargar datos desde archivos externos, almacenarlos en estructuras dinámicas y realizar operaciones básicas como visualización y búsqueda.

Este proyecto fue desarrollado como parte de una actividad académica enfocada en la **modularidad, reutilización de código y organización por paquetes**.

---

## 🧱 Arquitectura del proyecto

El sistema está organizado en los siguientes paquetes:

* **app** → Contiene la clase principal `Main`
* **model** → Clases de entidades (Persona)
* **service** → Lógica del negocio (búsquedas y manejo de datos)
* **util** → Lectura de archivos externos
* **data** → Archivo de datos `.txt`

---

## ⚙️ Funcionalidades

✔ Carga de datos desde archivo `.txt`
✔ Almacenamiento en `ArrayList`
✔ Visualización de registros por consola
✔ Búsqueda de personas por RUT
✔ Manejo de errores con `try-catch`
✔ Estructura modular por capas

---

## 📂 Formato del archivo de datos

El archivo debe estar ubicado en:

```
src/data/personas.txt
```

Y debe tener el siguiente formato:

```
Nombre,RUT,Tipo
Juan Perez,12345678-9,Guia
Maria Lopez,98765432-1,Operador
Pedro Soto,11111111-1,Proveedor
```

---

## ▶️ Cómo ejecutar el proyecto

1. Abrir el proyecto en IntelliJ IDEA
2. Verificar que el archivo `personas.txt` esté en `src/data/`
3. Ejecutar la clase:

```
app.Main
```

---

## 🧪 Ejemplo de ejecución

```
=== LISTA DE PERSONAS ===
Nombre: Juan Perez, RUT: 12345678-9, Tipo: Guia
Nombre: Maria Lopez, RUT: 98765432-1, Tipo: Operador
Nombre: Pedro Soto, RUT: 11111111-1, Tipo: Proveedor

=== BUSQUEDA ===
Encontrado: Nombre: Juan Perez, RUT: 12345678-9, Tipo: Guia
```

---

## 🛠 Tecnologías utilizadas

* Java JDK 17+ / 25
* IntelliJ IDEA
* Manejo de archivos (`BufferedReader`)
* Colecciones (`ArrayList`)

---

## 👨‍💻 Autor

Proyecto desarrollado como actividad académica de programación orientada a objetos y modularidad en Java.

---

## 📌 Nota

Este proyecto puede ser ampliado para incluir:

* Menú interactivo
* Filtros por tipo de persona
* Validación de datos avanzados
* Persistencia en base de datos
