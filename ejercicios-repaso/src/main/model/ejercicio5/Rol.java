package main.model.ejercicio5;

import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;

import main.model.ejercicio5.exception.PermisoException;
import main.model.ejercicio5.exception.RolException;

public class Rol {
	
	public String nombre;
	private Collection<Permiso> permisos;
	public static final String ROL_PROFESOR = "Profesor", ROL_ALUMNO = "Alumno", ROL_ADMINISTRADOR = "Administrador";
	
	public Rol(String nombre) throws RolException {
		super();
		if (!(nombre == ROL_PROFESOR || nombre == ROL_ALUMNO || nombre == ROL_ADMINISTRADOR)) {
			throw new RolException("El rol no existe");
		}
		this.nombre = nombre;
		this.permisos = new HashSet<>();
	}
	
	public void asignarPermiso(Permiso permiso) throws PermisoException {
		this.permisos.add(new Permiso(nombre));
		this.actualizarRol();
	}
	
	public boolean tienePermiso(String nombrePermiso) throws PermisoException {
		return this.permisos.contains(new Permiso(nombrePermiso));
	}
	
	public void actualizarRol() throws PermisoException {
		if (this.tienePermiso(Permiso.LECTURA) && this.permisos.size()==1) {
			this.nombre = ROL_ALUMNO;
		} else if (this.tienePermiso(Permiso.LECTURA) && this.tienePermiso(Permiso.ESCRITURA) && this.permisos.size()==2) {
			this.nombre = ROL_PROFESOR;
		} else if (this.permisos.size()==4) {
			this.nombre = ROL_ADMINISTRADOR;
		}
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(nombre);
	}

	@Override
	public boolean equals(Object obj) {
		return this == obj || obj != null && obj instanceof Rol && this.hashCode() == obj.hashCode();
	}

}
