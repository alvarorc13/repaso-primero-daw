package main.model.ejercicio5;

import java.time.LocalDate;
import java.util.Collection;
import java.util.HashSet;

public class Profesor extends Persona {

	public Collection<Modulo> modulosImpartidos;

	public Profesor(String dni, String nombre, String apellidos, LocalDate fechaNacimiento) {
		super(dni, nombre, apellidos, fechaNacimiento);
		this.modulosImpartidos = new HashSet<>();
	}

}
