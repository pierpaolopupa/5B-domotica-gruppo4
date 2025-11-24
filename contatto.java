import java.io.*;
import java.net.*;
import java.util.Random;

public class contatto {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5000);

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        Random rand = new Random();
        String[] zone = {"ingresso", "cucina", "garage"};

        while (true) {

            boolean aperta = rand.nextBoolean();
            String zona = zone[rand.nextInt(zone.length)];

            String msg = "contatto;idDoor1;" + aperta + ";" + zona;

            out.println(msg);
            System.out.println("Inviato: " + msg);

            if (in.ready()) {
                System.out.println("SERVER: " + in.readLine());
            }

            Thread.sleep(2500);
        }
    }
}
