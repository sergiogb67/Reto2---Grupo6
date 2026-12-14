package reto;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa a un voluntario o colaborador registrado en la plataforma del buque Aita Mari.
 * Gestiona sus credenciales de acceso y el historial de misiones en las que participa.
 *
 * @author Hegoi
 * @version 1.0
 */
public class Usuario {

	private String nombre;
	private String apellidos;
	private String correo;
	private String nombreUsuario;
	private String contrasena;
	private List<Mision> misionesInscritas;

	/**
	 * Construye un nuevo usuario con sus datos personales y credenciales.
	 *
	 * @param nombre nombre de pila del usuario; no puede estar vacío
	 * @param apellidos apellidos del usuario
	 * @param correo dirección de correo electrónico de contacto
	 * @param nombreUsuario identificador único para iniciar sesión
	 * @param contrasena clave de acceso del usuario
	 * @throws IllegalArgumentException si {@code nombreUsuario} o {@code contrasena} son nulos o vacíos
	 */
	public Usuario(String nombre, String apellidos, String correo, String nombreUsuario, String contrasena) {
		if (nombreUsuario == null || nombreUsuario.isBlank() || contrasena == null || contrasena.isBlank()) {
			throw new IllegalArgumentException("El nombre de usuario y la contraseña no pueden estar vacíos.");
		}
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.correo = correo;
		this.nombreUsuario = nombreUsuario;
		this.contrasena = contrasena;
		this.misionesInscritas = new ArrayList<>();
	}

	/**
	 * Comprueba si las credenciales introducidas coinciden con las del usuario registrado.
	 *
	 * @param usuario nombre de usuario introducido en el inicio de sesión
	 * @param clave contraseña introducida en el inicio de sesión
	 * @return {@code true} si ambas credenciales coinciden; {@code false} en caso contrario o si algún valor es {@code null}
	 */
	public boolean iniciarSesion(String usuario, String clave) {
		if (usuario == null || clave == null) {
			return false;
		}
		// TODO: verificar las credenciales contra la tabla usuario de la base de datos en lugar de memoria
		return this.nombreUsuario.equals(usuario) && this.contrasena.equals(clave);
	}

	/**
	 * Inscribe al usuario en una misión de rescate del Aita Mari si no estaba apuntado previamente.
	 *
	 * @param mision objeto {@link Mision} al que se desea apuntar el usuario
	 * @return {@code true} si la inscripción se realiza con éxito; {@code false} si ya estaba inscrito
	 * @throws IllegalArgumentException si {@code mision} es {@code null}
	 */
	public boolean apuntarseAMision(Mision mision) {
		if (mision == null) {
			throw new IllegalArgumentException("La misión no puede ser nula.");
		}
		if (misionesInscritas.contains(mision)) {
			return false;
		}
		misionesInscritas.add(mision);
		return true;
	}

	/**
	 * Devuelve la lista de misiones en las que el usuario está inscrito actualmente.
	 *
	 * @return lista de objetos {@link Mision}; devuelve una lista vacía si aún no tiene misiones registradas
	 */
	public List<Mision> getMisionesInscritas() {
		return new ArrayList<>(misionesInscritas);
	}

	/**
	 * Obtiene el nombre de usuario utilizado para acceder a la aplicación.
	 *
	 * @return cadena con el identificador de acceso del usuario
	 */
	public String getNombreUsuario() {
		return nombreUsuario;
	}
}