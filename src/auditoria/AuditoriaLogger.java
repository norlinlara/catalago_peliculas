package auditoria;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class AuditoriaLogger {
    private static Logger logger = Logger.getLogger("AuditoriaSistema");
     static {
         try {
             //Archivo .log
             FileHandler fileHandler = new FileHandler("auditoria.log" , true);

             //Formato del log
             fileHandler.setFormatter(new SimpleFormatter());

             logger.addHandler(fileHandler);
             logger.setUseParentHandlers(false);
             logger.setLevel(Level.INFO);

         } catch (IOException e) {
             System.out.println("Error al crear el archivo de auditoria" +e.getMessage());
         }
     }

     //metodo para registrar acciones
    public static void registrar(String usuario, String accion){
         logger.info("Usuario:"+usuario + " | accion"+ accion);
    }
}
