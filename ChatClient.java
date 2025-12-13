import java.io.*;
import java.net.*;

public class ChatClient {
    public static void main(String[] args){
        Socket socket = new Socket("localhost",5555);
        System.out.println("Подключено к чату");

        BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter toServer = new PrintWriter(socket.getOutputStream(),true);
        BufferedReader keyboard = new BufferedReader(
                new InputStreamReader(System.in));


        Thread receiver = new Thread(()-> {
            try {
                String message;
                while ((message= fromServer.readLine())!=null) {
                    System.out.println(message);
                }
            }catch (IOException e){
                System.out.println("Сервер отключился");
            }
        });
        receiver.start();

        String text;
        while ((text = keyboard.readLine()) != null) {
            if (text.equals("exit")) break;
            toServer.println(text);
        }
        socket.close();
    }
}
