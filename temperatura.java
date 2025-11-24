import java.io.*;
import java.net.*;
import java.util.Random;

public class temperatura {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5000);

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        Random rand = new Random();

        while (true) {
            double temp = 20 + rand.nextInt(20);
            String msg = "temperatura;idTemp1;" + temp;

            out.println(msg);
            System.out.println("Inviato: " + msg);

            if (in.ready()) {
                System.out.println("SERVER: " + in.readLine());
            }

            Thread.sleep(2000);
        }
    }
}
