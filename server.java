import java.io.*;
import java.net.*;

public class server {

    private static final int PORT = 5000;
    private static final int LIMIT_TEMPERATURA = 35;
    private static final int ORA_ALLARME_MOVIMENTO = 22;

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(PORT);
        System.out.println("Server avviato sulla porta " + PORT);

        while (true) {
            Socket socket = serverSocket.accept();
            System.out.println("Nuovo client connesso.");
            new Thread(new ClientHandler(socket)).start();
        }
    }

    static class ClientHandler implements Runnable {

        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try {
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                String line;

                while ((line = in.readLine()) != null) {
                    messaggi msg = parseMessage(line);
                    System.out.println("Ricevuto: " + msg);

                    String allarme = checkAlarm(msg);

                    if (allarme != null) {
                        out.println("ALLARME: " + allarme);
                        System.out.println(">>> " + allarme);
                    }
                }

            } catch (Exception e) {
                System.out.println("Client disconnesso.");
            }
        }


        private messaggi parseMessage(String data) {

            String[] p = data.split(";");
            messaggi m = new messaggi();
            m.tipo = p[0];
            m.id = p[1];

            switch (m.tipo) {
                case "temperatura" -> m.valoreDouble = Double.parseDouble(p[2]);
                case "movimento" -> {
                    m.valoreBoolean = Boolean.parseBoolean(p[2]);
                    m.zona = p[3];
                    m.ora = p[4];
                }
                case "contatto" -> {
                    m.valoreBoolean = Boolean.parseBoolean(p[2]);
                    m.zona = p[3];
                }
            }
            return m;
        }

        private String checkAlarm(messaggi m) {

            switch (m.tipo) {
                case "temperatura" -> {
                    if (m.valoreDouble > LIMIT_TEMPERATURA)
                        return "Temperatura troppo alta: " + m.valoreDouble;
                }

                case "movimento" -> {
                    int ora = Integer.parseInt(m.ora.split(":")[0]);
                    if (m.valoreBoolean && ora > ORA_ALLARME_MOVIMENTO)
                        return "Movimento sospetto in " + m.zona + " alle ore " + m.ora;
                }

                case "contatto" -> {
                    if (m.valoreBoolean)
                        return "Porta aperta in " + m.zona;
                }
            }
            return null;
        }
    }
}
