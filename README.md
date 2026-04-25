# LoginSaucedemo

Proyecto de automatizacion UI con Java, Maven y Selenium WebDriver para validar el flujo de login en [SauceDemo](https://www.saucedemo.com/).

## Objetivo

Este repositorio contiene una automatizacion basica que:

- abre el sitio `https://www.saucedemo.com/`
- ingresa las credenciales de prueba
- ejecuta el inicio de sesion

Credenciales usadas actualmente:

- Usuario: `standard_user`
- Contrasena: `secret_sauce`

## Tecnologias

- Java
- Maven
- Selenium WebDriver `4.43.0`
- JUnit `4.13.2`
- WebDriverManager `6.1.0`

## Estructura del proyecto

```text
LoginSaucedemo/
|-- pom.xml
|-- src/
|   |-- main/
|   |   `-- java/com/davidgl/practica/Main.java
|   `-- test/
|       `-- java/login.java
`-- README.md
```

## Requisitos

- JDK compatible con la version configurada en `pom.xml`
- Maven instalado y disponible en la terminal
- Google Chrome instalado
- Conexion a internet para acceso a SauceDemo y descarga del driver si es necesario

## Dependencias

Las dependencias se gestionan desde `pom.xml`:

- `selenium-java`
- `junit`
- `webdrivermanager`

Para descargarlas:

```bash
mvn clean install
```

## Ejecucion

El codigo de automatizacion principal se encuentra en:

- [src/test/java/login.java](/abs/path/placeholder)

Actualmente el proyecto contiene la logica de login, pero no esta conectada todavia a un metodo de prueba JUnit ni a un punto de entrada ejecutable estandar. Antes de ejecutar por Maven de forma automatica, conviene ajustar:

- un metodo anotado con `@Test`
- una convencion de nombre de clase acorde a Java, por ejemplo `LoginTest`
- un punto de entrada valido si se desea correr como aplicacion

## Flujo automatizado actual

1. Inicializa ChromeDriver con WebDriverManager.
2. Abre SauceDemo.
3. Maximiza la ventana.
4. Ingresa usuario y contrasena.
5. Hace clic en el boton de login.
6. Cierra el navegador.

## Observaciones

- `src/main/java/com/davidgl/practica/Main.java` parece ser un archivo generado por plantilla y no forma parte del flujo de automatizacion.
- La clase `login` usa un metodo `main()` sin firma estandar de Java y sin anotaciones de prueba.
- Existe una variable `WebDriverWait` declarada pero aun no utilizada.

## Proximos pasos sugeridos

- Convertir `login.java` en una prueba JUnit ejecutable.
- Agregar validaciones despues del login.
- Separar localizadores y datos de prueba.
- Incorporar reportes o capturas en caso de error.

## Autor

Proyecto creado para practicas de automatizacion sobre SauceDemo.
