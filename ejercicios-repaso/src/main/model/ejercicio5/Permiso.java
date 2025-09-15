package main.model.ejercicio5;

import java.util.Objects;

import main.model.ejercicio5.exception.PermisoException;

public class Permiso {

	public String nombre;
	public static final String ALTA = "Alta", LECTURA = "Lectura", ESCRITURA = "Escritura", BORRADO = "Borrado";

	public Permiso(String nombre) throws PermisoException {
		super();
		if (!(nombre == ALTA || nombre == LECTURA || nombre == ESCRITURA || nombre == BORRADO)) {
			throw new PermisoException("El permiso no existe");
		}
		this.nombre = nombre;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre);
	}

	@Override
	public boolean equals(Object obj) {
		return this == obj || obj != null && obj instanceof Permiso && this.hashCode() == obj.hashCode();
	}
	
}
