# 💱 Challenge Conversor de Monedas

Un proyecto en **Java** que consume una **API de tasas de cambio** para realizar conversiones básicas entre distintas monedas desde consola.

Este reto fue desarrollado como práctica de:

- Consumo de APIs
- Manejo de JSON
- Uso de Gson
- Estructuras de control en Java
- Manejo de entradas por consola
- Buenas prácticas básicas con Git y GitHub

---

## 📌 Descripción

El programa muestra un menú en consola para que el usuario elija una conversión de moneda disponible.  
Una vez seleccionada la opción, el sistema consulta una API de tipo de cambio en tiempo real y calcula el valor convertido.

---

## 🚀 Funcionalidades

Las conversiones disponibles actualmente son:

1. **Dólar => Peso argentino**
2. **Peso argentino => Dólar**
3. **Dólar => Real brasileño**
4. **Real brasileño => Dólar**
5. **Dólar => Peso colombiano**
6. **Peso colombiano => Dólar**
7. **Salir**

---

## 🖥️ Vista del menú

```text
*********************************************************************
Sea bienvenido(a) al Conversor de Monedas =]

1) Dólar =>> Peso argentino
2) Peso argentino =>> Dólar
3) Dólar =>> Real brasileño
4) Real brasileño =>> Dólar
5) Dólar =>> Peso colombiano
6) Peso colombiano =>> Dólar
7) Salir
Elija una opción válida:
*********************************************************************
```

---

## 🛠️ Tecnologías utilizadas

- **Java 17**
- **Maven**
- **Gson**
- **HTTP Client de Java**
- **Git & GitHub**

---

## 📂 Estructura del proyecto

```text
src
└── main
    └── java
        └── com
            └── aluracursos
                └── challenge1
                    ├── calculos
                    │   └── Conversion.java
                    ├── modelos
                    │   ├── DatosMoneda.java
                    │   └── MostrarMenu.java
                    ├── principal
                    │   └── principal.java
                    └── service
                        └── ConsumoAPI.java
```

---

## ⚙️ Cómo funciona

1. El usuario selecciona una opción del menú.
2. El programa solicita la cantidad a convertir.
3. Se realiza una petición HTTP a la API de tasas de cambio.
4. La respuesta JSON se procesa con **Gson**.
5. Se extrae la tasa de conversión.
6. Se muestra el resultado final en consola.

---

## 🔑 Configuración de la API Key

Para evitar exponer la clave de la API en el código, se recomienda almacenarla en una **variable de entorno**.

### Nombre sugerido de la variable

```text
EXCHANGE_API_KEY
```

### Ejemplo en Java

```java
String apiKey = System.getenv("EXCHANGE_API_KEY");
```

Si la variable no está configurada, el programa no podrá consumir la API correctamente.

---

## ▶️ Ejecución del proyecto

### 1. Clonar el repositorio

```bash
git clone https://github.com/kokoro32/Challenge-Conversor-de-monedas.git
```

### 2. Entrar al proyecto

```bash
cd Challenge-Conversor-de-monedas
```

### 3. Compilar con Maven

```bash
mvn compile
```

### 4. Ejecutar el proyecto

Puedes correrlo desde IntelliJ IDEA o desde tu entorno Java configurado.

---

## 📷 Ejemplo de uso

```text
Ingrese una opción:
1

Ingrese el valor que deseas convertir:
100

El valor de 100 USD corresponde al valor final de =>>>> 85950.0 ARS
```
### Captura de pantalla de ejemplo de uso
![Captura del conversor](assets/Challenge-01.png)
---

## 📚 Aprendizajes aplicados

Durante este proyecto se practicaron conceptos como:

- Consumo de APIs REST
- Uso de `HttpClient`, `HttpRequest` y `HttpResponse`
- Parseo de JSON
- Manejo de excepciones
- Uso de listas
- Menús interactivos en consola
- Variables de entorno para proteger credenciales
- Control de versiones con Git

---

## 🔮 Posibles mejoras futuras

- Agregar más monedas
- Permitir que el usuario elija monedas dinámicamente
- Mostrar historial de conversiones
- Mejorar el formato de salida
- Agregar pruebas unitarias
- Crear una interfaz gráfica
- Manejar mejor errores de conexión o respuestas inválidas de la API

---

## 👨‍💻 Autor

Proyecto desarrollado por **Jorge Márquez** como parte de un reto de práctica en Java y consumo de APIs.

---

## 📄 Licencia

Este proyecto es de uso educativo y demostrativo.
