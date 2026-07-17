# Desarrollo de un Sistema de Gestión de Pedidos con POO

El sistema de gestión de pedidos de una tienda en línea necesita ser refactorizado para mejorar su estructura y mantenibilidad. El objetivo es implementar un sistema robusto y escalable utilizando principios avanzados de Programación Orientada a Objetos. El sistema debe manejar la creación, modificación y cancelación de pedidos, así como la gestión de productos y clientes.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Implementación de programación orientada a objetos (POO) - avanzado |
| **Nivel** | senior-l3 |
| **Tipo** | practical |
| **Tiempo estimado** | 10-12 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: JDK 17+, Maven 3.9+, IDE con soporte Java.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Ejecuta `mvn compile` en la raíz. Si no hay errores, estás listo.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Modelado de Dominio

**Objetivo:** Definir las clases y relaciones necesarias para representar el dominio del sistema de gestión de pedidos.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Identifica los principales componentes del sistema (pedidos, productos, clientes) y sus atributos y comportamientos.
- Define las relaciones entre estos componentes (asociación, agregación, composición).
- Establece las restricciones y reglas de negocio que deben ser aplicadas (por ejemplo, un producto no puede tener un precio negativo).

**Entregable:** Diagrama de clases y descripción de las relaciones y reglas de negocio.

<details>
<summary>Pistas de conocimiento</summary>

- Considera la abstracción y encapsulamiento al definir tus clases.
- Piensa en cómo las clases deben interactuar entre sí.

</details>

### Fase 2: Implementación de Clases y Métodos

**Objetivo:** Implementar las clases y métodos definidos en la fase anterior, asegurando el correcto manejo de excepciones y la utilización de colecciones.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Implementa las clases identificadas en la fase anterior.
- Define los métodos necesarios para crear, modificar y cancelar pedidos, así como para gestionar productos y clientes.
- Aplica el manejo de excepciones para manejar situaciones inesperadas (por ejemplo, un producto no encontrado).
- Utiliza colecciones para almacenar y manipular datos (por ejemplo, listas de productos o pedidos).

**Entregable:** Código fuente de las clases y métodos implementados.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda utilizar principios de POO como herencia y polimorfismo donde sea apropiado.
- Considera el uso de interfaces y clases abstractas para definir contratos y comportamientos comunes.

</details>

### Fase 3: Aplicación de Patrones de Diseño

**Objetivo:** Aplicar patrones de diseño orientados a objetos para mejorar la estructura y mantenibilidad del sistema.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Identifica patrones de diseño adecuados para el sistema (por ejemplo, Factory, Singleton, Observer).
- Implementa los patrones de diseño seleccionados en el código.
- Asegura que los patrones aplicados mejoren la estructura y mantenibilidad del sistema.

**Entregable:** Código fuente con los patrones de diseño aplicados.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que los patrones de diseño son soluciones reutilizables a problemas comunes en el diseño de software.
- Evalúa el impacto de cada patrón en la estructura y mantenibilidad del sistema.

</details>

### Fase 4: Pruebas Unitarias

**Objetivo:** Implementar pruebas unitarias para verificar el correcto funcionamiento de las clases y métodos implementados.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Define casos de prueba para cada clase y método implementado.
- Implementa las pruebas unitarias utilizando una herramienta de pruebas unitarias.
- Verifica que las pruebas unitarias cubran todos los casos de prueba definidos.

**Entregable:** Código fuente de las pruebas unitarias implementadas.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que las pruebas unitarias deben ser independientes y verificar el comportamiento esperado de cada unidad de código.
- Utiliza herramientas de pruebas unitarias para automatizar la ejecución de las pruebas.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un patrón de diseño y cómo se aplica en el contexto de tu sistema de gestión de pedidos?
- **paraQueSirve**: ¿Para qué sirve el manejo de excepciones en tu sistema y cómo lo implementaste?
- **comoSeUsa**: ¿Cómo utilizaste colecciones en tu sistema y por qué elegiste esas colecciones?
- **erroresComunes**: ¿Qué errores comunes encontraste al implementar las pruebas unitarias y cómo los solucionaste?
- **queDecisionesImplica**: ¿Qué decisiones tomaste al aplicar patrones de diseño en tu sistema y por qué?

## Criterios de Evaluacion

- Definición clara de clases y relaciones en el dominio del sistema.
- Implementación correcta de clases y métodos con manejo de excepciones y utilización de colecciones.
- Aplicación adecuada de patrones de diseño orientados a objetos.
- Implementación de pruebas unitarias que cubran todos los casos de prueba definidos.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
