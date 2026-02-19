package servicio;

import auditoria.AuditoriaLogger;
import dominio.Pelicula;

import java.io.*;
import java.util.logging.Logger;

public class ServicioPeliculasArchivos implements IServicio{

    private final String NOMBRE_ARCHIVO="peliculas.txt";

    //bod
    public ServicioPeliculasArchivos(){
        var archivo=new File(NOMBRE_ARCHIVO);
        try {
            if(archivo.exists()){
                System.out.println("Ya existe el archivo");
            }else{
                var salida= new PrintWriter(new FileWriter(archivo));
            }
        } catch (IOException e) {
            System.out.println("Error al crear el archivo: "+ e.getMessage());
        }
    }
    @Override
    public void listarPeliculas() {
        var archivo = new File(NOMBRE_ARCHIVO);

        try {
            System.out.println("Listando peliculas.");
            //abrir el archivo para lectura
            var entrada=new BufferedReader(new FileReader(archivo));
            //leemos linea a linea el archivo
            String linea;
            linea=entrada.readLine();

            //ciclo para leer todox el documento
            while(linea!=null){
                var pelicula= new Pelicula(linea);
                System.out.println(pelicula);
                //volvemos a llamar y captura el valor de la siguiente
                linea=entrada.readLine();
            }

            entrada.close();;
        }catch(Exception e){
            System.out.println("Error al abrir el archivo."+ e.getMessage());
        }

    }

    @Override
    public void agregarPeliculas(Pelicula pelicula) {
        boolean anexar = false;
        var archivo = new File(NOMBRE_ARCHIVO);
        try {
            if(archivo.exists()){
                anexar=archivo.exists();
                //aqui viene lo chido..luisito
                var salida=new PrintWriter(new FileWriter(archivo,anexar));
                //agregar peli
                salida.println(pelicula);
                salida.close();
                System.out.println("Se agrego la peli..."+pelicula+"al archivo.");
                AuditoriaLogger.registrar("User","Se agrego la peli..."+pelicula+"al archivo. ");
            }
        }catch (Exception e){
            System.out.println("Error al crear el archivo"+e.getMessage());
        }
    }

    @Override
    public void buscarPeliculas(Pelicula pelicula) {
        var archivo= new File(NOMBRE_ARCHIVO);
      try {
          var entrada = new BufferedReader(new FileReader(archivo));
          String lineaTexto;
          lineaTexto=entrada.readLine();
          var indice=1;
          boolean encontrada=false;
          var peliculaBuscar=pelicula.getNombre();

          //recorrer el archivo
          while(lineaTexto!=null){
              if(peliculaBuscar!=null && peliculaBuscar.equalsIgnoreCase(lineaTexto)){
                  encontrada=true;
                  break;//romper el ciclo
              }
              //leemos la siguiente linea de texto
              lineaTexto=entrada.readLine();
              indice++;
          }//while
          
          if(archivo.exists()){

          }
      }catch (Exception e){
          System.out.println("Error al crear el archivo"+e.getMessage());
      }

    }
}
