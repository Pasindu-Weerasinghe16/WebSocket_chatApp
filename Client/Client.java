import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Client{
            public static void main(String[] args) {

                try (Socket socket = new Socket("localhost", 1234);
                     InputStreamReader inputStreamReader = new InputStreamReader(socket.getInputStream());
                     OutputStreamWriter outputStreamWriter = new OutputStreamWriter(socket.getOutputStream());
                     BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                     BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
                     Scanner scanner = new Scanner(System.in)) {

                    while (true) {
                        String msgToSend = scanner.nextLine();
                        bufferedWriter.write(msgToSend);
                        bufferedWriter.newLine();
                        bufferedWriter.flush();

                        String serverReply = bufferedReader.readLine();
                        if (serverReply == null) {
                            break;
                        }
                        System.out.println("Server: " + serverReply);

                        if (msgToSend.equalsIgnoreCase("BYE")) {
                            break;
                        }
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }

            }

}
