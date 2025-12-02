[![Open in Codespaces](https://classroom.github.com/assets/launch-codespace-2972f46106e565e64193e422d61a12cf1da4916b45550586e14ef0a7c637dd04.svg)](https://classroom.github.com/open-in-codespaces?assignment_repo_id=21810580)
## Tareas para el estudiante (versión estudiantes)

En esta versión, varios métodos clave están incompletos y marcados con `TODO` para que los implementes. Debes revisar y completar las siguientes tareas:

- **En la clase `Mama`:**
    - Implementa el método `getIniciales()` para obtener las iniciales del nombre completo en mayúsculas.
    - Implementa los métodos `esMenor`, `esMayor`, `esIgual` para comparar mamás por su `id`.

- **En la clase `Fecha`:**
    - Implementa los métodos `calcularEdadAnios`, `calcularEdadMeses`, `calcularEdadDias` para calcular la edad a partir de la fecha de nacimiento.

- **En la clase `Lactario`:**
    - Revisa y completa todos los métodos de gestión de mamás e hijos:
        - `agregarMama`, `eliminarMama`, `buscarMama`, `agregarHijo`, `eliminarHijo`, `buscarHijo`, `eliminar_hijo_mama`, `buscaHijo`, el constructor y cualquier método marcado como incompleto o con `TODO`.
    - Asegúrate de que la persistencia de datos (guardar y cargar desde archivos) funcione correctamente.
    - Implementa las validaciones necesarias (IDs únicos, nombre no vacío, edad vs fecha nacimiento, etc.).
    - Corrige cualquier método que esté incompleto, comentado o con lógica pendiente.

- **En las estructuras de datos personalizadas:**
    - Verifica que las listas, pilas, colas y árboles funcionen correctamente y que los métodos principales estén implementados.

- **En la interfaz de usuario (UI):**
    - Revisa los menús y opciones para asegurar que todas las funcionalidades estén conectadas y operativas.

### Pruebas unitarias que debes pasar

Se han preparado pruebas automáticas en la carpeta `src/miTest/` para validar tu implementación:

- `MamaInicialesTest`: Verifica que el método `getIniciales()` funcione correctamente.
- `MamaComparacionTest`: Valida la comparación de mamás por `id`.
- `FechaValidacionTest`: Comprueba que la edad calculada coincide con la fecha de nacimiento.
- `HijoEdadValidacionTest`: Verifica que la edad del hijo sea menor a 24 meses.
- `LactarioEstructurasTest` y `AppTest`: Validan la gestión de mamás e hijos en las estructuras y el funcionamiento general del sistema.

**Recomendación:** Antes de entregar, ejecuta todas las pruebas y asegúrate de que pasen correctamente. Revisa cada clase y método marcado con `TODO` o incompleto.

---
# Proyecto - Ejercicio Integrador de la Gestión de un Lactario #

## Descripción del Problema ##
Un lactario es un espacio dedicado y equipado para que las madres lactantes puedan extraerse leche de manera cómoda y segura durante su jornada laboral o académica. Este espacio garantiza la privacidad y la higiene necesarias para este proceso.

En el contexto de este proyecto, el lactario podría ser una aplicación o un módulo dentro de una aplicación más grande que permite a las madres registrar y gestionar información relacionada con la lactancia. Esto podría incluir el seguimiento de las sesiones de lactancia o extracción de leche, la cantidad de leche producida, y cualquier nota o observación que la madre desee registrar.

Además, el lactario podría proporcionar recursos y apoyo para las madres lactantes, como información sobre la lactancia, recordatorios para las sesiones de lactancia o extracción de leche, y una comunidad de apoyo donde las madres pueden compartir experiencias y consejos.

A continuación, se muestra la solución utilizando un diagrama de clases.

1. La clase Lactario podría tener atributos para almacenar información sobre las madres lactantes y sus sesiones de lactancia. Por ejemplo, podría tener una lista de objetos Mama y una lista de objetos Hijo. Cada objeto Mama podría almacenar información sobre una madre, como su nombre, y cada objeto Hijo podría almacenar información sobre un hijo, como su nombre y la cantidad de leche que consume.

La clase Lactario también podría tener métodos para agregar y eliminar madres e hijos, buscar madres e hijos por nombre, y otras operaciones relacionadas con la gestión de un lactario.

2. La clase Mama en este código representa a una madre en el contexto de un lactario. Implementa la interfaz Comparable, lo que significa que las instancias de esta clase pueden ser comparadas entre sí.

Los atributos de la clase Mama son:

id: Un identificador único para cada madre.
nombre: El nombre de la madre.
edad: La edad de la madre.
fechaNacimiento: La fecha de nacimiento de la madre.
hijos: Una lista doblemente enlazada de objetos Hijo. Cada objeto Hijo representa a un hijo de la madre.
La clase Mama tiene dos constructores:

El primer constructor toma un id, un nombre, una edad y una fechaNacimiento, y crea una nueva instancia de Mama con estos valores.
El segundo constructor toma los mismos parámetros que el primer constructor, además de una lista de hijos, y crea una nueva instancia de Mama con estos valores.


3. La clase Hijo en este código representa a un hijo en el contexto de un lactario.

Los atributos de la clase Hijo son:

id: Un identificador único para cada hijo.
nombre: El nombre del hijo.
edadMeses: La edad del hijo en meses.
edadDias: La edad del hijo en días.
fechaNacimiento: La fecha de nacimiento del hijo.
idMama: El identificador de la madre del hijo.
La clase Hijo tiene tres constructores:

El constructor por defecto, que no toma ningún argumento.
Un constructor que toma un id, un nombre, una edadDias, una edadMeses y una fechaNacimiento, y crea una nueva instancia de Hijo con estos valores.
Un constructor que toma los mismos parámetros que el segundo constructor, además de un idMama, y crea una nueva instancia de Hijo con estos valores.
La clase Hijo también tiene varios métodos getter y setter para obtener y establecer los valores de sus atributos.

Finalmente, la clase Hijo tiene un método toString() que devuelve una representación en cadena de la instancia de Hijo, en el formato "Hijo [id=ID, nombre=NOMBRE, edadMeses=EDADM, edadDias=EDADD, fechaNacimiento=FECHAN, idMama=IDM]".

La coleccióm de Mamas, se guarda en un árbol binario ordenado equilibrado, en donde el criterio de ordenamiento es por Id de la Madre,también utiliza una estructura tipo hash table, cuya entrada es el Id de la madre, se utilizan también dos listas doblemente ligadas, una para las madres y otras para los hijo.

Un objeto tipo Mama, puede contener una lista de dos objetos tipo hijos, eso se da cuando la madré proporciona lecha a mas de un bebe, por ejemplo en el caso de gemelos.


## Funcionalidades Implementadas ##
1. Gestión de Madres: Las madres podrían registrarse en la aplicación proporcionando detalles como su nombre, edad, fecha de nacimiento, etc. También podrían actualizar o eliminar su información.

2. Gestión de Hijos: La aplicación permitiría a las madres añadir, actualizar o eliminar información sobre sus hijos. Cada hijo tendría detalles como nombre, edad en meses y días, fecha de nacimiento, etc.

3. Gestión de Lactancia: Las madres podrían registrar la cantidad de leche que producen y la cantidad de leche que consumen sus hijos. También podrían ver un historial de sus sesiones de lactancia.

4. Solicitud de Recursos: Si el lactario proporciona recursos como bombas de leche o botellas, las madres podrían buscar estos recursos disponibles y solicitar un préstamo.

### Actualizaciones Recientes (2025-11) ###
- Migración de `Hashtable` a `HashMap` para acceso rápido por ID de mamá.
- Integración de una pila que rastrea el último ID capturado y métodos `getUltimoIdCapturado()` / `getUltimaMama()`.
- Corrección de la carga inicial: ahora cada mamá tiene su propia lista de hijos y los hijos se reasignan al iniciar leyendo `data/hijos.txt`.
- Submenú de ordenamiento en Opción 5 con criterios: Nombre, ID, Número de Hijos (desc), Edad (desc).
- Nuevas opciones de menú: 11 (Agregar hijo a mamá existente), 12 (Eliminar hijo existente).
- Persistencia inmediata: al agregar o eliminar un hijo se actualizan `data/mamas.txt` y `data/hijos.txt` sin esperar la salida.
- Validaciones agregadas: nombre de mamá y de hijos no puede estar en blanco; edad debe coincidir con fecha de nacimiento calculada; IDs deben ser únicos.
- Búsqueda parcial de nombre muestra detalle completo (ID, nombre, edad, fecha nacimiento, número de hijos).
- Visualización mejorada del árbol AVL y listado con formato tabular.
- Script `generate_diagram_watch.sh` para regenerar automáticamente el PNG del diagrama PlantUML al detectar cambios.
- Diagrama de flujo adicional para la opción Agregar Hijo (Opción 11).
- Sección de Errores Comunes agregada.

### Menú Actual ###
1. Ingresar nueva Mamá al Lactario
2. Baja Mamá del Lactario
3. Editar Datos Generales Mamá
4. Buscar Mamá por Nombres (parcial)
5. Mostrar Mamás por distintos criterios (submenú orden)
6. Buscar Mamá por ID
7. Mostrar Árbol de Mamás (AVL)
8. Mostrar Lista de Mamás por ID (inorden)
9. Mostrar Lista de Lactantes (hijos)
10. Ver último ID de mamá capturado
11. Agregar hijo a mamá existente
12. Eliminar hijo
99. Salir (guarda datos)


## Uso del Proyecto ##
El proyecto se puede compilar, probar y ejecutar utilizando los siguientes comandos:

make: Compila, prueba y ejecuta la aplicación.
make compile: Compila la aplicación.
make test: Ejecuta las pruebas unitarias.
make run: Ejecuta la aplicación.
make clean: Limpia los archivos binarios generados.
Contribución al Repositorio
Para contribuir al repositorio, se deben seguir los siguientes pasos:

Realizar los cambios necesarios en los archivos.
Agregar los cambios al área de preparación utilizando el comando git add ..
Hacer un commit de los cambios con un mensaje descriptivo utilizando el comando git commit -m "Descripción del cambio".
Enviar los cambios al repositorio remoto utilizando el comando git push origin main.

#### Este ejercicio implementa ####
      Un Sistema de Gestión de Lactario
        
      
## Diagrama de clase Lista

```mermaid
classDiagram
    class Lactario {
        -List<Mama> listaMamas
        -List<Hijo> listaHijos
        +agregarMama(Mama mama)
        +eliminarMama(String idMama)
        +buscarMamaPorNombre(String nombre)
        +agregarHijo(Hijo hijo)
        +eliminarHijo(String idHijo)
        +buscarHijoPorNombre(String nombre)
    }
    Lactario "1" --> "*" Mama: contiene
    Lactario "1" --> "*" Hijo: contiene
    class Mama {
        -String id
        -String nombre
        -int edad
        -Fecha fechaNacimiento
        -ListaDoblementeEnlazada<Hijo> hijos
        +Mama(String id, String nombre, int edad, Fecha fechaNacimiento)
        +Mama(String id, String nombre, int edad, Fecha fechaNacimiento, ListaDoblementeEnlazada<Hijo> hijos)
        +String getNombre()
        +void setNombre(String nombre)
        +String getId()
        +void setId(String id)
        +int getEdad()
        +void setEdad(int edad)
        +Fecha getFechaNacimiento()
        +void setFechaNacimiento(Fecha fechaNacimiento)
        +ListaDoblementeEnlazada<Hijo> getHijos()
        +void setHijos(ListaDoblementeEnlazada<Hijo> hijos)
        +boolean esMenor(Object q)
        +boolean esMayor(Object q)
        +boolean esIgual(Object q)
        +String toString()
    }
    class Fecha {
    }
    class ListaDoblementeEnlazada {
    }
    class Hijo {
    }
    Mama --> Fecha: tiene
    Mama --> ListaDoblementeEnlazada: tiene
    ListaDoblementeEnlazada --> Hijo: contiene

    class Hijo {
        -String id
        -String nombre
        -int edadMeses
        -int edadDias
        -Fecha fechaNacimiento
        -String idMama
        +Hijo()
        +Hijo(String id, String nombre, int edadDias, int edadMeses, Fecha fechaNacimiento)
        +Hijo(String id, String nombre, int edadDias, int edadMeses, Fecha fechaNacimiento, String idMama)
        +String getId()
        +void setId(String id)
        +String getNombre()
        +void setNombre(String nombre)
        +int getEdadMeses()
        +void setEdadMeses(int edadMeses)
        +int getEdadDias()
        +void setEdadDias(int edadDias)
        +Fecha getFechaNacimiento()
        +void setFechaNacimiento(Fecha fechaNacimiento)
        +String getIdMama()
        +void setIdMama(String idMama)
        +String toString()
    }
    class Fecha {
    }
    Hijo --> Fecha: tiene
    

    class Fecha {
        -Integer dia
        -Integer mes
        -Integer anio
        +Fecha(String s)
        +Fecha()
        +Fecha(int dia, int mes, int anio)
        +int getDia()
        +void setDia(int dia)
        +int getMes()
        +void setMes(int mes)
        +int getAnio()
        +void setAnio(int anio)
        +Fecha obtenerFechaSistema()
        +int calcularEdadMeses(Fecha fechaNacimiento)
        +int calcularEdadDias(Fecha fechaNacimiento)
        +String toString()
    }
    class ListaDoblementeEnlazada<T> {
        -Nodo<T> cabeza
        -int tamanio
        +ListaDoblementeEnlazada()
        +int getTamanio()
        +boolean esVacia()
        +void agregar(T valor)
        +void insertar(T valor, int pos)
        +T getValor(int pos)
        +void remover(int pos)
        +void limpiar()
        +void mostrar()
    }
    class Nodo<T> {
    }
    ListaDoblementeEnlazada --> Nodo: tiene
    class MenuOpciones{
        -lact: Lactario
        -fechaActual: Fecha
        +agregar_mama():
        +eliminar_mama():
        +editar_mama():
        +buscar_mama_id():
        +buscarMamaPorNombreParcial():
        +mostrar_arbol_mamas():
        +mostrar_lista_mamas():
        +mostrar_lista_lactantes():
        +mostrarTodasMamasConOrdenamiento():
        +agregar_hijo_a_mama():
        +eliminar_hijo():
        

    }
    MenuOpciones o-- Lactario: contiene

    Class Lista{

    }

    class Menu{
        -iOpc: MenuOpciones
        +lectura():void
        +imprimirMenu():void
        +salir():void
        
    }

    class Principal{
        +i1: Menu
        +main():void()
    }
   
    



```

[Editor en línea](https://mermaid.live/)

[Referencia-Mermaid](https://mermaid.js.org/syntax/classDiagram.html)

## Diagrama de clases UML con draw.io
El repositorio está configurado para crear Diagramas de clases UML con ```draw.io```. Para usarlo simplemente agrega un archivo con extensión ```.drawio.png```, das doble clic sobre el mismo y se activará el editor ```draw.io``` incrustado en ```VSCode``` para edición. Asegúrate de agregar las formas UML en el menú de formas del lado izquierdo (opción ```+Más formas```).

## Exportar Diagrama PlantUML a PNG
El archivo fuente del diagrama de clases está en `docs/diagrama_clases_lactario.puml`.

### Opción 1: Usando script
Instala PlantUML si no está disponible:
```bash
sudo apt update && sudo apt install -y plantuml
```
Ejecuta el script incluido:
```bash
bash generate_diagram.sh
```
Resultado esperado: `docs/diagrama_clases_lactario.png`.

### Opción 2: VSCode Extension
1. Instala la extensión "PlantUML".
2. Abre el archivo `.puml`.
3. Usa el comando "PlantUML: Preview Current Diagram" y luego exporta a PNG.

### Opción 3: Manual con jar
Descarga el jar:
```bash
wget https://github.com/plantuml/plantuml/releases/download/v1.2024.7/plantuml-1.2024.7.jar -O plantuml.jar
java -jar plantuml.jar -tpng docs/diagrama_clases_lactario.puml
```

## Diagrama de Flujo (Alta de Mamá)
```mermaid
flowchart TD
    A[Opción 1 Ingresar Mamá] --> B[Capturar ID único]
    B --> C{Nombre vacío?}
    C -->|Sí| C1[Re-pedir nombre]
    C -->|No| D[Capturar Edad]
    D --> E[Capturar Fecha Nacimiento]
    E --> F{Edad coincide?}
    F -->|No| D
    F -->|Sí| G[Capturar Hijos]
    G --> H{ID hijo=99?}
    H -->|No| G1[Validar único y guardar hijo] --> G
    H -->|Sí| I[Insertar Mamá en AVL + HashMap]
    I --> J[Persistencia diferida (al salir) / inmediata hijos]
```

## Diagrama de Flujo (Agregar Hijo - Opción 11)
```mermaid
flowchart TD
    A[Opción 11 Agregar Hijo] --> B[Capturar ID Mamá]
    B --> C{Existe Mamá?}
    C -->|No| C1[Mostrar error y salir]
    C -->|Sí| D[Mostrar datos actuales]
    D --> E[Capturar ID Hijo]
    E --> F{ID único?}
    F -->|No| F1[Re-pedir ID]
    F -->|Sí| G[Capturar Nombre Hijo]
    G --> H{Nombre vacío?}
    H -->|Sí| H1[Re-pedir Nombre]
    H -->|No| I[Capturar Edad Meses/Días]
    I --> J[Capturar Fecha Nacimiento]
    J --> K[Crear objeto Hijo]
    K --> L[Agregar a lista de hijos de Mamá]
    L --> M[Guardar data/mamas.txt y data/hijos.txt]
    M --> N[Mostrar confirmación]
```

## Errores Comunes y Soluciones
- ID duplicado (mamá o hijo): El sistema solicita nuevamente el ID hasta que sea único.
- Nombre vacío: Se muestra mensaje y se vuelve a pedir el nombre; no se acepta cadena vacía.
- Edad de mamá no coincide con fecha de nacimiento: Se recalcula y se indica la edad esperada; se pide nuevamente la edad y/o fecha.
- Fecha de nacimiento con formato incorrecto: Requiere formato DD/MM/AAAA; si falla el parseo se solicita reingresar.
- Eliminación de hijo inexistente: Se notifica y se cancela la operación sin cambios.
- Búsqueda parcial sin resultados: Se informa que no hay coincidencias.

## Uso de Script de Vigilancia de Diagrama
Para regenerar automáticamente el PNG al modificar `docs/diagrama_clases_lactario.puml`:
```bash
bash generate_diagram_watch.sh
```
Detén con Ctrl+C. Requiere `plantuml` instalado.


## Uso del proyecto con make

### Default - Compilar+Probar+Ejecutar
```
make
```
### Compilar
```
make compile
```
### Probar todo
```
make test
```
### Ejecutar App
```
make run
```
### Limpiar binarios
```
make clean
```
## Comandos Git-Cambios y envío a Autograding

### Por cada cambio importante que haga, actualice su historia usando los comandos:
```
git add .
git commit -m "Descripción del cambio"
```
### Envíe sus actualizaciones a GitHub para Autograding con el comando:
```
git push origin main
```
## Comandos individuales
### Compilar

```
find ./ -type f -name "*.java" > compfiles.txt
javac -encoding utf-8 -d bin -cp lib/junit-platform-console-standalone-1.5.2.jar @compfiles.txt
```
### Ejecutar ambos comandos en 1 sólo paso:
```
find ./ -type f -name "*.java" > compfiles.txt ; javac -encoding utf-8 -d bin -cp lib/junit-platform-console-standalone-1.5.2.jar @compfiles.txt
```

### Ejecutar Todas la pruebas locales de 1 Test Case
```
java -jar lib/junit-platform-console-standalone-1.5.2.jar -class-path bin --select-class miTest.AppTest
```
### Ejecutar 1 prueba local de 1 Test Case
```
java -jar lib/junit-platform-console-standalone-1.5.2.jar -class-path bin --select-method miTest.AppTest#appHasAGreeting
```
### Ejecutar App
```
java -cp bin miPrincipal.Principal
```
Los comandos anteriores están considerados para un ambiente Linux. [Referencia.](https://www.baeldung.com/junit-run-from-command-line)

## Notas de Persistencia ##
- Los archivos `data/mamas.txt` y `data/hijos.txt` se guardan al salir (opción 99) y también inmediatamente después de agregar o eliminar hijos (opciones 11 y 12).
- La carga inicial reconstruye las listas de hijos dentro de cada objeto `Mama` para reflejar correctamente el número de hijos en listados y ordenamientos.

## Validaciones ##
- Nombre de mamá y de hijo: no puede quedar en blanco (se pide nuevamente).
- Edad vs fecha nacimiento: se calcula edad real y debe coincidir para aceptar el registro/edición.
- IDs (mamá/hijo): deben ser únicos; se solicita nuevo ID si ya existe.
- Edad de hijo (<24 meses): la fecha de nacimiento capturada debe producir una edad menor a 24 meses; si es >=24 meses se rechaza y se solicita nueva fecha.

## Ordenamientos Disponibles (Opción 5) ##
- Nombre: alfabético ascendente.
- ID: numérico ascendente (alfanumérico si no es convertible).
- Número de Hijos: descendente (más hijos primero).
- Edad: descendente (mayor edad primero).

## Ejemplos de Uso (Transcripciones Consola) ##

### 1. Alta de Mamá con Validaciones (Opción 1)
```
*** INGRESAR MADRE ***
Fecha Actual:22/11/2025
DEBE INGRESAR UN ID QUE NO EXISTA
Introduce ID:001
DEBE INGRESAR UN ID QUE NO EXISTA
Introduce ID:017
Introduce Nombre MADRE (puede contener espacios): 
ERROR: El nombre no puede quedar en blanco. Ingrese nuevamente: Ana Cecilia
Introduce Edad MADRE:25
Introduce Fecha Nacimiento MADRE (DD/MM/AAAA): 01/01/2000
ERROR: La edad capturada (25) no coincide con la fecha de nacimiento.
    Según la fecha ingresada, la edad debería ser: 24 años.
    Por favor, verifique los datos e intente nuevamente.
Introduce Edad MADRE:24
Introduce Fecha Nacimiento MADRE (DD/MM/AAAA): 01/01/2000
*** CAPTURA DE HIJO/HIJA DE LA MADRE ***
Introduce ID Hijo/Hija (99 para Salir): 99
Captura Hijos/Hijas Finalizada
Insertado con éxito
```

### 2. Agregar Hijo a Mamá Existente (Opción 11)
```
*** AGREGAR HIJO A MAMÁ EXISTENTE ***
Introduce ID de la Mamá: 002
Mamá encontrada: Cecilia Buelna
Hijos actuales: 2
*** CAPTURA DE HIJO/HIJA ***
Introduce ID Hijo/Hija: 00203
Introduce Nombre Hijo/Hija: Bebé Nuevo
Introduce Edad en MESES: 3
Introduce Edad en DÍAS: 10
Introduce Fecha Nacimiento (DD/MM/AAAA): 12/08/2025
✓ Hijo agregado exitosamente a Cecilia Buelna
Datos de mamás guardados exitosamente en data/mamas.txt
Datos de hijos guardados exitosamente en data/hijos.txt
```

### 3. Eliminar Hijo (Opción 12)
```
*** ELIMINAR HIJO ***
Introduce ID del Hijo a eliminar: 00203
Hijo encontrado: Bebé Nuevo
Mamá: 002
¿Confirma la eliminación? (S/N): S
✓ Hijo eliminado exitosamente
Datos de mamás guardados exitosamente en data/mamas.txt
Datos de hijos guardados exitosamente en data/hijos.txt
```

### 4. Búsqueda Parcial por Nombre (Opción 4)
```
Introduce parte del Nombre (puede contener espacios): ana
Mamás encontradas con el nombre parcial: ana
============================================================
ID: 001
Nombre: Ana Lopez
Edad: 20 años
Fecha Nacimiento: 1/1/2004
Hijos registrados: 1
------------------------------------------------------------
ID: 006
Nombre: Juana
Edad: 34 años
Fecha Nacimiento: 12/12/2000
Hijos registrados: 1
------------------------------------------------------------
```

### 5. Ordenamiento (Opción 5) por Número de Hijos
```
*** MOSTRAR TODAS LAS MAMÁS ***
Seleccione criterio de ordenamiento:
1. Por Nombre (alfabético)
2. Por ID (numérico)
3. Por Número de Hijos (descendente)
4. Por Edad (descendente)
Opción: 3
======================================================================
MAMÁS ORDENADAS POR: NÚMERO DE HIJOS
======================================================================
ID: 002   | Nombre: Cecilia Buelna            | Edad:  31 | Hijos:  2
ID: 001   | Nombre: Ana Lopez                 | Edad:  20 | Hijos:  1
ID: 003   | Nombre: Bertha Armenta            | Edad:  18 | Hijos:  1
...
```

### 6. Persistencia Inmediata (Después de agregar/eliminar hijo)
Contenido de `data/hijos.txt` (fragmento):
```
"00101","Hija Ana Lopez","11","meses","04","dias","1/1/2024","001"
"00201","Gemelo1 Cecilia Buelna","00","meses","01","dias","24/3/2024","002"
"00202","Gemelo 2Buelna","17","meses","01","dias","24/3/2024","002"
"00203","Bebé Nuevo","03","meses","10","dias","12/8/2025","002"   <-- agregado
```
Tras eliminar:
```
"00203" ... (línea removida)
```

> Nota: La persistencia se realiza automáticamente en opciones 11 y 12 sin necesidad de salir del sistema. (Ubicación: `data/mamas.txt`, `data/hijos.txt`).

## Pruebas Automatizadas de Estructuras
Se añadieron pruebas específicas en la clase `miTest.LactarioEstructurasTest` para validar el comportamiento interno de las estructuras usadas en `Lactario`:

- HashMap (mapa de mamás):
    - Agregar una mamá nueva y recuperación inmediata (`buscarMama`).
    - Intento de inserción duplicada (mismo ID) debe retornar `false` y no sobrescribir.
    - Eliminación de mamá: asegura eliminación tanto del AVL como del HashMap.
- Pila (`pilaUltimosIds`):
    - La cima refleja siempre el último ID insertado.
    - La eliminación de una mamá no altera el histórico de la pila (se conserva el último ID capturado).

### Ejecutar solo estas pruebas
```bash
java -jar lib/junit-platform-console-standalone-1.5.2.jar -class-path bin --select-class miTest.LactarioEstructurasTest
```

### Resultado esperado (resumen)
```
testHashMapAddRetrieveDuplicateAndRemove() ✔
testPilaUltimoIdActualizado() ✔
```

Puede complementar agregando pruebas para:
- Eliminación masiva de hijos por ID de mamá (`eliminar_hijo_mama`).
- Consistencia entre `obtenerListaMamas()` (inorden AVL) y claves del HashMap.
- Caso límite: pila inicial vacía + alta secuencial.

## Diagrama de Clases Principal (Mermaid)

```mermaid
classDiagram
    class Mama {
        -id : String
        -nombre : String
        -edad : int
        -fechaNacimiento : Fecha
        -hijos : ListaDoblementeEnlazada<Hijo>
        +getIdNombreCompleto() : String
        +toString() : String
        ' Métodos TODO: getIniciales, esMenor, esMayor, esIgual
    }
    class Hijo {
        -id : String
        -nombre : String
        -edad : int
        -fechaNacimiento : Fecha
        +getIdNombreCompleto() : String
        +toString() : String
    }
    class Fecha {
        -dia : int
        -mes : int
        -anio : int
        ' Métodos TODO: validación, cálculo de edad
    }
    class Lactario {
        -mamas : ArbolAVL<Mama>
        -hijos : ArbolAVL<Hijo>
        +agregarMama()
        +buscarMama()
        +eliminarMama()
        +agregarHijo()
        +buscarHijo()
        +eliminarHijo()
        ' Métodos TODO: persistencia, validaciones
    }
    class ListaDoblementeEnlazada<T> {
        -cabeza : Nodo
        -cola : Nodo
        +agregar(T)
        +eliminar(T)
        +buscar(T)
    }
    class Nodo {
        -dato : Object
        -siguiente : Nodo
        -anterior : Nodo
    }
    class ArbolAVL<T> {
        -raiz : Nodo
        +insertar(T)
        +eliminar(T)
        +buscar(T)
    }
    Mama "1" --* "muchos" Hijo : hijos
    Mama "1" -- "1" Fecha : fechaNacimiento
    Hijo "1" -- "1" Fecha : fechaNacimiento
    Lactario "1" --* "muchos" Mama : mamas
    Lactario "1" --* "muchos" Hijo : hijos
    ListaDoblementeEnlazada "1" --* "muchos" Nodo : nodos
    ArbolAVL "1" --* "muchos" Nodo : nodos
```

Este diagrama representa las clases principales, atributos y relaciones del sistema lactario. Puedes visualizarlo directamente en VS Code o en [Mermaid Live Editor](https://mermaid.live/).
