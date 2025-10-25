# Plan de Pruebas Ágil - Sistema de Gestión de Seguros

## Información del Proyecto
**Proyecto:** Sistema de Gestión de Seguros - Conecta Seguros
**Fecha:** Octubre 2025
**Enfoque:** Test-Driven Development (TDD) y Behavior-Driven Development (BDD)

---

## Funcionalidades Clave

### 1. Calculadora de Primas con Algoritmo de Riesgo
**Descripción:** Sistema inteligente que calcula primas de seguro basándose en múltiples factores de riesgo.

**Casos de Prueba:**
- ✅ CP-001: Calcular prima básica para perfil de bajo riesgo
- ✅ CP-002: Calcular prima con factores de riesgo múltiples (edad, ocupación, historial)
- ✅ CP-003: Aplicar descuentos por buen historial
- ✅ CP-004: Validar que prima nunca sea negativa
- ✅ CP-005: Calcular recargo por ocupación de alto riesgo

**Criterios de Aceptación:**
- El cálculo debe considerar al menos 5 factores de riesgo
- Debe aplicar descuentos y recargos correctamente
- Resultado debe ser preciso con 2 decimales

---

### 2. Motor de Recomendaciones de Pólizas
**Descripción:** Recomienda las mejores pólizas según el perfil y necesidades del cliente.

**Casos de Prueba:**
- ✅ CP-006: Recomendar pólizas para cliente joven sin dependientes
- ✅ CP-007: Recomendar pólizas para familia con hijos
- ✅ CP-008: Recomendar pólizas según rango de presupuesto
- ✅ CP-009: Filtrar pólizas incompatibles con perfil
- ✅ CP-010: Ordenar recomendaciones por relevancia

**Criterios de Aceptación:**
- Debe analizar al menos 3 características del cliente
- Retornar máximo 5 recomendaciones ordenadas por relevancia
- Score de relevancia debe ser calculable y explicable

---

### 3. Sistema de Notificaciones Automáticas
**Descripción:** Genera y programa notificaciones automáticas para eventos importantes.

**Casos de Prueba:**
- ✅ CP-011: Generar notificación de vencimiento de póliza (30 días antes)
- ✅ CP-012: Generar notificación de pago pendiente
- ✅ CP-013: Priorizar notificaciones urgentes
- ✅ CP-014: Agrupar notificaciones del mismo cliente
- ✅ CP-015: Programar recordatorios recurrentes

**Criterios de Aceptación:**
- Detectar eventos automáticamente
- Calcular fecha de envío correctamente
- Clasificar por prioridad (alta, media, baja)
- Permitir múltiples canales (email, SMS, app)

---

### 4. Análisis de Siniestralidad
**Descripción:** Genera reportes estadísticos y análisis de tendencias de siniestros.

**Casos de Prueba:**
- ✅ CP-016: Calcular tasa de siniestralidad por tipo de póliza
- ✅ CP-017: Identificar patrones temporales (meses con más siniestros)
- ✅ CP-018: Analizar costo promedio de siniestros
- ✅ CP-019: Generar reporte de clientes con alta siniestralidad
- ✅ CP-020: Calcular ratio pérdida/beneficio

**Criterios de Aceptación:**
- Procesar múltiples siniestros correctamente
- Calcular estadísticas precisas
- Identificar tendencias con al menos 3 meses de datos
- Generar reportes en formato estructurado

---

## Estrategia de Pruebas

### Niveles de Prueba
1. **Pruebas Unitarias** (70%): Cada componente individual
2. **Pruebas de Integración** (20%): Interacción entre componentes
3. **Pruebas de Sistema** (10%): Funcionalidad end-to-end

### Herramientas
- JUnit 5 para pruebas unitarias
- AssertJ para aserciones fluidas
- Mockito para mocks (si es necesario)

### Ciclo TDD
```
1. RED: Escribir prueba que falla
2. GREEN: Implementar código mínimo para pasar la prueba
3. REFACTOR: Mejorar el código manteniendo las pruebas en verde
```

---

## Métricas de Calidad

- **Cobertura de Código:** Objetivo mínimo 85%
- **Complejidad Ciclomática:** Máximo 10 por método
- **Duplicación de Código:** Máximo 3%
- **Deuda Técnica:** Minimizar

---

## Cronograma

| Sprint | Funcionalidad | Duración |
|--------|--------------|----------|
| Sprint 1 | Calculadora de Primas | 2 semanas |
| Sprint 2 | Motor de Recomendaciones | 2 semanas |
| Sprint 3 | Sistema de Notificaciones | 2 semanas |
| Sprint 4 | Análisis de Siniestralidad | 2 semanas |

---

## Criterios de Éxito
- ✅ Todas las pruebas pasan (verde)
- ✅ Código documentado con JavaDoc
- ✅ Sin warnings de compilación
- ✅ Cobertura de pruebas > 85%
- ✅ Código limpio y mantenible

