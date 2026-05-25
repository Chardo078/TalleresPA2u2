INSERT INTO estudiante (estu_id, 
estu_cedula,
estu_nombre,
estu_apellido,
estu_genero,
estu_fecha_nacimiento)

VALUES (nextval('seq_estudiante'),
'1234567890',
'jose',
 'jimenes',
  'M',
  '2000-05-10');

  INSERT INTO estudiante (estu_id, 
estu_cedula,
estu_nombre,
estu_apellido,
estu_genero,
estu_fecha_nacimiento)

VALUES (nextval('seq_estudiante'),
'1234567890',
'Byron',
 'Gomez',
  'M',
  '2000-05-10');

  INSERT INTO profesor (prof_id, 
prof_nombre,
prof_apellido,
prof_genero,
prof_fecha_nacimiento,
prof_materia,
prof_titulo,
prof_telefono)

VALUES (nextval('seq_profesor'),
'Diego',
 'Arias',
  'M',
  '2000-05-10',
  'matematicas',
  'Ingeniero',
  '0987654321');


    INSERT INTO profesor (prof_id, 
prof_nombre,
prof_apellido,
prof_genero,
prof_fecha_nacimiento,
prof_materia,
prof_titulo,
prof_telefono)

VALUES (nextval('seq_profesor'),
'Moises',
 'Ramos',
  'M',
  '2000-05-10',
  'programacion',
  'Ingeniero',
  '0987654321');

    INSERT INTO profesor (prof_id, 
prof_nombre,
prof_apellido,
prof_genero,
prof_fecha_nacimiento,
prof_materia,
prof_titulo,
prof_telefono)

VALUES (nextval('seq_profesor'),
'Anibal',
 'Chala',
  'M',
  '2000-05-10',
  'estadistica',
  'Ingeniero',
  '0987654321');