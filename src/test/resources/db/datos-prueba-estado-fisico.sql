-- Datos de prueba de Estado físico: 10 días, del 13 al 22 de diciembre de 2026,
-- con una evolución suave (baja el peso corporal, suben los pesos de ejercicios) para ver el tablero de mando.
--
-- Ejecutar en DBeaver contra la base postgres (esquema dutrilla_training).
-- No lo ejecuta Liquibase: son datos de prueba, no estructura.
-- Si una fecha ya tiene registro, esa fila se salta (NOT EXISTS): se puede ejecutar varias veces.
-- Todos los identificadores empiezan por "prueba": para borrarlos, ver el final del fichero.

-- 13 de diciembre
INSERT INTO dutrilla_training.estado_fisico (id, fecha, peso, tiempo_cardio, peso_biceps, peso_pecho, peso_hombro, peso_biceps_femoral, peso_cuadriceps, abdominales)
SELECT 'prueba-estado-2026-12-13', DATE '2026-12-13', 82.4, 0.50, 10, 40, 14, 30, 50, 20
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.estado_fisico WHERE fecha = DATE '2026-12-13');

-- 14 de diciembre
INSERT INTO dutrilla_training.estado_fisico (id, fecha, peso, tiempo_cardio, peso_biceps, peso_pecho, peso_hombro, peso_biceps_femoral, peso_cuadriceps, abdominales)
SELECT 'prueba-estado-2026-12-14', DATE '2026-12-14', 82.3, 0.58, 10, 41, 14, 31, 52, 23
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.estado_fisico WHERE fecha = DATE '2026-12-14');

-- 15 de diciembre
INSERT INTO dutrilla_training.estado_fisico (id, fecha, peso, tiempo_cardio, peso_biceps, peso_pecho, peso_hombro, peso_biceps_femoral, peso_cuadriceps, abdominales)
SELECT 'prueba-estado-2026-12-15', DATE '2026-12-15', 81.8, 0.57, 10, 42, 15, 32, 54, 24
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.estado_fisico WHERE fecha = DATE '2026-12-15');

-- 16 de diciembre
INSERT INTO dutrilla_training.estado_fisico (id, fecha, peso, tiempo_cardio, peso_biceps, peso_pecho, peso_hombro, peso_biceps_femoral, peso_cuadriceps, abdominales)
SELECT 'prueba-estado-2026-12-16', DATE '2026-12-16', 81.5, 0.65, 11, 43, 15, 33, 56, 27
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.estado_fisico WHERE fecha = DATE '2026-12-16');

-- 17 de diciembre
INSERT INTO dutrilla_training.estado_fisico (id, fecha, peso, tiempo_cardio, peso_biceps, peso_pecho, peso_hombro, peso_biceps_femoral, peso_cuadriceps, abdominales)
SELECT 'prueba-estado-2026-12-17', DATE '2026-12-17', 81.4, 0.63, 11, 44, 16, 34, 58, 28
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.estado_fisico WHERE fecha = DATE '2026-12-17');

-- 18 de diciembre
INSERT INTO dutrilla_training.estado_fisico (id, fecha, peso, tiempo_cardio, peso_biceps, peso_pecho, peso_hombro, peso_biceps_femoral, peso_cuadriceps, abdominales)
SELECT 'prueba-estado-2026-12-18', DATE '2026-12-18', 80.9, 0.72, 11, 45, 16, 35, 60, 31
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.estado_fisico WHERE fecha = DATE '2026-12-18');

-- 19 de diciembre
INSERT INTO dutrilla_training.estado_fisico (id, fecha, peso, tiempo_cardio, peso_biceps, peso_pecho, peso_hombro, peso_biceps_femoral, peso_cuadriceps, abdominales)
SELECT 'prueba-estado-2026-12-19', DATE '2026-12-19', 80.6, 0.70, 12, 46, 17, 36, 62, 32
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.estado_fisico WHERE fecha = DATE '2026-12-19');

-- 20 de diciembre
INSERT INTO dutrilla_training.estado_fisico (id, fecha, peso, tiempo_cardio, peso_biceps, peso_pecho, peso_hombro, peso_biceps_femoral, peso_cuadriceps, abdominales)
SELECT 'prueba-estado-2026-12-20', DATE '2026-12-20', 80.5, 0.78, 12, 47, 17, 37, 64, 35
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.estado_fisico WHERE fecha = DATE '2026-12-20');

-- 21 de diciembre
INSERT INTO dutrilla_training.estado_fisico (id, fecha, peso, tiempo_cardio, peso_biceps, peso_pecho, peso_hombro, peso_biceps_femoral, peso_cuadriceps, abdominales)
SELECT 'prueba-estado-2026-12-21', DATE '2026-12-21', 80.0, 0.77, 12, 48, 18, 38, 66, 36
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.estado_fisico WHERE fecha = DATE '2026-12-21');

-- 22 de diciembre
INSERT INTO dutrilla_training.estado_fisico (id, fecha, peso, tiempo_cardio, peso_biceps, peso_pecho, peso_hombro, peso_biceps_femoral, peso_cuadriceps, abdominales)
SELECT 'prueba-estado-2026-12-22', DATE '2026-12-22', 79.7, 0.85, 13, 49, 18, 39, 68, 39
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.estado_fisico WHERE fecha = DATE '2026-12-22');

-- Para borrar estos datos de prueba:
-- DELETE FROM dutrilla_training.estado_fisico WHERE id LIKE 'prueba-%';
