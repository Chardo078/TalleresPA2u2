INSERT INTO estudiante (estu_id, 
estu_nombre,
estu_apellido,
estu_genero,
estu_fecha_nacimiento)

VALUES (nextval('seq_estudiante'),
'jose',
 'jimenes',
  'M',
  '2000-05-10');

  INSERT INTO profesor (prof_id, 
prof_nombre,
prof_apellido,
prof_genero,
prof_fecha_nacimiento)

VALUES (nextval('seq_profesor'),
'Diego',
 'Arias',
  'M',
  '2000-05-10');