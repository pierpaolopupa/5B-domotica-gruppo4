import java.io.*;
import java.net.*;
import java.time.LocalTime;
import java.util.Random;

public class movimento {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5000);

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        Random rand = new Random();
        String[] zone = {"giardino", "cucina", "bagno"};

        while (true) {

            boolean movimento = rand.nextBoolean();
            String zona = zone[rand.nextInt(zone.length)];
            String ora = LocalTime.now().toString().substring(0, 5);

            String msg = "movimento;idMov1;" + movimento + ";" + zona + ";" + ora;

            out.println(msg);
            System.out.println("Inviato: " + msg);

            if (in.ready()) {
                System.out.println("SERVER: " + in.readLine());
            }

            Thread.sleep(3000);
        }
    }
}
