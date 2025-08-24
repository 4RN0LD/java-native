# Guía: Crear un JAR con Métodos Nativos en C++ (JNI + Maven + MSVC)

Este documento describe los pasos necesarios para crear un proyecto Java que use **Java Native Interface (JNI)** con un método implementado en C++,
compilado con **Microsoft Visual Studio (MSVC)**, y empaquetado como un **.jar** que incluye el **.dll** nativo.

---

## 📝 Requisitos

- **Sistema operativo:** Windows 10 o superior
- **Compilador:** Microsoft Visual Studio (MSVC) con `cl.exe`
- **Java:** versión 21 o superior
- **Maven:** 3.9.9 o superior (o `mvnw` wrapper)

---

## ⚙️ Configuración

Antes de compilar el código nativo, es necesario asegurarse de que el compilador de Visual Studio está disponible.  
Abra la consola especial de Visual Studio:

```
x64 Native Tools Command Prompt for VS 2022
```

Ejecute el siguiente comando para verificar que el compilador está accesible:

```
cl
```

Esto debería mostrar información sobre la versión del compilador.  
En caso contrario, debe asegurarse de que Visual Studio está instalado con las herramientas de desarrollo en C++.

---

## ⚡ Comandos Maven

### 1. Generar los Headers JNI

```bash
mvn compile -Pgenerate-headers
```

Esto creará los archivos `.h` en:
```
target/generated-sources/jni/
```

### 2. Compilar DLL Nativo

```bash
mvn compile -Pnative-msvc
```

Esto generará el archivo `.dll` en:
```
target/generated-jni-headers/
```

### 3. Generar el `.jar` con el DLL embebido

```bash
mvn install
```

El `.jar` se encontrará en:
```
target/jni-first-project-1.0-SNAPSHOT.jar
```

El `.dll` estará incluido dentro del `.jar` en la carpeta `/generated-sources/natives/`.

---

## 🔍 Notas Finales

- Si deseas evitar la configuracion de las variables de entorno de Microsoft Visual Studio, ejecute Maven desde la terminal de Visual Studio (`x64 Native Tools Command Prompt`).
- Si quiere portar este proyecto a Linux, se debe crear un perfil con `g++` en lugar de `cl.exe`.
- JNI es poderoso pero debe usarse con cuidado: fugas de memoria y errores nativos pueden colapsar la JVM.

---

✍️ **Autor:** Arnold Norabuena  
📅 **Fecha:** Agosto 2025  
