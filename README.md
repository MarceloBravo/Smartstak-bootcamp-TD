# SmartTask

Aplicación de ejemplo para gestionar tareas (trabajo del módulo de Java).

## Requisitos

- JDK 17 o superior
- Maven 3.x

## Compilar y ejecutar

1. Compilar y empaquetar con Maven:

```
mvn clean package
```

2. Ejecutar el JAR generado:

```
java -jar target/smarttask.jar
```

Alternativa (ejecución desde clases compiladas):

```
mvn compile
java -cp target/classes com.smarttask.Main
```

## Ejecutar tests

```
mvn test
```

## Estructura del proyecto (breve explicación)

La aplicación está en `smarttask/src/main/java/com/smarttask` y se organiza en paquetes:

- `controllers`: contiene `GestorTarea` (coordinador de flujo entre vista y servicios).
- `models`: clases de dominio como `Tarea`, `TareaNormal`, `TareaUrgente` y la utilidad `GenerarId`.
- `enums`: `Prioridad` para representar niveles de prioridad.
- `factories`: `TareaFactory` para crear instancias de tareas según parámetros (patrón Factory).
- `repository`: `TareasRepository` que encapsula la persistencia en memoria de las tareas (patrón Repository).
- `services`: `GestorTareasService` con la lógica de negocio y operaciones sobre tareas (patrón Service).
- `views`: `TareaView` que centraliza la presentación/entrada de datos de usuario (simulación de vista simple).
- `interfaces`: contiene interfaces usadas por controladores, servicios y repositorios para permitir pruebas y desacoplamiento.

### Notas de diseño

- Uso de interfaces para facilitar testeo y separación de responsabilidades.
- `TareaFactory` centraliza la creación de distintos tipos de tareas.
- `GenerarId` administra la generación de identificadores únicos para las tareas.
- El `pom.xml` está configurado para Java 17 y crea un JAR ejecutable mediante `maven-assembly-plugin`.
- Se implementan principios SOLID y clean code para mantenibilidad del proyecto y fácil comprención de los módulos.

### Extras
- Se creó la documentación con JAVADoc accesible desde el archivo smarttask\target\site\apidocs\index.html.

Obs.: Sólo el controlador GestorTarea tiene documemntación de acuerdo a los solicitado en la consigna del trabajo: "`Documentar la clase principal con JavaDoc`".
- Se creó el informe de covertura de código con Jacoco el cual es accesible desde el archivo smarttask\target\site\jacoco\index.html.

Obs.: Sólo el controlador GestorTarea.java tiene implementados test unitarios de acuerdo a lo solicitado en la consigna del proyecto: `Crear clase de pruebas GestorTareasTest.java` y `Asegurar una cobertura mínima del 80% del código base`.




