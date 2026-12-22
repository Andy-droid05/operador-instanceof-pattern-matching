static void imprimeInfo(Object obj) {

	if (obj instanceof Empleado emp && emp.apellido1().startsWith("A")) {
		// Empleado emp = (Empleado) obj;
		IO.println(emp);
	} else if (obj instanceof Estudiante estudiante) {
		// Estudiante est = (Estudiante) obj;
		IO.println(estudiante);
	} else 
		IO.println("El objeto recibido es invalido");
		
	
}

void main() {
	Empleado empleado1 = new Empleado("Carlos", "Gómez", "Ruiz", Genero.HOMBRE, Dpto.INFORMATICA);
	Empleado empleado2 = new Empleado("Ana", "Martínez", "López", Genero.MUJER, Dpto.RRHH);
	Empleado empleado3 = new Empleado("Alex", "Sánchez", "Díaz", Genero.OTRO, Dpto.CONTABILIDAD);

	Estudiante estudiante1 = new Estudiante("Luis", "Fernández", "Torres", Genero.HOMBRE, Facultad.INGENIERIA);
	Estudiante estudiante2 = new Estudiante("María", "García", "Pérez", Genero.MUJER, Facultad.MEDICINA);
	Estudiante estudiante3 = new Estudiante("Sam", "Ramírez", "Castro", Genero.OTRO, Facultad.INFORMATICA);

	imprimeInfo(estudiante1);
	imprimeInfo(empleado1);
}
