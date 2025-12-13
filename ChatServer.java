import com.sun.javafx.geom.AreaOp;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {
    static List<PrintWriter> allWriters = new ArrayList<>();

    public static void main(String[] args) throws IOException{
        ServerSocket server = new ServerSocket(5555);

        while (true){
            Socket client = server.accept();
            System.out.println("Новый человек в чате");

            PrintWriter out = new PrintWriter(client.getOutputStream(),true);
            allWriters.add(out);

            new Thread(()->{
                try{
                    BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));

                    String text;

                    while((text = in.readLine()) !=null) {
                        System.out.println(text);

                        for (PrintWriter writer : allWriters) {
                            writer.println("Cooбщение:" + text);
                        }
                    }
                } catch (IOException e){
                    System.out.println("Вышел из чата");
                }


            }).start();
        }

    }
}
