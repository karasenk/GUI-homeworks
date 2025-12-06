package hw_2;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Server {
    ServerSocket serverSocket;

    public static void main(String[] args){
        new Server().start(8098);
    }

    public void start(int port) {
        try {
            serverSocket = new ServerSocket(port);
            while (true)
                new ClientHandler(serverSocket.accept()).start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void stop() {
        try {
            serverSocket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

class ClientHandler extends Thread {
    private static List<Socket> clients = new ArrayList<>();
    private Socket clientSocket;
    private PrintWriter out;
    private BufferedReader in;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
        clients.add(socket);
    }
    public void run() {
        try {
            in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                for (Socket client : clients){
                    if (!client.equals(this.clientSocket) && !client.isClosed()){
                        out = new PrintWriter(client.getOutputStream(), true);
                        out.println("user " + client.getPort() + ": " + inputLine);
                    }
                }
            }
            in.close();
            clientSocket.close();
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}