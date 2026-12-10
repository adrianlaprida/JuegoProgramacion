package main.java.aventura.app;

import com.sun.source.doctree.EscapeTree;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

/**
 * Clase principal del juego "Tu Propia Aventura".
 * Esqueleto para la Misión 1 (UD1-UD3).
 * VUESTRO TRABAJO es rellenar todos los TODO
 */
public class Juego {

    // --- NÚCLEO: Definición de Datos (FASE 1) ---
    // Esta parte os la damos HECHA. Es el "contrato" del núcleo.

    private static String descripcionJuego = "Eres un Alumno de 1ºDAM, entras un día normal y corriente para dar clase de programación a primera hora con el Sr. Bermudo. " +
            "Pero algo pasó. De repente suena la alarma de incendio el instituto y empieza a volverse un caos en absoluto, los niños empiezan a chillar, correr, volverse locos por los pasillos. " +
            "Necesitas salir para sobrevivir, pero, Sr. Bermudo no te deja salir, dice que tiene que haber calma para que todo no se vuelva un caos, pero necesitas salir, asi que eliges huir por tu cuenta, y aquí empieza el juego...";

    // El mapa de habitaciones.
    // TODO: (Skin) ¡Rellenad esto con vuestras descripciones!
    private static String[] habitaciones = {
            "Estás en el aula de 1º DAM, hay una 'llave' y un 'extintor' para los incendios, sales de la clase y tienes una puerta a la DERECHA. ",  // Posición 0
            "Bien, has entrado en la habitacion de la derecha, no hay nadie, si miras bien verás unas 'llaves' colgando, recogelas, para abrir la puerta. ¡Mira!, hay una puerta a la DERECHA y a la izquierda vuelves a la anterior habitación. ", // Posición 1
            "Has entrado en recepción. Hay una puerta a la DERECHA y tienes la llave que recogiste del aula de 1º DAM (es la llave maestra), utilizala para salir. ", // Posición 2
            // Borra las habitaciones y escribe las tuyas
    };

    // Los objetos que hay en cada habitación.
    // TODO: (Skin) Rellenad esto con vuestros objetos
    private static String[][] objetosMapa = {
            {"llaveDorada", "extintor"},          // Objetos en Habitación 0
            {"llave"},                      // Objetos en Habitación 1
            {null},                         // Objetos en Habitación 2
    };

    // El inventario del jugador. Tamaño fijo.
    private static String[] inventario = new String[5];

    // Variable que guarda la posición actual del jugador
    private static int habitacionActual = 0; // Empezamos en la primera habitación


    // --- FIN DE LA DEFINICIÓN DE DATOS ---

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Puedes utilizar la clase MiEntradaSalida, que viviría en el paquete io
        boolean jugando = true;

        System.out.println("¡Huye de Bermudito'!");
        System.out.println("------------------------------------------");

        // TODO 1a: Muestra la descripción general del juego
        String llamarDescripcionJuego = descripcionJuego;
        System.out.println(descripcionJuego);
        // TODO 1b: Muestra la descripción de la primera habitación
        System.out.println(habitaciones[0]);


        // TODO 2: Iniciar el bucle principal del juego (game loop)
        while (jugando){
            // TODO 3: Leer el comando del usuario por teclado


            System.out.println("1.Ir a la habitacion de la derecha");
            System.out.println("2.Ir a la habitacion de la izquierda");
            System.out.println("3.Ayuda");
            System.out.println("4.Mirar");
            System.out.println("5.Inventario");
            System.out.println("6.Coger objeto");
            System.out.println("7.Salir");
            System.out.print("Que quieres hacer?: ");
            int comando = Integer.parseInt(scanner.nextLine());

            /*
            TODO 4: Crear un 'switch' o una estructura 'if-else if'
             para procesar el 'comando' del usuario.
             Debe gestionar como mínimo: "ayuda", "mirar", "inventario",
             "ir derecha", "ir izquierda", "coger [objeto]" y "salir".
             */
            switch (comando) {
                case 1:
                    posicionDerecha();
                    break;

                case 2:
                    posicionesIzquierda();
                    break;

                case 3:

                    System.out.println("-------------------------------------------------------------");
                    System.out.println("                         MENU DE AYUDA                       ");
                    System.out.println("-------------------------------------------------------------");
                    System.out.println();
                    System.out.println("OPCIONES DISPONIBLES");
                    System.out.println();
                    System.out.println(" ir a la derecha           - Vas a la habitación de la derecha");
                    System.out.println(" ir a la izquierda         - Vas a la habitación de la izquierda");
                    System.out.println(" mirar                     - Describe la sala y los objetos");
                    System.out.println(" coger                     - Coges y guardas los objeto en tu inventario (5 items max)");
                    System.out.println(" inventario                - Muestra los objetos que llevas en tu inventario");
                    System.out.println(" salir                     - Terminas el juego");
                    System.out.println();
                    System.out.println("-------------------------------------------------------------");

                    break;

                case 4:
                    metodoMirar();
                    break;

                case 5:
                    System.out.println("Este es tu inventario");
                    mostrarInventario(inventario);
                    break;

                case 6:
                    cogerObjeto();
                    break;

                case 7:
                    System.out.println("Adios");
                    jugando = false;
                    break;
            }

        }
        System.out.println("¡Gracias por jugar!");
        scanner.close();

    }

    static private void posicionDerecha() {
        if (habitacionActual < habitaciones.length - 1) {
            habitacionActual++;
            System.out.println(habitaciones[habitacionActual]);
        } else {
            System.out.println("No puedes ir a la derecha");
        }
    }

    static private void posicionesIzquierda() {
        if (habitacionActual > 0) {
            habitacionActual--;
            System.out.println(habitaciones[habitacionActual]);
        } else {
            System.out.println("No puedes ir a la izquierda");
        }
    }

    private static void mostrarInventario(String[] inventario) {
        boolean hayObjetos = false;
        for (int i = 0; i < inventario.length; i++) {
            if (inventario[i] != null) {
                System.out.println(Arrays.toString(inventario));
                hayObjetos = true;
            }
        }
        if (!hayObjetos) {
            System.out.println("El inventario esta vacio");
        }
    }

    private static void metodoMirar() {
        System.out.println(habitaciones[habitacionActual]);
        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
            if (objetosMapa[habitacionActual][i] != null) {
                System.out.println(objetosMapa[habitacionActual][i]);
            }
        }
    }


    private static void cogerObjeto() {
        boolean hayObjetoEnLaHabitacion = false;
        boolean objetoEncontrado = false;
        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {

            if (objetosMapa[habitacionActual][i] != null) {

                hayObjetoEnLaHabitacion = true;

            } else {
                System.out.println("No hay objeto en la habitacion");
            }
        }
        if (hayObjetoEnLaHabitacion) {
            int contadorInventario = 0;
            String objetoACoger;
            System.out.println("Hay estos objetos");
            for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
                if (objetosMapa[habitacionActual][i] != null) {
                    System.out.println(objetosMapa[habitacionActual][i]);
                }
            }
            System.out.println("¿Que objeto quieres coger?");
            objetoACoger = scanner.nextLine().toLowerCase(Locale.ROOT);
            for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
                if (objetosMapa[habitacionActual][i].equalsIgnoreCase(objetoACoger) && contadorInventario !=5) {
                    inventario[i] = objetoACoger;
                    objetosMapa[habitacionActual][i] = null;
                    System.out.println("El objeto " + objetoACoger + " esta en tu inventario");
                    contadorInventario++;
                    objetoEncontrado = true;
                }
            }
            if (!objetoEncontrado) {
                System.out.println("El objeto no existe");
            }
        }
    }

    /*
    (Opcional - Buenas Prácticas)
    Si el 'switch' se vuelve muy grande, podéis crear métodos privados
    para organizar el código, por ejemplo:
    private static void procesarComandoCoger(String comando) { ... }
    private static void mostrarInfoHabitacion() { ... }
    */
}