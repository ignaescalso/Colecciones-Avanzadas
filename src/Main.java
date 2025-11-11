import java.util.Scanner;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Comparator;

public class Main implements Comparable<Jugador> {

	public static void main(String[] args) {
		// Registrar los jugadores con los datos. Nombre, dni (key), puntos. **
		// Evitar duplicados de DNI usando HashSet **
		// Guardar todos los jugadores en un ArrayList.
		// Crear un HashMap<Integer, Jugador> donde la clave sea el DNI(key)
		
		// Permitir listar jugadores
		// Ordenados alfabeticamente por nombre
		// Ordenados por puntaje (ascendente y descendente)
		// Buscar un jugador por DNI y mostrar su informacion
		
		Scanner sc = new Scanner (System.in);
		
		ArrayList<Jugador> jugadores = new ArrayList<>();
		HashSet<Integer> dnis = new HashSet<>();
		HashMap<Integer,Jugador> dnikeys = new HashMap<>();
		
		Jugador jugador = new Jugador(null, 0, 0);
		String nombre;
		int dni = 0;
		int puntos;
		String salir;
		
		// (insertar menu de opciones)
		
        int opcion;
		do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Lista de jugadores ");
            System.out.println("3. Jugadores ordenados alfabeticamente ");
            System.out.println("4. Jugadores ordenados por puntos");
            System.out.println("5. Buscar jugador por DNI");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            
            // Verificacion de numero de entrada
            while (!sc.hasNextInt()) {
                System.out.println("Por favor ingrese un número válido.");
                sc.next(); // limpia entrada incorrecta
                System.out.print("Seleccione una opción: ");
            }
	
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
            case 1: 
                System.out.println("Ingrese el nombre del jugador");
                nombre = sc.nextLine();
                System.out.println("Ingrese DNI del jugador");
                dni = sc.nextInt();
                System.out.println("Ingrese los puntos del jugador");
                puntos = sc.nextInt();

                if (dnis.contains(dni)) {
                    System.out.println(" El DNI ya está registrado. No se puede agregar.");
                } else {
                    Jugador nuevo = new Jugador(nombre, dni, puntos);
                    jugadores.add(nuevo);
                    dnis.add(dni);
                    dnikeys.put(dni, nuevo);
                    System.out.println(" Jugador agregado correctamente.");
                }
                break;
            case 2:
            	for (Jugador j : jugadores) {
            	    System.out.println(j);
            	}
                break;
            case 3:
            	jugadores.sort(Comparator.comparing(Jugador::getNombre));
                System.out.println("Jugadores ordenados alfabéticamente por nombre:");
                for (Jugador j : jugadores) {
                    System.out.println(j);
                }
                break;
            case 4:
            	 System.out.println("¿Orden ascendente (1) o descendente (2)?");
                 int i = sc.nextInt();
                 if (i == 1) {
                     jugadores.sort(Comparator.comparingInt(Jugador::getPuntos));
                     System.out.println("Jugadores ordenados por puntaje ASCENDENTE:");
                 } else {
                     jugadores.sort(Comparator.comparingInt(Jugador::getPuntos).reversed());
                     System.out.println("Jugadores ordenados por puntaje DESCENDENTE:");
                 }
                 for (Jugador j : jugadores) {
                     System.out.println(j);
                 }
                 break;
            case 5:
            	System.out.println("Ingrese el DNI del jugador a buscar:");
                int buscarDni = sc.nextInt();
            	
                if (dnikeys.containsKey(buscarDni)) {
                    System.out.println("Jugador encontrado:");
                    Jugador encontrado = dnikeys.get(buscarDni);
                    System.out.println("Nombre: " + encontrado.getNombre());
                    System.out.println("DNI: " + encontrado.getDni());
                    System.out.println("Puntos: " + encontrado.getPuntos());
                } else {
                    System.out.println("Jugador no encontrado.");
                }
            break;
            case 6:
                System.out.println("Saliendo del programa...");
                break;
            default:
                System.out.println("Opción no válida.");
         
    }} while (opcion != 6); 
}

	@Override
	public int compareTo(Jugador o) {
		// TODO Auto-generated method stub
		return 0;
	}} 
	
	
	


