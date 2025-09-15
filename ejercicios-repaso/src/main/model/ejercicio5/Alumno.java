package main.model.ejercicio5;

import java.time.LocalDate;
import java.util.Collection;
import java.util.HashSet;

public class Alumno extends Persona {

	public String ciclo;
	public Collection<Calificacion> calificaciones;
	
	public Alumno(String dni, String nombre, String apellidos, LocalDate fechaNacimiento, String ciclo) {
		super(dni, nombre, apellidos, fechaNacimiento);
		this.ciclo = ciclo;
		this.calificaciones = new HashSet<>();
	}
	
	public void matricular(Modulo modulo) {
		this.calificaciones.add(new Calificacion(modulo));
	}

	public void calificar(Modulo modulo, int nota) {
		for (Calificacion calificacion : calificaciones) {
			if (calificacion.getModulo().equals(modulo)) {
				calificacion.setNotaFinal(nota);
			}
		}
	}
	
	public double getNotaMedia() {
		return calificaciones.stream().mapToDouble(Calificacion::getNotaFinal).average().orElse(0.0);
	}
	
	public boolean promociona() {
		boolean hayPromocion = true;
		for (Calificacion calificacion : calificaciones) {
			if (calificacion.getNotaFinal()< 5) {
				hayPromocion = false;
			}
		}
		
		return hayPromocion;
	}

	@Override
	public String toString() {
		return String.format("%s, Ciclo: %s, calificaciones: %s]", toString(), ciclo, calificaciones);
	}
	
	

}
