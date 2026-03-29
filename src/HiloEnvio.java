import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/**
 * Hilo encargado de leer mensajes por teclado y enviarlos a través del socket TCP.
 * @author Jorge Camacho
 * @version 1.0
 */
public class HiloEnvio implements Runnable {
    private Socket socket;
    private PrintWriter salida;

    /**
     * Constructor de la clase HiloEnvio.
     * @param socket El socket a través del cual se enviarán los datos.
     */
    public HiloEnvio(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            // Se inicializa el flujo de salida de datos y el escáner del teclado
            salida = new PrintWriter(socket.getOutputStream(), true);
            Scanner teclado = new Scanner(System.in);
            
            String mensaje;
            // Bucle permanente leyendo datos de la entrada estándar 
            while (!socket.isClosed()) {
                mensaje = teclado.nextLine();
                salida.println(mensaje); // Envía el mensaje al otro extremo
            }
        } catch (IOException e) {
            System.out.println("Error en el envío de datos: " + e.getMessage());
        }
    }
}