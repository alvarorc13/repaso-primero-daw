package main.model.ejercicio5;

import java.time.LocalDate;

public abstract class Persona {

	public String dni, nombre, apellidos;
	public LocalDate fechaNacimiento;

	public Persona(String dni, String nombre, String apellidos, LocalDate fechaNacimiento) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.fechaNacimiento = fechaNacimiento;
	}

	public String getDni() {
		return dni;
	}

	public String getNombre() {
		return nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	@Override
	public String toString() {
		return String.format("Dni: %s, Nombre y apellidos: %s %s y Fecha de nacimiento: %s", dni, nombre, apellidos,
				fechaNacimiento);
	}

}
