
public class Jugador {

	String nombre;
	int dni;
	int puntos;
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getDni() {
		return dni;
	}
	public void setDni(int dni) {
		this.dni = dni;
	}
	public int getPuntos() {
		return puntos;
	}
	public void setPuntos(int puntos) {
		this.puntos = puntos;
	}
	
	public Jugador(String nombre, int dni, int puntos) {
		super();
		this.nombre = nombre;
		this.dni = dni;
		this.puntos = puntos;
	}
	
    public String toString() {
        return "Nombre: " + nombre + " | DNI: " + dni + " | Puntos: " + puntos;
    }
	
	
	
	
}
