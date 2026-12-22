-- Fixture de pruebas recreada con datos ficticios. El código de la práctica no depende de este archivo.
CREATE DATABASE geografia CHARACTER SET utf8mb4;
USE geografia;
CREATE TABLE localidades (cod_loc VARCHAR(4) PRIMARY KEY, nombre VARCHAR(30) NOT NULL, censo INT, habitantes INT, nom_prov VARCHAR(25));
INSERT INTO localidades VALUES ('005','Alcalá de Henares',137938,176434,'Madrid'),
('014','Arganda del Rey',24879,33432,'Madrid'),
('078','Cuenca',37109,46341,'Cuenca'),
('130','Guadalajara',53622,68248,'Guadalajara'),
('069','Madrid',2337580,2938723,'Madrid'),
('121','Ocaña',4862,6441,'Toledo'),
('123','Rivas Vaciamadrid',26260,35742,'Madrid'),
('203','Tarancón',8956,11786,'Cuenca'),
('148','Torrejón de Ardoz',74703,97887,'Madrid'),
('175','Aranjuez',55755,60441,'Madrid'),
('305','Talavera de la Reina',86779,91236,'Toledo');
CREATE DATABASE Colegio CHARACTER SET utf8mb4;
USE Colegio;
CREATE TABLE Alumnos (Id INT AUTO_INCREMENT PRIMARY KEY, Nombre VARCHAR(15), Apellido VARCHAR(15), Nota TINYINT);
CREATE TABLE Cambios (Id INT AUTO_INCREMENT PRIMARY KEY, Tipo VARCHAR(2), Matricula INT, Incremento TINYINT);
INSERT INTO Alumnos (Nombre, Apellido, Nota) VALUES ('Alumno1','Prueba',4),
('Alumno2','Prueba',5),
('Alumno3','Prueba',6),
('Alumno4','Prueba',5),
('Alumno5','Prueba',5),
('Alumno6','Prueba',5),
('Alumno7','Prueba',5),
('Alumno8','Prueba',5),
('Alumno9','Prueba',7),
('Alumno10','Prueba',3),
('Alumno11','Prueba',8),
('Alumno12','Prueba',7),
('Alumno13','Prueba',2),
('Alumno14','Prueba',7),
('Alumno15','Prueba',7);
INSERT INTO Cambios(Tipo, Matricula, Incremento) VALUES ('BJ',5,0),
('MD',4,1),
('MD',3,2),
('BJ',2,0),
('MD',1,3),
('BJ',14,0),
('MD',6,1),
('MD',7,2),
('BJ',9,0),
('MD',11,2);
CREATE DATABASE empleado CHARACTER SET utf8mb4;
USE empleado;
CREATE TABLE departamento (dept_no INT PRIMARY KEY, nombre VARCHAR(15), ubicacion VARCHAR(15));
INSERT INTO departamento VALUES (10,'CONTABILIDAD','SEVILLA'),(20,'INVESTIGACION','MADRID'),(30,'VENTAS','BARCELONA'),(40,'PRODUCCION','BILBAO');
CREATE TABLE empleado (emp_no VARCHAR(4) PRIMARY KEY, nombre VARCHAR(25), salario INT, dept_no INT NOT NULL, FOREIGN KEY (dept_no) REFERENCES departamento(dept_no));
INSERT INTO empleado VALUES ('7369','Empleado1',1040,20),
('7499','Empleado2',1500,30),
('7521','Empleado3',1625,30),
('7566','Empleado4',3500,40),
('7654','Empleado5',1600,30),
('7698','Empleado6',3005,30),
('7782','Empleado7',2885,10),
('7788','Empleado8',3000,20),
('7839','Empleado9',4100,10),
('7844','Empleado10',1350,30),
('7876','Empleado11',1430,40),
('7900','Empleado12',1335,30),
('7902','Empleado13',3000,20),
('7934','Empleado14',1690,10);
CREATE DATABASE aseguradora CHARACTER SET utf8mb4;
USE aseguradora;
CREATE TABLE seguro (idSeguro INT PRIMARY KEY AUTO_INCREMENT,nif VARCHAR(12) NOT NULL,nombre VARCHAR(30) NOT NULL,apellido1 VARCHAR(30),apellido2 VARCHAR(30),sexo CHAR(1),edad INT,numHijos INT,fechaCreacion DATE);
INSERT INTO seguro VALUES (1,'PRUEBA001','Marcos','Tortosa','Oltra','H',30,0,'2022-01-01'),
(2,'PRUEBA002','Seguro2','Prueba','Ejemplo','H',30,0,'2022-01-01'),
(3,'PRUEBA003','Seguro3','Prueba','Ejemplo','H',30,0,'2022-01-01'),
(4,'PRUEBA004','Seguro4','Prueba','Ejemplo','H',30,0,'2022-01-01'),
(5,'PRUEBA005','Seguro5','Prueba','Ejemplo','H',30,0,'2022-01-01'),
(6,'PRUEBA006','Seguro6','Prueba','Ejemplo','H',30,0,'2022-01-01'),
(7,'PRUEBA007','Seguro7','Prueba','Ejemplo','H',30,0,'2022-01-01'),
(8,'PRUEBA008','Seguro8','Prueba','Ejemplo','H',30,0,'2022-01-01'),
(9,'PRUEBA009','Seguro9','Prueba','Ejemplo','H',30,0,'2022-01-01');
CREATE TABLE asistencia_medica (idAsistencia INT PRIMARY KEY AUTO_INCREMENT,fecha DATE NOT NULL,descripcion VARCHAR(255),coste DECIMAL(10,2) NOT NULL,idSeguro INT NOT NULL,FOREIGN KEY (idSeguro) REFERENCES seguro(idSeguro) ON DELETE CASCADE ON UPDATE CASCADE);
INSERT INTO asistencia_medica(fecha,descripcion,coste,idSeguro) VALUES ('2022-01-10','Asistencia prueba 1',50,1),
('2022-01-10','Asistencia prueba 2',275,1),
('2022-01-10','Asistencia prueba 3',180,2),
('2022-01-10','Asistencia prueba 4',90,3),
('2022-01-10','Asistencia prueba 5',120,3),
('2022-01-10','Asistencia prueba 6',300,4),
('2022-01-10','Asistencia prueba 7',45,6),
('2022-01-10','Asistencia prueba 8',1300,1),
('2022-01-10','Asistencia prueba 9',2200,7),
('2022-01-10','Asistencia prueba 10',9500,8),
('2022-01-10','Asistencia prueba 11',15000,9);
