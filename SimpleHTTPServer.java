import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;
//http://localhost:8080/
public class SimpleHTTPServer {

    public static void main(String args[] ) throws IOException {

        ServerSocket server = new ServerSocket(8080);
        System.out.println("Listening for connection on port 8080 ....");
        while (true) {
            try (Socket clientSocket = server.accept()) {
            InputStreamReader isr =  new InputStreamReader(clientSocket.getInputStream());
            BufferedReader reader = new BufferedReader(isr);
            String line = reader.readLine();            
            while (!line.isEmpty()) {
                System.out.println(line);
                line = reader.readLine();
            }
            Date today = new Date();
            String body = """
            <h1>Hello!</h1>
            <p>Today is %s</p>
                <iframe width="500" height="350" src="https://www.youtube.com/embed/v3iYK_ckRv8"
            allowfullscreen></iframe>
            
            """.formatted(today);
            String response = "HTTP/1.1 200 OK\r\nContent-Type: text/html\r\n\r\n" + body;
            clientSocket.getOutputStream().write(response.getBytes("UTF-8"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}