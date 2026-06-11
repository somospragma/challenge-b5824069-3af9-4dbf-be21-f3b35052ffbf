# Implementación de un Sistema de Procesamiento de Pagos Reactivo

En un sistema de procesamiento de pagos, se reciben eventos de múltiples fuentes (como tarjetas de crédito, débito y billeteras digitales) que deben ser procesados de manera reactiva para asegurar la resiliencia, escalabilidad y confiabilidad del sistema. El sistema debe manejar flujos de eventos provenientes de estos orígenes, validar las transacciones, y asegurar que los pagos sean procesados de manera idempotente y consistente.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Programación Reactiva |
| **Nivel** | junior-l1 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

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

### Fase 1: Configuración del Sistema de Pagos

**Objetivo:** Establecer un sistema básico que pueda recibir y validar eventos de pago de diferentes fuentes.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Identificar y modelar las fuentes de eventos de pago (tarjetas de crédito, débito y billeteras digitales).
- Definir las reglas de validación para cada tipo de evento de pago.
- Implementar un sistema que pueda recibir y validar estos eventos.

**Entregable:** Sistema básico que recibe y valida eventos de pago.

<details>
<summary>Pistas de conocimiento</summary>

- Considera la idempotencia en el procesamiento de eventos.
- Piensa en cómo manejar diferentes tipos de eventos de manera eficiente.

</details>

### Fase 2: Manejo de Flujos de Eventos

**Objetivo:** Implementar la capacidad de manejar flujos de eventos de manera reactiva, asegurando la resiliencia y escalabilidad del sistema.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Utilizar operadores reactivos para manejar los flujos de eventos de pago.
- Asegurar que el sistema pueda manejar múltiples eventos concurrentes de manera eficiente.
- Implementar mecanismos de resiliencia para manejar posibles fallos en las fuentes de eventos.

**Entregable:** Sistema que maneja flujos de eventos de pago de manera reactiva.

<details>
<summary>Pistas de conocimiento</summary>

- Explora diferentes operadores reactivos y cómo pueden ser aplicados en este contexto.
- Piensa en cómo asegurar que el sistema sea resiliente ante posibles fallos.

</details>

### Fase 3: Aseguramiento de la Confiabilidad

**Objetivo:** Implementar mecanismos para asegurar la confiabilidad del sistema en el procesamiento de pagos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementar mecanismos de idempotencia para asegurar que los pagos sean procesados de manera consistente.
- Asegurar que el sistema pueda recuperarse de posibles fallos y continuar operando de manera eficiente.
- Evaluar y ajustar la configuración del sistema para asegurar la confiabilidad en diferentes escenarios.

**Entregable:** Sistema que asegura la confiabilidad en el procesamiento de pagos.

<details>
<summary>Pistas de conocimiento</summary>

- Explora diferentes estrategias para asegurar la idempotencia en el procesamiento de eventos.
- Piensa en cómo hacer que el sistema sea capaz de recuperarse de posibles fallos.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son los operadores reactivos y cómo se aplican en el procesamiento de eventos?
- **paraQueSirve**: ¿Para qué sirven los mecanismos de idempotencia en el procesamiento de pagos?
- **comoSeUsa**: ¿Cómo se utilizan los operadores reactivos para manejar flujos de eventos?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar un sistema reactivo y cómo se pueden evitar?
- **queDecisionesImplica**: ¿Qué decisiones implica asegurar la confiabilidad en un sistema reactivo?

## Criterios de Evaluacion

- Implementación de un sistema básico que recibe y valida eventos de pago.
- Uso de operadores reactivos para manejar flujos de eventos.
- Implementación de mecanismos de idempotencia y resiliencia.
- Aseguramiento de la confiabilidad en el procesamiento de pagos.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
