package hw_2;

import java.io.*;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        try (Socket clientSocket = new Socket("127.0.0.1", 8098)) {

            Sending sendingThread = new Sending(clientSocket);
            Listening listeningThread = new Listening(clientSocket);
            sendingThread.start();
            listeningThread.start();
            sendingThread.join();
            listeningThread.join();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

class Sending extends Thread{
    Socket socket;
    Sending(Socket socket){
        this.socket = socket;
    }
    public void run(){
        try{
            BufferedReader systemReader = new BufferedReader(new InputStreamReader(System.in));
            BufferedWriter writer = new BufferedWriter(new PrintWriter(this.socket.getOutputStream()));
            String message;
            while ((message = systemReader.readLine()) != null){
                writer.write(message + "\n");
                writer.flush();
            }
            writer.close();
            System.out.println("сдох sending");
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}

class Listening extends Thread{
    Socket socket;
    Listening(Socket socket){
        this.socket = socket;
    }
    public void run(){
        try{
            BufferedReader reader = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
            String message;
            while ((message = reader.readLine()) != null){
                System.out.println(message);
            }
            reader.close();
            System.out.println("сдох listening");
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}