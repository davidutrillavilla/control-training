-- Datos de prueba: 10 días seguidos, del 13 al 22 de diciembre de 2026.
-- Un Cardio, un Superior y un Inferior por fecha (Día de entrenamiento es una consulta: no tiene datos propios).
--
-- Ejecutar en DBeaver contra la base postgres (esquema dutrilla_training).
-- No lo ejecuta Liquibase: son datos de prueba, no estructura.
-- Si una fecha ya tiene registro, esa fila se salta (NOT EXISTS): se puede ejecutar varias veces.
-- Todos los identificadores empiezan por "prueba": para borrarlos, ver el final del fichero.

-- 13 de diciembre
INSERT INTO dutrilla_training.cardio (id, fecha, marcha, correr, bici, eliptica)
SELECT 'prueba-cardio-2026-12-13', DATE '2026-12-13', 0.33, 0.17, 0.50, NULL
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.cardio WHERE fecha = DATE '2026-12-13');
INSERT INTO dutrilla_training.superior (id, fecha, series_biceps, series_triceps, series_pecho, series_hombro, series_abdominales, series_lumbares, series_dorsales, series_espalda)
SELECT 'prueba-superior-2026-12-13', DATE '2026-12-13', 2, 2, 3, 1, 4, 2, 2, 3
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.superior WHERE fecha = DATE '2026-12-13');
INSERT INTO dutrilla_training.inferior (id, fecha, series_gemelos, series_biceps, series_triceps, series_sentadillas, series_abductores, series_aductores)
SELECT 'prueba-inferior-2026-12-13', DATE '2026-12-13', 2, 3, 2, 4, 1, 1
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.inferior WHERE fecha = DATE '2026-12-13');

-- 14 de diciembre
INSERT INTO dutrilla_training.cardio (id, fecha, marcha, correr, bici, eliptica)
SELECT 'prueba-cardio-2026-12-14', DATE '2026-12-14', 0.42, 0.25, NULL, 0.33
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.cardio WHERE fecha = DATE '2026-12-14');
INSERT INTO dutrilla_training.superior (id, fecha, series_biceps, series_triceps, series_pecho, series_hombro, series_abdominales, series_lumbares, series_dorsales, series_espalda)
SELECT 'prueba-superior-2026-12-14', DATE '2026-12-14', 3, 3, 4, 2, 5, 2, 3, 4
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.superior WHERE fecha = DATE '2026-12-14');
INSERT INTO dutrilla_training.inferior (id, fecha, series_gemelos, series_biceps, series_triceps, series_sentadillas, series_abductores, series_aductores)
SELECT 'prueba-inferior-2026-12-14', DATE '2026-12-14', 3, 4, 3, 5, 2, 2
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.inferior WHERE fecha = DATE '2026-12-14');

-- 15 de diciembre
INSERT INTO dutrilla_training.cardio (id, fecha, marcha, correr, bici, eliptica)
SELECT 'prueba-cardio-2026-12-15', DATE '2026-12-15', 0.50, NULL, 0.33, 0.25
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.cardio WHERE fecha = DATE '2026-12-15');
INSERT INTO dutrilla_training.superior (id, fecha, series_biceps, series_triceps, series_pecho, series_hombro, series_abdominales, series_lumbares, series_dorsales, series_espalda)
SELECT 'prueba-superior-2026-12-15', DATE '2026-12-15', 4, 4, 5, 3, 6, 2, 4, 5
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.superior WHERE fecha = DATE '2026-12-15');
INSERT INTO dutrilla_training.inferior (id, fecha, series_gemelos, series_biceps, series_triceps, series_sentadillas, series_abductores, series_aductores)
SELECT 'prueba-inferior-2026-12-15', DATE '2026-12-15', 4, 5, 4, 6, 3, 3
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.inferior WHERE fecha = DATE '2026-12-15');

-- 16 de diciembre
INSERT INTO dutrilla_training.cardio (id, fecha, marcha, correr, bici, eliptica)
SELECT 'prueba-cardio-2026-12-16', DATE '2026-12-16', 0.58, 0.33, 0.25, NULL
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.cardio WHERE fecha = DATE '2026-12-16');
INSERT INTO dutrilla_training.superior (id, fecha, series_biceps, series_triceps, series_pecho, series_hombro, series_abdominales, series_lumbares, series_dorsales, series_espalda)
SELECT 'prueba-superior-2026-12-16', DATE '2026-12-16', 2, 2, 3, 1, 4, 2, 2, 3
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.superior WHERE fecha = DATE '2026-12-16');
INSERT INTO dutrilla_training.inferior (id, fecha, series_gemelos, series_biceps, series_triceps, series_sentadillas, series_abductores, series_aductores)
SELECT 'prueba-inferior-2026-12-16', DATE '2026-12-16', 5, 6, 5, 7, 4, 4
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.inferior WHERE fecha = DATE '2026-12-16');

-- 17 de diciembre
INSERT INTO dutrilla_training.cardio (id, fecha, marcha, correr, bici, eliptica)
SELECT 'prueba-cardio-2026-12-17', DATE '2026-12-17', 0.67, 0.17, NULL, 0.42
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.cardio WHERE fecha = DATE '2026-12-17');
INSERT INTO dutrilla_training.superior (id, fecha, series_biceps, series_triceps, series_pecho, series_hombro, series_abdominales, series_lumbares, series_dorsales, series_espalda)
SELECT 'prueba-superior-2026-12-17', DATE '2026-12-17', 3, 3, 4, 2, 5, 2, 3, 4
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.superior WHERE fecha = DATE '2026-12-17');
INSERT INTO dutrilla_training.inferior (id, fecha, series_gemelos, series_biceps, series_triceps, series_sentadillas, series_abductores, series_aductores)
SELECT 'prueba-inferior-2026-12-17', DATE '2026-12-17', 2, 3, 2, 4, 1, 1
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.inferior WHERE fecha = DATE '2026-12-17');

-- 18 de diciembre
INSERT INTO dutrilla_training.cardio (id, fecha, marcha, correr, bici, eliptica)
SELECT 'prueba-cardio-2026-12-18', DATE '2026-12-18', 0.75, NULL, 0.67, 0.17
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.cardio WHERE fecha = DATE '2026-12-18');
INSERT INTO dutrilla_training.superior (id, fecha, series_biceps, series_triceps, series_pecho, series_hombro, series_abdominales, series_lumbares, series_dorsales, series_espalda)
SELECT 'prueba-superior-2026-12-18', DATE '2026-12-18', 4, 4, 5, 3, 6, 2, 4, 5
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.superior WHERE fecha = DATE '2026-12-18');
INSERT INTO dutrilla_training.inferior (id, fecha, series_gemelos, series_biceps, series_triceps, series_sentadillas, series_abductores, series_aductores)
SELECT 'prueba-inferior-2026-12-18', DATE '2026-12-18', 3, 4, 3, 5, 2, 2
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.inferior WHERE fecha = DATE '2026-12-18');

-- 19 de diciembre
INSERT INTO dutrilla_training.cardio (id, fecha, marcha, correr, bici, eliptica)
SELECT 'prueba-cardio-2026-12-19', DATE '2026-12-19', 0.50, 0.42, 0.17, NULL
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.cardio WHERE fecha = DATE '2026-12-19');
INSERT INTO dutrilla_training.superior (id, fecha, series_biceps, series_triceps, series_pecho, series_hombro, series_abdominales, series_lumbares, series_dorsales, series_espalda)
SELECT 'prueba-superior-2026-12-19', DATE '2026-12-19', 2, 2, 3, 1, 4, 2, 2, 3
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.superior WHERE fecha = DATE '2026-12-19');
INSERT INTO dutrilla_training.inferior (id, fecha, series_gemelos, series_biceps, series_triceps, series_sentadillas, series_abductores, series_aductores)
SELECT 'prueba-inferior-2026-12-19', DATE '2026-12-19', 4, 5, 4, 6, 3, 3
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.inferior WHERE fecha = DATE '2026-12-19');

-- 20 de diciembre
INSERT INTO dutrilla_training.cardio (id, fecha, marcha, correr, bici, eliptica)
SELECT 'prueba-cardio-2026-12-20', DATE '2026-12-20', 0.42, 0.25, 0.50, 0.33
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.cardio WHERE fecha = DATE '2026-12-20');
INSERT INTO dutrilla_training.superior (id, fecha, series_biceps, series_triceps, series_pecho, series_hombro, series_abdominales, series_lumbares, series_dorsales, series_espalda)
SELECT 'prueba-superior-2026-12-20', DATE '2026-12-20', 3, 3, 4, 2, 5, 2, 3, 4
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.superior WHERE fecha = DATE '2026-12-20');
INSERT INTO dutrilla_training.inferior (id, fecha, series_gemelos, series_biceps, series_triceps, series_sentadillas, series_abductores, series_aductores)
SELECT 'prueba-inferior-2026-12-20', DATE '2026-12-20', 5, 6, 5, 7, 4, 4
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.inferior WHERE fecha = DATE '2026-12-20');

-- 21 de diciembre
INSERT INTO dutrilla_training.cardio (id, fecha, marcha, correr, bici, eliptica)
SELECT 'prueba-cardio-2026-12-21', DATE '2026-12-21', 0.83, 0.17, 0.33, 0.25
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.cardio WHERE fecha = DATE '2026-12-21');
INSERT INTO dutrilla_training.superior (id, fecha, series_biceps, series_triceps, series_pecho, series_hombro, series_abdominales, series_lumbares, series_dorsales, series_espalda)
SELECT 'prueba-superior-2026-12-21', DATE '2026-12-21', 4, 4, 5, 3, 6, 2, 4, 5
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.superior WHERE fecha = DATE '2026-12-21');
INSERT INTO dutrilla_training.inferior (id, fecha, series_gemelos, series_biceps, series_triceps, series_sentadillas, series_abductores, series_aductores)
SELECT 'prueba-inferior-2026-12-21', DATE '2026-12-21', 2, 3, 2, 4, 1, 1
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.inferior WHERE fecha = DATE '2026-12-21');

-- 22 de diciembre
INSERT INTO dutrilla_training.cardio (id, fecha, marcha, correr, bici, eliptica)
SELECT 'prueba-cardio-2026-12-22', DATE '2026-12-22', 0.58, 0.33, NULL, 0.50
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.cardio WHERE fecha = DATE '2026-12-22');
INSERT INTO dutrilla_training.superior (id, fecha, series_biceps, series_triceps, series_pecho, series_hombro, series_abdominales, series_lumbares, series_dorsales, series_espalda)
SELECT 'prueba-superior-2026-12-22', DATE '2026-12-22', 2, 2, 3, 1, 4, 2, 2, 3
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.superior WHERE fecha = DATE '2026-12-22');
INSERT INTO dutrilla_training.inferior (id, fecha, series_gemelos, series_biceps, series_triceps, series_sentadillas, series_abductores, series_aductores)
SELECT 'prueba-inferior-2026-12-22', DATE '2026-12-22', 3, 4, 3, 5, 2, 2
FROM (VALUES (0)) AS uno(x)
WHERE NOT EXISTS (SELECT 1 FROM dutrilla_training.inferior WHERE fecha = DATE '2026-12-22');

-- Para borrar estos datos de prueba:
-- DELETE FROM dutrilla_training.cardio WHERE id LIKE 'prueba-%';
-- DELETE FROM dutrilla_training.superior WHERE id LIKE 'prueba-%';
-- DELETE FROM dutrilla_training.inferior WHERE id LIKE 'prueba-%';
