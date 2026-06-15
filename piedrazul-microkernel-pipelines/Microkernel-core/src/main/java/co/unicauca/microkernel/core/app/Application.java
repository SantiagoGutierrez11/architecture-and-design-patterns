package co.unicauca.microkernel.core.app;

import co.unicauca.microkernel.core.plugin.manager.ReportPluginManager;
import co.unicauca.microkernel.core.presentation.Console;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author santi
 */
public class Application {

    public static void main(String[] args) {
        // 1. Obtener la ruta base donde reside el .jar o las clases
        String basePath = getBaseFilePath();
        
        try {
            // 2. Inicializar el Manager de Plugins (Carga el archivo plugin.properties)
            ReportPluginManager.init(basePath);
            
            // 3. Lanzar la interfaz de usuario 
            Console presentationObject = new Console();
            presentationObject.start();
            
        } catch (Exception ex) {
            Logger.getLogger(Application.class.getName()).log(Level.SEVERE, 
                "Error fatal al iniciar la aplicación. Verifique plugin.properties.", ex);
        }
    }

    /**
     * Calcula la ruta base de ejecución para encontrar archivos de configuración.
     */
    private static String getBaseFilePath() {
        try {
            String path = Application.class.getProtectionDomain().getCodeSource().getLocation().getPath();
            path = URLDecoder.decode(path, "UTF-8");
            File pathFile = new File(path);
            if (pathFile.isFile()) {
                path = pathFile.getParent();
                if (!path.endsWith(File.separator)) {
                    path += File.separator;
                }
            }
            return path;
        } catch (UnsupportedEncodingException ex) {
            Logger.getLogger(Application.class.getName()).log(Level.SEVERE, 
                "Error al procesar la ruta del archivo", ex);
            return null;
        }
    }
}