package servicio;

import dominio.Pelicula;

import java.util.ArrayList;

public class Servicio implements IServicio{
    ArrayList<Pelicula>peliculas=new ArrayList<>();
    @Override
    public void listarPeliculas() {
        System.out.println("Listado de Peliculas...");
        peliculas.forEach(System.out::println);
    }

    @Override
    public void agregarPeliculas(Pelicula pelicula) {
        peliculas.add(pelicula);
        System.out.println("Agregar Pelicula..");
    }

    @Override
    public void buscarPeliculas(Pelicula pelicula) {
        var indice=peliculas.indexOf(pelicula);
        if(indice >= 0){
            System.out.println("Pelicula encontrada en indice [" + indice + "]");
        }else{
            System.out.println("Pelicula no encontrada[" + indice + "]");
        }


    }

//    public static void main(String[] args){
//        //objetos
//        var pelicula1=new Pelicula("Hola Mundo");
//        var pelicula2=new Pelicula("Xmen");
//
//        //creamos servicio
//        IServicio is=new Servicio();
//
//        is.agregarPeliculas(pelicula1);
//        is.agregarPeliculas(pelicula2);
//
//        //listamos
//        is.listarPeliculas();
//
//        //buscar
//        is.buscarPeliculas(new Pelicula("Batman"));
//
//
//    }
}
