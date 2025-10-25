# Sistema de Gestión de Seguros (MVP)

Este proyecto sencillo pero completo implementa 4 funcionalidades clave, con enfoque TDD/BDD ligero, plan de pruebas ágil y código documentado con JavaDoc.

- Plan de pruebas detallado y cronograma simulado: ver `PLAN_PRUEBAS.md`.
- Documentación técnica (descripción, arquitectura y metodología): ver `DOCUMENTACION_TECNICA.md`.

## Funcionalidades

1) Calculadora de Primas (servicio/CalculadoraPrimas.java)
- Algoritmo simple de riesgo considerando: edad, ocupación, historial de siniestros, dependientes y tipo de póliza.
- Reporte explicativo del cálculo.

2) Motor de Recomendaciones (servicio/RecomendadorPolizas.java)
- Puntúa pólizas del catálogo según perfil del cliente y presupuesto.
- Devuelve top N recomendaciones con explicación.

3) Notificaciones Automáticas (servicio/ServicioNotificaciones.java)
- Detecta vencimientos a 30 días.
- Genera recordatorios de pago recurrentes.

4) Analítica de Siniestralidad (servicio/AnaliticaSiniestros.java)
- Estadísticas por tipo y por mes.
- Promedio de monto reclamado.

## Estructura
- src/modelo: Entidades y enums (Cliente, Poliza, Siniestro, etc.)
- src/servicio: Servicios para las 4 funcionalidades
- src/Main.java: Demo rápida
- src/TestRunner.java: Pruebas estilo BDD/TDD minimalistas
- PLAN_PRUEBAS.md: Plan de pruebas ágil con casos y criterios
- DOCUMENTACION_TECNICA.md: Descripción, arquitectura y metodología aplicada

## Requisitos
- Java 17+ (probado con javac/java estándar)

## Cómo compilar y ejecutar

Compilar todo:

```bash
javac -d out $(find src -name "*.java")
```

Ejecutar pruebas (TestRunner):

```bash
java -cp out TestRunner
```

Ejecutar demo (Main):

```bash
java -cp out Main
```

Si ves caracteres extraños en acentos, fuerza UTF-8:

```bash
JAVA_TOOL_OPTIONS="-Dfile.encoding=UTF-8" java -cp out Main
```

## Enfoque TDD/BDD
- Se partió de los criterios de PLAN_PRUEBAS.md.
- Se escribieron pruebas mínimas en `TestRunner` (RED), se implementó código hasta pasar (GREEN) y se ajustó/refactorizó lo necesario (REFACTOR).
- Los escenarios cubren casos representativos: bajo riesgo, descuentos por historial, recomendaciones por presupuesto/perfil, notificación de vencimiento, y analítica básica.

## Próximos pasos (opcionales)
- Sustituir TestRunner por JUnit 5 y agregar cobertura.
- Persistencia simple para clientes/pólizas/siniestros.
- Canalización CI con build, lint y pruebas automáticas.
