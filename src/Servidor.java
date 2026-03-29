import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Clase Servidor que espera la conexión de un Cliente para iniciar el chat asíncrono.
 * @author Jorge Camacho
 * @version 1.0
 */
public class Servidor {
    public static void main(String[] args) {
        int puerto = 5000; // Puedes usar el puerto que prefieras
        
        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("Servidor iniciado. Esperando conexión del cliente en el puerto " + puerto + "...");
            
            // Espera a que el cliente se conecte 
            Socket socketCliente = servidor.accept();
            System.out.println("¡Cliente conectado desde " + socketCliente.getInetAddress() + "!");
            
            // Se lanzan los dos hilos (envío y recepción) 
            Thread hiloEnvio = new Thread(new HiloEnvio(socketCliente));
            Thread hiloRecepcion = new Thread(new HiloRecepcion(socketCliente));
            
            hiloEnvio.start();
            hiloRecepcion.start();
            
        } catch (IOException e) {
            System.out.println("Error al iniciar el servidor: " + e.getMessage());
        }
    }
}