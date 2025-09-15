package main.model.ejercicio5;

import java.util.Objects;

public class Modulo {

	public String nombre;
	public int cargaHoraria;

	public Modulo(String nombre, int cargaHoraria) {
		super();
		this.nombre = nombre;
		this.cargaHoraria = cargaHoraria;
	}

	public String getNombre() {
		return nombre;
	}

	public int getCargaHoraria() {
		return cargaHoraria;
	}

	@Override
	public String toString() {
		return String.format("Nombre: %s, carga horaria: %s horas", nombre, cargaHoraria);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre);
	}

	@Override
	public boolean equals(Object obj) {
		return this == obj || obj != null && obj instanceof Modulo && this.hashCode() == obj.hashCode();
	}

}
