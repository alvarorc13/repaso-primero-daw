package main.model.ejercicio5;

import java.util.Collection;
import java.util.HashSet;

public class Usuario {

	public String username;
	private String password;
	private int intentoAccesos;
	private Collection<Rol> roles;

	public Usuario(String username, String password) {
		super();
		this.username = username;
		this.password = password;
		this.roles = new HashSet<>();
	}
	
	public boolean estaBloqueado() {
		return intentoAccesos > 3;
	}
	
	public boolean login(String password) {
		if (!this.password.equals(password)) {
			this.intentoAccesos++;
		}
		return this.password.equals(password);
	}

	public String getUsername() {
		return username;
	}
	
}
