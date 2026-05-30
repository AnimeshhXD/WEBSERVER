package SingleThreaded;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class server {

    public static class Client {
        public void run() throws IOException {
            int port = 8010;

            try (ServerSocket socket = new ServerSocket(port)) {
                socket.setSoTimeout(100000);
                while (true) {
                    try {
                        System.out.println("Waiting for client on port " + socket.getLocalPort() + "...");
                        try (Socket server = socket.accept();
                                BufferedReader in = new BufferedReader(new InputStreamReader(server.getInputStream()));
                                PrintWriter out = new PrintWriter(server.getOutputStream(), true)) {
                            System.out.println("Just connected to " + server.getRemoteSocketAddress());
                            String requestLine = in.readLine();
                            System.out.println(requestLine);

                            out.println("HTTP/1.1 200 OK");
                            out.println("Content-Type: text/plain");
                            out.println("Connection: close");
                            out.println();
                            out.println("Thank you for connecting to " + server.getLocalSocketAddress());
                            out.println("Goodbye!");
                        }
                    } catch (SocketTimeoutException s) {
                        System.out.println("Socket timed out!");
                        break;
                    } catch (IOException e) {
                        e.printStackTrace();
                        break;
                    }
                }
            }
        }

        public Runnable getRunnable() {
            
            throw new UnsupportedOperationException("Unimplemented method 'getRunnable'");
        }
    }

    public static void main(String[] args) {

        try {
            new Client().run();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
