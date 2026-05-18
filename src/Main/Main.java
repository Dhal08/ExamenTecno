package Main;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int Opcion;
      
        Seleccion Seleccion1 = null;
        Mundial Mundial1 = null;
        Pais Pais1 = null;
        Persona Jugador1 = null;

        do {
            System.out.println("------- Menu de Opciones -------");
            System.out.println("--- 1. Crear Mundial");
            System.out.println("--- 2. Crear Seleccion");
            System.out.println("--- 3. Crear Jugador");
            System.out.println("--- 4. Ver mundial");
            System.out.println("--- 5. Ver seleccion");
            System.out.println("--- 6. Ver Jugador");
            System.out.println("--- 7. Incognita");
            System.out.println("--- 8. Salir");
            System.out.println("- Ingrese la opción: ");
            Opcion = teclado.nextInt();

            switch (Opcion) {
                    
                case 1:
                    System.out.println(" ------- Crear un Mundial ------- ");
                    System.out.println("- Ingrese el nombre del Mundial: ");
                    String NombreMundi = teclado.next();

                    teclado.nextLine();

                    System.out.println("- Ingrese el anio del Mundial: ");
                    int Year = teclado.nextInt();

                    Mundial1 = new Mundial(NombreMundi, Year);
                    System.out.println("- El mundial ha sido creado con exito.");
                    break;

                case 2:
                    System.out.println(" ------- Crear una Seleccion ------- ");
                    System.out.println("- Ingrese el nombre del País: ");
                    String NombrePais = teclado.next();

                    teclado.nextLine();

                    System.out.println("- Ingrese el ranking del Pais: ");
                    String Ranking = teclado.nextLine();
                    
                    Pais1 = new Pais(NombrePais, Ranking);
                    
                    System.out.println("- Ingrese el Horario de Juego: ");
                    String HorarioJuego = teclado.next();
                    
                    Seleccion1 = new Seleccion();
                    Seleccion1.setHorarioJuego(HorarioJuego);
                    
                    Pais1.AgregarSeleccion(Seleccion1);

                    System.out.println("- La seleccion ha sido creada con exito. ");
                    break;

                case 3:
                    System.out.println(" ------- Crear un Jugador ------- ");
                    teclado.nextLine();
                    System.out.println("- Ingrese el nombre del Jugador: ");
                    String NombreJugador = teclado.nextLine();

                    System.out.println("- Ingrese la edad del Jugador: ");
                    int EdadJugador = teclado.nextInt();

                    teclado.nextLine(); 

                    System.out.println("- Ingrese el DPI del Jugador: ");
                    String DPIJugador = teclado.nextLine();

                    System.out.println("- Ingrese la posicion del Jugador: ");
                    String PosicionJugador = teclado.nextLine();

                    System.out.println("- Ingrese el numero del Jugador: ");
                    int NumeroJugador = teclado.nextInt();

                    Jugador1 = new Jugador(NombreJugador, EdadJugador, DPIJugador, PosicionJugador, NumeroJugador);
                    System.out.println("- El jugador ha sido agregado correctamente.");
                    break;

                case 4:
                    System.out.println(" ------- Ver Mundial ------- ");
                    System.out.println(Mundial1);
                    break;

                case 5:
                    System.out.println(" ------- Ver Seleccion ------- ");
                    System.out.println(Pais1);
                    System.out.println("- Desea ver los jugadores añadidos? (si/no): ");
                    String Respuesta = teclado.next();
                    if (Respuesta.equalsIgnoreCase("si")){ 
                        System.out.println(Jugador1);
                    } else {
                        System.out.println();
                    }
                    break;
                    
                case 6:
                    System.out.println(" ------- Ver jugador ------- ");
                    System.out.println(Jugador1);
                    break;

                case 7:
                    System.out.println("--- Opción Incógnita ---");
                    break;
                
                case 8:
                    System.out.println("- Saliendo del programa...");
                    break;
                    
                default:
                    System.out.println("- Opcion no valida.");
            }

        } while (Opcion != 8);
        
        teclado.close();
    }
}