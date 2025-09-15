package main.model.ejercicio5.exception;

public class PermisoException extends Exception {

	private static final long serialVersionUID = 1L;

	public PermisoException() {
		super();
	}

	public PermisoException(String message, Throwable cause) {
		super(message, cause);
	}

	public PermisoException(String message) {
		super(message);
	}
	
}
