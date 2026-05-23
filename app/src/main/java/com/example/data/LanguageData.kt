package com.example.data

data class Exercise(
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)

data class CodeExample(
    val title: String,
    val code: String,
    val explanation: String
)

data class TechDetail(
    val id: String,
    val name: String,
    val category: String,
    val iconName: String, // name of Material system icon
    val concept: String,
    val origin: String,
    val commonUses: List<String>,
    val examples: List<CodeExample>,
    val bestPractices: List<String>,
    val quickCheatSheet: List<Pair<String, String>>, // Item -> Description
    val exercises: List<Exercise>
)

object LanguageData {
    val languages = listOf(
        TechDetail(
            id = "git",
            name = "Git & GitHub",
            category = "Control de Versiones",
            iconName = "MergeType",
            concept = "Git es un sistema de control de versiones distribuido de código abierto que permite registrar el historial de cambios en archivos de texto. GitHub es un repositorio y plataforma en la nube que hospeda proyectos colaborativos usando Git.",
            origin = "Creado por Linus Torvalds en 2005 para el desarrollo del kernel de Linux, tras perder el acceso gratuito a BitKeeper. Buscaba velocidad, descentralización absoluta y eficiencia para proyectos masivos.",
            commonUses = listOf(
                "Gestión colaborativa de código fuente en equipos de todos los tamaños.",
                "Sistemas de Integración Continua y Despliegue Continuo (CI/CD) guiados por eventos.",
                "Rastreo minucioso e histórico de cambios y depuración de errores mediante retrocesos en el tiempo (git revert).",
                "Gestión paralela de características (branching) sin interferir en la versión estable de producción."
            ),
            examples = listOf(
                CodeExample(
                    title = "Flujo básico de confirmación de cambios",
                    code = "git init\ngit add .\ngit commit -m \"Feat: Add authentication flow\"\ngit push origin main",
                    explanation = "Inicializa un repositorio, agrega todos los archivos modificados al área de preparación, guarda una instantánea local con un mensaje semántico, y sube los cambios a la rama principal remota."
                ),
                CodeExample(
                    title = "Trabajar con Ramas (Branching)",
                    code = "git checkout -b feature/login\n# ... escribir código ...\ngit add login.kt\ngit commit -m \"Add UI for login\"\ngit checkout main\ngit merge feature/login",
                    explanation = "Crea y se mueve a una rama temporal para desarrollar el inicio de sesión de manera aislada, confirma los cambios, regresa a 'main' y fusiona el trabajo."
                )
            ),
            bestPractices = listOf(
                "Escribe commits atómicos: un solo cambio lógico o corrección por commit.",
                "Escribe mensajes descriptivos en presente imperativo (ej. 'Fix: Resolve layout overflow', evite 'Hice cambios').",
                "Mantén tu archivo .gitignore actualizado para evitar subir credenciales, archivos binarios de compilación o carpetas locales como .gradle o .env.",
                "Haz un git pull frecuente antes de empezar a trabajar para mitigar conflictos complejos de fusión con otros desarrolladores."
            ),
            quickCheatSheet = listOf(
                "git init" to "Inicializa un nuevo repositorio de Git local en el directorio actual.",
                "git clone <url>" to "Clona un repositorio remoto en una nueva carpeta local.",
                "git status" to "Muestra el estado de los archivos modificados, agregados u omitidos.",
                "git add <archivo>" to "Añade un archivo al área de indexación/preparación (staging area).",
                "git commit -m '<msg>'" to "Registra de forma permanente los archivos indexados con un mensaje.",
                "git checkout -b <nombre>" to "Crea una nueva rama y se traslada inmediatamente a ella.",
                "git merge <rama>" to "Fusiona la rama especificada con la rama actualmente activa.",
                "git push origin <rama>" to "Envía confirmaciones locales a la rama homónima en el servidor remoto.",
                "git pull" to "Descarga los cambios de tu repositorio remoto y los fusiona de inmediato.",
                "git log" to "Muestra el historial interactivo de todos los commits de la rama actual."
            ),
            exercises = listOf(
                Exercise(
                    question = "¿Qué comando de Git se utiliza exclusivamente para descargar cambios del servidor remoto y aplicarlos de inmediato al código local?",
                    options = listOf("git fetch", "git pull", "git merge", "git clone"),
                    correctAnswerIndex = 1,
                    explanation = "git pull descarga (fetch) y de inmediato integra/fusiona (merge) las modificaciones remotas en tu directorio de trabajo actual."
                ),
                Exercise(
                    question = "¿Para qué se utiliza el archivo '.gitignore' en la raíz de un proyecto?",
                    options = listOf(
                        "Para almacenar contraseñas seguras de la aplicación.",
                        "Para definir qué archivos y directorios no deben ser seguidos ni guardados por Git.",
                        "Para guardar una copia de seguridad en caso de fallos de disco.",
                        "Para acelerar la velocidad de carga de GitHub."
                    ),
                    correctAnswerIndex = 1,
                    explanation = ".gitignore indica a Git explícitamente cuáles archivos locales (como builds temporales o configuraciones del IDE) omitir del rastreo."
                )
            )
        ),
        TechDetail(
            id = "cobol",
            name = "COBOL",
            category = "Legado (Legacy)",
            iconName = "Terminal",
            concept = "COBOL (COmmon Business-Oriented Language) es un lenguaje imperativo, estructurado y de alto nivel orientado principalmente al procesamiento masivo de transacciones comerciales y financieras.",
            origin = "Desarrollado en 1959 por el comité de fabricantes CODASYL con un rol preponderante de la científica de computación Grace Hopper. El objetivo fue diseñar un lenguaje portable de aspecto similar al inglés para máquinas de oficina pública y privada.",
            commonUses = listOf(
                "Procesamiento masivo de transacciones por lotes (batch processing) en el corazón financiero internacional.",
                "Gestión de sistemas heredados (mainframes) en bancos e instituciones públicas nacionales.",
                "Cálculos de contabilidad general, nóminas industriales e inventarios heredados que exigen alta precisión numérica."
            ),
            examples = listOf(
                CodeExample(
                    title = "El clásico Hola Mundo en COBOL",
                    code = "IDENTIFICATION DIVISION.\nPROGRAM-ID. HELLO-WORLD.\nPROCEDURE DIVISION.\n    DISPLAY 'HOLA DESARROLLADORES'.\n    STOP RUN.",
                    explanation = "Un programa básico que demuestra las dos divisiones fundamentales: la identificación jerárquica obligatoria del script y la división de procedimientos para imprimir un literal en consola."
                ),
                CodeExample(
                    title = "Declaración de variables numéricas y texto",
                    code = "DATA DIVISION.\nWORKING-STORAGE SECTION.\n01 WS-NAME    PIC X(15) VALUE 'CARLOS'.\n01 WS-SALARIO PIC 9(5)V99 VALUE 25000.50.\nPROCEDURE DIVISION.\n    DISPLAY 'EMPLEADO: ' WS-NAME.\n    DISPLAY 'SALARIO:  ' WS-SALARIO.",
                    explanation = "Muestra la DATA DIVISION donde las variables de almacenamiento persistente se configuran estructuradas en niveles de registro (01) especificando imágenes de tipo (X para strings y 9 para enteros)."
                )
            ),
            bestPractices = listOf(
                "Respeta la rígida alineación de columnas heredada de la época de las tarjetas perforadas (Área A en columnas 8-11, Área B en 12-72) en mainframes.",
                "Usa nombres de variables autoexplicativos en lugar de abreviaciones oscuras; el lenguaje se diseñó para leerse casi como inglés nativo.",
                "Evita de forma absoluta el uso de saltos incondicionales 'GO TO', favorece procedimientos estructurados empleando 'PERFORM'.",
                "Finaliza siempre cada sentencia lógica con un punto final '.' para evitar errores drásticos de interpretación en el compilador."
            ),
            quickCheatSheet = listOf(
                "IDENTIFICATION DIVISION." to "Define el nombre del programa, el autor y la información del proyecto.",
                "ENVIRONMENT DIVISION." to "Asocia el software lógico con los discos, archivos y hardware de entrada-salida.",
                "DATA DIVISION." to "Estructura todas las variables de memoria interna y los formatos de registro.",
                "PROCEDURE DIVISION." to "Aloja el código imperativo correspondiente al algoritmo del programa.",
                "DISPLAY 'Texto'" to "Escribe información textual o variables en la salida predeterminada del sistema.",
                "ACCEPT variable" to "Consigue entrada de consola o valores de fecha dinámicos provistos por el sistema.",
                "PERFORM UNTIL ..." to "Crea bucles lógicos que se repiten iterativamente hasta cumplirse la condición dada.",
                "ADD A TO B GIVING C" to "Suma dos valores numéricos explícitamente guardando el resultado preciso en C.",
                "STOP RUN." to "Finaliza de manera ordenada y segura el proceso lógico actual."
            ),
            exercises = listOf(
                Exercise(
                    question = "¿Cuál división de un programa COBOL se dedica exclusivamente a declarar las variables temporales y de almacenamiento de datos?",
                    options = listOf("PROCEDURE DIVISION", "ENVIRONMENT DIVISION", "DATA DIVISION", "IDENTIFICATION DIVISION"),
                    correctAnswerIndex = 2,
                    explanation = "La DATA DIVISION (y su WORKING-STORAGE SECTION) es donde se declaran formalmente todas las variables y estructuras del programa."
                ),
                Exercise(
                    question = "¿Qué significa el formateador astronómico 'PIC X(10)' al declarar un campo en COBOL?",
                    options = listOf(
                        "Una variable entera de hasta 10 dígitos binarios.",
                        "Una variable alfanumérica (texto) con una longitud fija de 10 caracteres.",
                        "Un puntero interno con capacidad decimal de alta precisión.",
                        "Un arreglo numérico de tamaño flotante."
                    ),
                    correctAnswerIndex = 1,
                    explanation = "'PIC X(10)' representa un formato de imagen ('picture') alfanumérico que ocupa exactamente 10 bytes de memoria."
                )
            )
        ),
        TechDetail(
            id = "html",
            name = "HTML",
            category = "Frontend",
            iconName = "Html",
            concept = "HTML (HyperText Markup Language) es el estándar internacional de formateo lógico que define la estructura esencial y semántica de las páginas distribuidas en el World Wide Web.",
            origin = "Ideado por el científico inglés Sir Tim Berners-Lee en el CERN en 1991 como un formato plano legible por computadores sencillos que permitiera compartir artículos científicos hiperenlazados.",
            commonUses = listOf(
                "Estructura troncal y distribución semántica de portales de internet y blogs mundiales.",
                "Formularios dinámicos para capturar entradas de usuario en ecosistemas de comercio electrónico.",
                "Contenedor para incrustar scripts de JavaScript y estilos visuales CSS en navegadores.",
                "Maquetación universal de correos electrónicos corporativos transaccionales."
            ),
            examples = listOf(
                CodeExample(
                    title = "Estructura de un documento HTML5",
                    code = "<!DOCTYPE html>\n<html>\n<head>\n    <title>Mi Diccionario</title>\n</head>\n<body>\n    <main>\n        <h1>Estructuras</h1>\n        <p>Aprende frontend.</p>\n    </main>\n</body>\n</html>",
                    explanation = "Muestra la estructura base: declaración de doctype, cabecera de metadatos del sitio, cuerpo de visualización, y marcas contenedoras semánticas (<main>, <h1>, <p>)."
                ),
                CodeExample(
                    title = "Formulario Semántico Accesible",
                    code = "<form action=\"/submit\" method=\"POST\">\n    <label for=\"email-input\">Correo:</label>\n    <input type=\"email\" id=\"email-input\" name=\"email\" required>\n    <button type=\"submit\">Suscribirse</button>\n</form>",
                    explanation = "Un formulario que conecta limpiamente un label de accesibilidad con su input respectivo de tipo validador automático de formato email."
                )
            ),
            bestPractices = listOf(
                "Escribe siempre etiquetas semánticas (<header>, <nav>, <article>, <footer>) en lugar del uso excesivo de contenedores planos <div> sin valor para el SEO.",
                "Acompaña siempre tus etiquetas <img> con su atributo alternativo descriptivo 'alt=<descripcion>' para garantizar la accesibilidad a lectores de pantalla.",
                "Declara el atributo global 'lang' en la etiqueta principal <html> para asistir a los navegadores con la traducción o lectura mecánica.",
                "Usa etiquetas de entrada con tipos específicos (type='email', type='number', type='tel') para habilitar teclados nativos móviles enriquecidos."
            ),
            quickCheatSheet = listOf(
                "<!DOCTYPE html>" to "Instrucción introductoria al navegador de que el documento procesado usa HTML5.",
                "<html>" to "Contenedor absoluto raíz que envuelve absolutamente todo el documento HTML.",
                "<head>" to "Contenedor de metadatos invisibles, título de pestaña, enlaces a hojas de estilo y scripts.",
                "<body>" to "Cuerpo principal visible que aloja todo el contenido visual representable de la web.",
                "<h1> a <h6>" to "Jerarquía de encabezados semánticos de contenido (siendo <h1> el primario).",
                "<p>" to "Representa un bloque de párrafo de texto continuo común.",
                "<a href='url'>" to "Crea un hiperenlace pinchable hacia recursos locales o de internet.",
                "<img src='...' alt='...'>" to "Inserta un elemento multimedia de imagen con texto alternativo obligatorio.",
                "<ul> y <li>" to "Define listas de viñetas no ordenadas y cada uno de sus elementos asociados.",
                "<div style='...'>" to "Contenedor genérico de bloque habitualmente utilizado para diseño de interfaz."
            ),
            exercises = listOf(
                Exercise(
                    question = "¿Cuál de las siguientes etiquetas HTML5 está especialmente diseñada para representar la sección principal autónoma con navegación que típicamente se repite arriba en todo el portal?",
                    options = listOf("<head>", "<nav>", "<section>", "<aside>"),
                    correctAnswerIndex = 1,
                    explanation = "<nav> especifica bloques de enlaces dedicados exclusivamente para la navegación estructural del sitio."
                ),
                Exercise(
                    question = "¿Qué atributo obligatorio de la etiqueta '<img>' asegura que los usuarios invidentes comprendan el contenido gráfico del elemento?",
                    options = listOf("src", "title", "href", "alt"),
                    correctAnswerIndex = 3,
                    explanation = "El atributo 'alt' (alternative text) suministra la transcripción audible o textual de la imagen si esta no logra cargarse."
                )
            )
        ),
        TechDetail(
            id = "python",
            name = "Python",
            category = "Backend & Inteligencia Artificial",
            iconName = "Settings",
            concept = "Python es un lenguaje de programación multiparadigma, interpretado, de alto nivel y tipado dinámico, mundialmente aclamado por su sintaxis compacta y parecida al inglés moderno.",
            origin = "Creado a finales de los años 80 por Guido van Rossum en el CWI en los Países Bajos como sucesor de ABC. El lenguaje fue diseñado para priorizar la productividad mental del programador por encima del costo de procesamiento de máquina.",
            commonUses = listOf(
                "Entrenamiento de modelos de Inteligencia Artificial, Redes Neuronales y Procesamiento de Lenguaje Natural.",
                "Análisis masivo de grandes conjuntos de datos (Big Data) e ingeniería matemática (Pandas, NumPy).",
                "Backend de servidores web robustos y modulares (Django, Flask, FastAPI).",
                "Creación de scripts de automatización rápidos (scripts de administración de sistemas y web scraping)."
            ),
            examples = listOf(
                CodeExample(
                    title = "Comprensión de Listas (List Comprehension)",
                    code = "numeros = [1, 2, 3, 4, 5, 6]\npares_al_cuadrado = [x**2 for x in numeros if x % 2 == 0]\nprint(pares_al_cuadrado)\n# Salida: [4, 16, 36]",
                    explanation = "Una técnica idiomática súper rápida para filtrar elementos y aplicar operaciones matemáticas complejas en un iterable condensándolo en una línea clara."
                ),
                CodeExample(
                    title = "Lectura Contextual Segura de Archivos",
                    code = "with open('datos.txt', 'r', encoding='utf-8') as archivo:\n    contenido = archivo.read()\n    print(contenido)\n# El archivo se cierra automáticamente al salir del bloque 'with'",
                    explanation = "Usa administradores de contexto ('with') para abrir flujos de salida con garantías absolutas de cierre seguro, aún bajo accidentes lógicos."
                )
            ),
            bestPractices = listOf(
                "Sigue al pie de la letra las pautas estéticas oficiales PEP 8 (sangrías estrictas de 4 espacios por nivel para robustecer bloqueos).",
                "Usa nombres de funciones y variables en formato snake_case (ej. calcular_impuesto) y constantes en mayúsculas.",
                "Escribe anotaciones de tipo (Type Hinting) en parámetros de funciones complejas para disminuir problemas lógicos tempranos.",
                "Aprovecha al máximo herraseguras y robustas como entornos virtuales (.venv) para no ensuciar la paquetería base de tu sistema operativo."
            ),
            quickCheatSheet = listOf(
                "def mi_funcion():" to "Sintaxis estándar de definición de una función de llamada reutilizable.",
                "len(lista)" to "Expide el conteo exacto de ítems contenidos en una estructura o un string.",
                "range(inicio, fin)" to "Produce una lista implícitamente indexada de valores lógicos de iteración paso a paso.",
                "[x for x in data]" to "Sintaxis para compresión de listas que reduce iteración masiva de código.",
                "import modulo" to "Importación integrada de fragmentos, módulos o librerías externas completas.",
                "try: / except Error:" to "Intercepta excepciones lógicas en tiempo de ejecución salvaguardando el hilo del programa.",
                "print(f'{val}')" to "Formatted-strings que interpolan dinámicamente variables en literales de texto de consola.",
                "zip(lista_a, lista_b)" to "Combina elementos correspondientes de varios iterables en una única tupla de pares."
            ),
            exercises = listOf(
                Exercise(
                    question = "¿Cómo se define de manera válida una estructura de función reutilizable en el estándar de Python?",
                    options = listOf("def mi_metodo():", "function mi_metodo()", "func mi_metodo()", "sub mi_metodo()"),
                    correctAnswerIndex = 0,
                    explanation = "En Python se utiliza la palabra reservada 'def' (definir) para establecer declaraciones de métodos o funciones."
                ),
                Exercise(
                    question = "¿Qué resultado se obtiene al ejecutar: 'print([x for x in [1, 2, 3] if x > 1])'?",
                    options = listOf("[1, 2, 3]", "[2, 3]", "[1]", "Un error lógico de compilación"),
                    correctAnswerIndex = 1,
                    explanation = "La list comprehension recorre el arreglo e introduce en la nueva lista únicamente los elementos mayores a 1."
                )
            )
        ),
        TechDetail(
            id = "javascript",
            name = "JavaScript",
            category = "Frontend & Servidores Web",
            iconName = "Code",
            concept = "JavaScript es un lenguaje dinámico de alto nivel, liviano, interpretado por navegadores, con funciones de primera clase y arquitectura orientada a la manipulación dinámica de eventos.",
            origin = "Creado en 1995 por Brendan Eich en Netscape. Inicialmente llamado Mocha y luego LiveScript, fue completado y entregado en apenas 10 días para otorgarle un atisbo de dinamismo interactivo a la web.",
            commonUses = listOf(
                "Añadir total interactividad en interfaces web cliente mediante bibliotecas (React, Vue, Angular).",
                "Creación de APIs REST y microservicios acelerados en el lado servidor vía ambientes asíncronos (Node.js, Deno).",
                "Desarrollo híbrido y nativo de aplicaciones móviles de alta calidad (React Native).",
                "Definición y control de bases de datos no relacionales que almacenan datos como documentos JSON nativos (MongoDB)."
            ),
            examples = listOf(
                CodeExample(
                    title = "Uso extendido de Promesas asíncronas",
                    code = "async function obtenerUsuario(id) {\n    try {\n        const respuesta = await fetch(`/api/usuarios/\$id`);\n        const datos = await respuesta.json();\n        return datos;\n    } catch (error) {\n        console.error('Error al descargar:', error);\n    }\n}",
                    explanation = "Muestra la implementación moderna asíncrona de obtención remota de datos estructurados, usando 'async/await' y atrapado de errores locales."
                ),
                CodeExample(
                    title = "Manipulación de colecciones (Map & Filter)",
                    code = "const productos = [\n    { nombre: 'Café', precio: 10 },\n    { nombre: 'Taza', precio: 15 }\n];\nconst caros = productos\n    .filter(p => p.precio > 12)\n    .map(p => p.nombre);\n// caros = ['Taza']",
                    explanation = "Usa funciones de orden superior inmutables para filtrar elementos que superen un criterio y transformarlos en un arreglo simple."
                )
            ),
            bestPractices = listOf(
                "Declara variables de preferencia inmutables usando 'const', de lo contrario usa 'let'. Evita de mutar memoria global declarando con el obsoleto 'var'.",
                "Prefiere utilizar el operador estricto de igualdad de tres símbolos '===' sobre el operador blando '==' para eludir coacciones imprevistas de tipo.",
                "Estructura llamadas concurrentes en bloques asíncronos bien diseñados gestionando errores mediante try-catch estructurados.",
                "Moduliza tus archivos exportando de manera estándar (ES Modules) para optimizar la carga del empaquetador."
            ),
            quickCheatSheet = listOf(
                "const x = 10" to "Establece un enlace local inmutable de asignación que previene alteración posterior.",
                "let y = 20" to "Establece un enlace de variable con permiso explícito de reasignación estructurada.",
                "() => { ... }" to "Sintaxis compacta de funciones flecha ('arrow functions') que conservan el enlace léxico de 'this'.",
                "fetch(url)" to "Petición asíncrona estándar montada en promesas para conseguir recursos nativos remotos.",
                "JSON.parse(txt)" to "Analiza una cadena estructurada convirtiéndola de inmediato en un objeto de JS.",
                "setTimeout(f, ms)" to "Programa la activación asíncrona diferida de un trozo de lógica por los milisegundos dados.",
                "array.forEach(...)" to "Operador de recorrido interactivo plano sobre colecciones de datos secuenciales.",
                "export default fn" to "Expone una función para que archivos externos procedan a importarla limpia."
            ),
            exercises = listOf(
                Exercise(
                    question = "¿Cuál es la principal diferencia semántica en tiempo de ejecución al asignar variables declaradas con 'const' en vez de 'let'?",
                    options = listOf(
                        "'const' es global y 'let' pertenece estrictamente al bloque local.",
                        "'const' no admite la reasignación de su referencia en memoria, mientras que 'let' sí.",
                        "'const' consume más recursos que 'let' en motores modernos.",
                        "No existe diferencia alguna relevante."
                    ),
                    correctAnswerIndex = 1,
                    explanation = "'const' establece una constante espacial que no puede volver a asociarse a un nuevo valor mediante operadores de reasignación."
                ),
                Exercise(
                    question = "¿Qué operador utilizarías para certificar si el tipo y el contenido del valor comparado coinciden estrictamente?",
                    options = listOf("==", "===", "=", "!="),
                    correctAnswerIndex = 1,
                    explanation = "El operador '===' representa coincidencia estricta sin mutación implícita de tipos de datos en la evaluación."
                )
            )
        ),
        TechDetail(
            id = "sql",
            name = "SQL",
            category = "Bases de Datos Relacionales",
            iconName = "Database",
            concept = "SQL (Structured Query Language) es el lenguaje especializado estándar del estándar computacional relacional para administrar, alterar, insertar y consultar conjuntos lógicos organizados en tablas interconectadas.",
            origin = "Concebido originalmente por IBM en la década de los 70 basándose en los supuestos algebraicos de Edgar Frank Codd. Inicialmente llamado SEQUEL, fue el primer manejador relacional masificado para acceso estructurado.",
            commonUses = listOf(
                "Almacenamiento de historiales de compras transaccionales bancarias de alta concordancia ACID.",
                "Búsquedas indexadas complejas que exigen múltiples filtros, filtros de fecha y correlaciones simultáneas.",
                "Estructuración de esquemas de datos rígidos para resguardar la consistencia transaccional.",
                "Generación de reportes de inteligencia comercial integrando métricas y agregados extensos."
            ),
            examples = listOf(
                CodeExample(
                    title = "Búsqueda vinculada compleja (INNER JOIN)",
                    code = "SELECT usuarios.nombre, pedidos.total, pedidos.fecha\nFROM usuarios\nINNER JOIN pedidos ON usuarios.id = pedidos.usuario_id\nWHERE pedidos.total > 1500\nORDER BY pedidos.fecha DESC;",
                    explanation = "Combina registros correspondientes de usuarios y transacciones comerciales basándose en su ID compartido, filtrando compras de alta gama e indexando cronológicamente."
                ),
                CodeExample(
                    title = "Insertar y actualizar datos",
                    code = "INSERT INTO usuarios (nombre, email) \nVALUES ('Elena Robles', 'elena@dev.com');\n\nUPDATE usuarios \nSET email = 'elena_nuevo@dev.com' \nWHERE id = 5;",
                    explanation = "Sintaxis estándar para registrar nuevas tuplas y actualizar campos de forma segura bajo delimitadores de clave primaria para evitar modificaciones en toda la tabla."
                )
            ),
            bestPractices = listOf(
                "Coloca filtros condicionales robustos 'WHERE' en tus comandos 'UPDATE' o 'DELETE', de lo contrario corres el riesgo de alterar o vaciar accidentalmente absolutamente toda la tabla.",
                "Usa transacciones (BEGIN TRANSACTION / COMMIT) cuando ejecutes flujos de escrituras críticas paralelas.",
                "Utiliza consultas parametrizadas (Prepared Statements) para neutralizar por completo brechas de seguridad catastróficas por inyección SQL.",
                "Crea índices explícitos sobre columnas que sean de uso reiterado dentro de los filtros 'WHERE' de tus consultas de producción."
            ),
            quickCheatSheet = listOf(
                "SELECT * FROM t" to "Saca absolutamente todos los campos e historiales existentes dentro de la tabla dada.",
                "WHERE cond" to "Filtra el cargado final de las consultas limitando a las condiciones lógicas precolocadas.",
                "INNER JOIN t2 ON ..." to "Relaciona de forma estricta los cruzamientos correspondientes a las llaves de ambas tablas.",
                "GROUP BY col" to "Agrupa los resultados recopilados para hacer cálculos matemáticos con funciones agregadas.",
                "ORDER BY col DESC" to "Establece el orden de salida de la lista de forma decreciente o ascendente.",
                "INSERT INTO t (col)" to "Registra una nueva fila o conjunto de valores dentro del esquema de la tabla de destino.",
                "UPDATE t SET col=v" to "Modifica los campos del registro correspondiente a las restricciones seleccionadas.",
                "LIMIT n" to "Usa esto para truncar el volumen de resultados de retorno agilizando las respuestas."
            ),
            exercises = listOf(
                Exercise(
                    question = "¿Qué cláusula estándar de SQL restrictivo se requiere imperativamente para agrupar registros con el fin de procesar métricas como SUM o AVG?",
                    options = listOf("ORDER BY", "HAVING", "GROUP BY", "WHERE"),
                    correctAnswerIndex = 2,
                    explanation = "GROUP BY asocia los historiales homónimos reuniendo registros individuales en subconjuntos listos para agregaciones."
                ),
                Exercise(
                    question = "¿Qué desastre computacional de seguridad se mitiga utilizando sentencias preparadas parametrizadas en lugar de strings interpolados directamente?",
                    options = listOf(
                        "Desbordamiento de memoria caché",
                        "Inyección maliciosa de comandos SQL",
                        "Desconexión del socket del servidor de datos",
                        "Bloqueo estricto de tablas"
                    ),
                    correctAnswerIndex = 1,
                    explanation = "Las Prepared Statements separan de forma tajante el comando SQL primario de las variables dinámicas, neutralizando la inyección SQL."
                )
            )
        ),
        TechDetail(
            id = "kotlin",
            name = "Kotlin",
            category = "Móviles & Desarrollo Android",
            iconName = "Smartphone",
            concept = "Kotlin es un lenguaje moderno, estáticamente tipado, multiplataforma y concurrente, completamente interoperable con Java y diseñado para erradicar errores comunes como la excepción por puntero nulo.",
            origin = "Presentado al mundo por el fabricante de herramientas computacionales JetBrains en 2011. El objetivo principal fue crear un compilador industrial ultra veloz que mejorara radicalmente las verbosidades sintácticas de Java.",
            commonUses = listOf(
                "Estándar primario oficial de desarrollo de aplicaciones móviles nativas para dispositivos Android.",
                "Desarrollo multiplataforma para compartir lógica compartida en iOS, Escritorios y Web (Kotlin Multiplatform).",
                "Backend moderno asíncrono haciendo uso masivo de su motor interno de Corrutinas ligeras (Spring Boot, Ktor).",
                "Ecosistemas estructurados para análisis formal de datos computacionales."
            ),
            examples = listOf(
                CodeExample(
                    title = "Seguridad nula (Null Safety) y Data Classes",
                    code = "data class Programador(val nombre: String, val lenguajeFav: String?)\n\nval dev = Programador(\"Sofía\", null)\nval largoFav = dev.lenguajeFav?.length ?: 0\nprint(\"Largo: \$largoFav\")",
                    explanation = "Muestra una clase inmutable de almacenamiento de datos y el operador de llamada segura combinada con coalescencia nula (Elvis Operator) para mitigar NPEs."
                ),
                CodeExample(
                    title = "Corrutinas asíncronas ligeras",
                    code = "import kotlinx.coroutines.*\n\nfun main() = runBlocking {\n    launch {\n        delay(1000L)\n        println(\"¡Tareas completadas de fondo!\")\n    }\n    println(\"Arrancando...\")\n}",
                    explanation = "Lanza una tarea asíncrona no bloqueante de fondo en un microhilo concurrente (corrutina) sin congelar ni desperdiciar recursos del procesador."
                )
            ),
            bestPractices = listOf(
                "Usa variables de preferencia inmutables 'val' por omisión, solo emplea reasignaciones con 'var' cuando sea estrictamente obligatorio por lógica.",
                "Aprovecha al máximo las facilidades de la Null Safety provistas por el compilador; evita eludir protecciones físicas con el operador peligroso '!!'.",
                "Utiliza los operadores funcionales fluidos (.map, .filter, .flatmap) suministrados directamente en su biblioteca estándar.",
                "Saca total provecho de las clases selladas (sealed classes) al estructurar modelos de estado de pantallas (UI States) exhaustivos."
            ),
            quickCheatSheet = listOf(
                "val x = 1" to "Establece una variable de solo lectura inmutable (se traduce en final en compilación final de la JVM).",
                "var y = 2" to "Establece una variable legible con permiso de alteración posterior del dato en memoria.",
                "val n: String?" to "Uso de la interrogación para obligar al compilador a rastrear nulos potenciales del campo.",
                "obj?.let { ... }" to "Bloque que ejecuta un algoritmo exclusivamente si el objeto evaluado es diferente a nulo.",
                "x ?: defValue" to "Operador de coincidencia nula (Elvis Operator) que devuelve el valor derecho si el izquierdo es nulo.",
                "suspend fun" to "Indica que este método puede pausar de manera cooperativa su ejecución sin bloquear el hilo físico.",
                "when(val)" to "Estructura de comprobación exhaustiva tipo Switch mucho más potente y auditable.",
                "data class User(...)" to "Crea automáticamente getters, setters, hashCode, y toString para el almacenamiento limpio de variables."
            ),
            exercises = listOf(
                Exercise(
                    question = "¿Qué operador utilizarías para asegurar un valor por defecto si una llamada segura sobre un campo opcional nulo devuelve null?",
                    options = listOf("?", "!!", "?:", "?.let"),
                    correctAnswerIndex = 2,
                    explanation = "El operador Elvis (?:) comprueba el valor izquierdo y, ante un resultado nulo, redirige inmediatamente al valor de descarte opcional."
                ),
                Exercise(
                    question = "¿Cuál es la principal ventaja de declarar variables bajo la palabra reservada 'val'?",
                    options = listOf(
                        "Adquieren un tamaño elástico dinámico automático.",
                        "Garantizan inmutabilidad de la variable mitigando efectos secundarios imprevistos.",
                        "Obligan a que la variable solo contenga números flotantes.",
                        "Permiten llamadas sin inicializar campos."
                    ),
                    correctAnswerIndex = 1,
                    explanation = "'val' (value) previene la sobreescritura accidental del objeto resguardando la inmutabilidad de la estructura computacional."
                )
            )
        ),
        TechDetail(
            id = "cpp",
            name = "C++",
            category = "Sistemas & Alto Rendimiento",
            iconName = "Power",
            concept = "C++ es un lenguaje de programación multiparadigma, compilado y de tipado estático, famoso por su control de memoria físico milimétrico y por ser la base de muchos sistemas operativos modernos.",
            origin = "Creado en 1979 por Bjarne Stroustrup en Bell Labs como una extensión directa de C orientada a agregar clases con encapsulación. Buscaba dotar al bajo nivel clásico de abstracciones poderosas sin penalizaciones de desempeño.",
            commonUses = listOf(
                "Programación de sistemas operativos, drivers de tarjetas de video y motores de videojuegos de última generación (Unreal Engine).",
                "Desarrollo de bases de datos de alta envergadura y programas de control industrial en tiempo real.",
                "Motores físicos de simulación científica y algoritmos de alta frecuencia de corretaje financiero."
            ),
            examples = listOf(
                CodeExample(
                    title = "Uso Seguro de Exclusiones de Memoria (Smart Pointers)",
                    code = "#include <iostream>\n#include <memory>\n\nstruct Recurso {\n    Recurso() { std::cout << \"Recurso Creador\\n\"; }\n    ~Recurso() { std::cout << \"Recurso Liberador\\n\"; }\n};\n\nint main() {\n    std::unique_ptr<Recurso> ptr = std::make_unique<Recurso>();\n    // La memoria se libera automáticamente al salir del ámbito de ejecución\n}",
                    explanation = "Demuestra la RAII (Resource Acquisition Is Initialization) de C++ moderno empleando smart pointers para mitigar completamente las fugas de memoria tradicionales."
                ),
                CodeExample(
                    title = "Estructuras de Control y Manipulación de Vectores",
                    code = "#include <iostream>\n#include <vector>\n#include <algorithm>\n\nint main() {\n    std::vector<int> nums = {3, 1, 4, 1, 5};\n    std::sort(nums.begin(), nums.end());\n    for(int n : nums) {\n        std::cout << n << \" \";\n    }\n}",
                    explanation = "Sintaxis estándar de manipulación de estructuras nativas elásticas secuenciales utilizando algoritmos de la biblioteca integrada STL."
                )
            ),
            bestPractices = listOf(
                "Nunca utilices asignaciones desnudas de memoria con 'new' o 'delete' de estilo antiguo; prefiere 'std::unique_ptr' y 'std::shared_ptr'.",
                "Evita de forma absoluta el uso de macros 'define' globales, prefiere el uso estructurado de variables asignadas bajo calidicadores 'constexpr'.",
                "Pasa variables complejas o de gran peso estructural por referencia constante (const std::string& texto) para omitir copias pesadas innecesarias.",
                "Escribe destructores limpios con liberadores virtuales ante el desarrollo de esquemas jerárquicos orientados a objetos."
            ),
            quickCheatSheet = listOf(
                "#include <lib>" to "Directiva de preprocesamiento que instruye al enlazador a incluir cabeceras integradas.",
                "std::cout << x" to "Escribe valores o strings secuenciados al hilo estándar de salida del shell.",
                "std::vector<T>" to "Crea un contenedor dinámico secuencial elástico de almacenamiento en el montón (heap).",
                "std::unique_ptr<T>" to "Puntero inteligente con dueño y control absoluto único sobre la asignación del objeto.",
                "std::make_unique<T>()" to "Instancia de forma segura un smart pointer eludiendo dobles ejecuciones destructoras.",
                "&variable" to "Obtiene de forma física el puntero o la dirección numérica hexadecimal del objeto en memoria.",
                "*puntero" to "Accede al contenido real de la variable apuntada por la dirección del puntero.",
                "constexpr" to "Fuerza la evaluación matemática o computacional del valor a suceder en tiempo de compilación física."
            ),
            exercises = listOf(
                Exercise(
                    question = "¿Qué puntero inteligente de C++ moderno se apropia de la pertenencia exclusiva sobre un recurso en memoria asegurizando su destrucción sin fugas?",
                    options = listOf("std::shared_ptr", "std::unique_ptr", "std::weak_ptr", "std::auto_ptr"),
                    correctAnswerIndex = 1,
                    explanation = "std::unique_ptr es el propietario único y exclusivo sobre un recurso limitándolo a un único constructor en su ciclo de vida actual."
                ),
                Exercise(
                    question = "¿Qué beneficio inmediato aporta el calificador 'constexpr' asignado a variables matemáticas?",
                    options = listOf(
                        "Permite cambiar el tipo de variable en ejecución.",
                        "Fuerza a evaluar y resolver la operación durante la fase de compilación física, logrando velocidad pura al ejecutar el binario.",
                        "Esconde la variable en el mapa del sistema operativo.",
                        "Protege los punteros contra escrituras cruzadas por hilos paralelos."
                    ),
                    correctAnswerIndex = 1,
                    explanation = "'constexpr' ejecuta las asignaciones antes de construir tu binario ejecutable, eliminando cómputo innecesario en tiempo real."
                )
            )
        )
    )
}
