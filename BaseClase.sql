Create DATABASE ejercicio_empleado;
use ejercicio_empleado;

create table tblEmpleado (
idEmpleado VARCHAR(13) primary key not null,
Nombres VARCHAR(45),
Apellidos VARCHAR(45),
Cargo VARCHAR(45)
);