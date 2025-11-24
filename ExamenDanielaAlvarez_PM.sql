create database Examen;
use Examen;

create table jugadores(
	id int auto_increment primary Key,
    numero varchar(100),
    nombre varchar(50),
    posicion varchar(100),
    dato int
);