package lan.hardcoder;

import lan.hardcoder.Controler.FileSystemControler;
import lan.hardcoder.Model.FileSystem;
import lan.hardcoder.Utils.HibernateSessionHandler;
import org.hibernate.Session;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Clase principal del proyecto FileMaster.
 * <p>
 * Punto de entrada del programa que inicializa la sesión de Hibernate,
 * carga los sistemas de archivos y los escanea.
 * </p>
 *
 * @author Juanfran
 * @since 1.0
 */
public class Main {

    /**
     * Método principal del programa.
     * <p>
     * Inicializa la sesión de Hibernate, crea un controlador de sistemas de archivos,
     * carga los sistemas de archivos en la base de datos y los escanea.
     * </p>
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Session session = new HibernateSessionHandler().getSessionFactory().openSession();
        FileSystemControler fsc = new FileSystemControler(session);
       // fsc.FileSystemLoader();

        /*
         * Ejemplo de uso para escanear un sistema de archivos específico.
         * Descomentar para probar el escaneo.
         */


        ArrayList<FileSystem> fs = fsc.getFileSystemList();
        for (FileSystem f: fs) {
            // Buscar el sistema de archivos con ID 1
            //if (f.getId() == 1) {
                System.out.println(f.toString());
                try {
                    //f.getChildren();
                    fsc.scanFileSystem(f);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            //}
        }

        session.close();
    }
}