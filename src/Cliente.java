import java.io.IOException;
import java.net.Socket;

/**
 * Clase Cliente que se conecta a un Servidor para iniciar el chat asíncrono.
 * @author Jorge Camacho
 * @version 1.0
 */
public class Cliente {
    public static void main(String[] args) {
        String host = "localhost"; // Cambiar si el servidor está en otra máquina
        int puerto = 5000;
        
        try {
            // Realiza la conexión al servidor 
            Socket socketServidor = new Socket(host, puerto);
            System.out.println("¡Conectado exitosamente al servidor!");
            
            // Se lanzan los dos hilos (envío y recepción) 
            Thread hiloEnvio = new Thread(new HiloEnvio(socketServidor));
            Thread hiloRecepcion = new Thread(new HiloRecepcion(socketServidor));
            
            hiloEnvio.start();
            hiloRecepcion.start();
            
        } catch (IOException e) {
            System.out.println("Error al intentar conectar con el servidor: " + e.getMessage());
        }
    }
}