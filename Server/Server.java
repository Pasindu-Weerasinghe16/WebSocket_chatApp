import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server{
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(1234)) {
            while (true) {
                try (Socket socket = serverSocket.accept();
                     InputStreamReader inputStreamReader = new InputStreamReader(socket.getInputStream());
                     OutputStreamWriter outputStreamWriter = new OutputStreamWriter(socket.getOutputStream());
                     BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                     BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter)) {

                    while (true) {
                        String msgFromClient = bufferedReader.readLine();
                        if (msgFromClient == null) {
                            break; // client disconnected
                        }
                        System.out.println("client:" + msgFromClient);

                        bufferedWriter.write("Msg Received.");
                        bufferedWriter.newLine();
                        bufferedWriter.flush();

                        if (msgFromClient.equalsIgnoreCase("BYE")) {
                            break;
                        }
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}