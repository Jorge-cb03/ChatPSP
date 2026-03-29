import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 * Hilo encargado de recibir mensajes desde el socket TCP y mostrarlos por pantalla.
 * @author Jorge Camacho 
 * @version 1.0
 */
public class HiloRecepcion implements Runnable {
    private Socket socket;
    private BufferedReader entrada;

    /**
     * Constructor de la clase HiloRecepcion.
     * @param socket El socket del que se recibirán los datos.
     */
    public HiloRecepcion(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            // Se inicializa el flujo de entrada de datos
            entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String mensajeRecibido;
            
            // Bucle permanente esperando datos y mostrándolos por pantalla 
            while ((mensajeRecibido = entrada.readLine()) != null) {
                System.out.println("-> " + mensajeRecibido);
            }
        } catch (IOException e) {
            System.out.println("Conexión finalizada o error en recepción.");
        }
    }
}