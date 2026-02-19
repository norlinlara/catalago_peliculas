package presentacion;

import dominio.Pelicula;
import servicio.IServicio;
import servicio.Servicio;
import servicio.ServicioPeliculasArchivos;

import java.util.Scanner;

public class CatalagoPeliculas {
    public static void main(String[] args) {
        //declarar unas variables
        var salir = false;
        var consola = new Scanner(System.in);

        //implementacion de servicios
        // IServicio servicio= new Servicio();
        //IServicio servicio = new Servicio();
        IServicio servicio = new ServicioPeliculasArchivos();
        //menu
        do {
            try {
                salir = ejecutarOpciones(consola, servicio);
            } catch (Exception e) {
                System.out.println("Ocurrio un erro: " + e.getMessage());
            }
        } while (!salir);
    }
        //mostrar menu
    private static void mostrarMenu(){
        System.out.println("""
                \n-----CATALAGO DE PELICULAS-----
                1.Agregar peliculas.
                2.Listar Peliculas.
                3.Buscar peliculas
                4.Salir
                """);
    }

    //mostra menu
    private static boolean ejecutarOpciones(Scanner consola,
                                            IServicio serPeli){
        mostrarMenu();
        System.out.println("Escoja una Opcion: "); var opciones=Integer.parseInt(consola.nextLine());
        var salir=false;
        switch (opciones){
            case 1 ->{
                System.out.println("Ingrese el nombre de la pelicula: "); var nombrePelicula=consola.nextLine();
                serPeli.agregarPeliculas(new Pelicula(nombrePelicula));
            }//1
            case 2 -> {
                serPeli.listarPeliculas();
            }//2
            case 3 ->{
                System.out.println("Ingrese el nombre de la pelicula"); var nombrePelicula=consola.nextLine();
                serPeli.buscarPeliculas(new Pelicula(nombrePelicula));
            }//3
            case 4 ->{
                System.out.println("Saliendo del sistema...");
                salir=true;
            }
            default -> {
                System.out.println("opcion no valida..");
            }//default
        }//opciones

        return salir;
    }//ejecutar opciones

}// fin main