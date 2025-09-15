package main.model.ejercicio5;

import java.util.Objects;

public class Calificacion {

	public Modulo modulo;
	public double notaFinal;

	public Calificacion(Modulo modulo) {
		super();
		this.modulo = modulo;
	}

	public Modulo getModulo() {
		return modulo;
	}

	public double getNotaFinal() {
		return notaFinal;
	}

	public void setNotaFinal(double notaFinal) {
		this.notaFinal = notaFinal;
	}

	@Override
	public String toString() {
		return String.format("Nombre modulo: %s, nota final: %s", modulo, notaFinal);
	}

	@Override
	public int hashCode() {
		return Objects.hash(modulo);
	}

	@Override
	public boolean equals(Object obj) {
		return this == obj || obj != null && obj instanceof Calificacion && this.hashCode() == obj.hashCode();
	}
	
	

}
