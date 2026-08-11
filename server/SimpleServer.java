import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;
import java.util.ArrayList;

public class SimpleServer {
	
	private int serverPort;
	private ServerSocket serverSocket;
	private Socket socket;
	private DataInputStream input;
	private DataOutputStream output;
	private Scanner scanner = new Scanner(System.in);
	private int count;
	
	public SimpleServer() {
		serverPort = 1254;
	}
	
	public SimpleServer(int port) {
		this.serverPort = port;
	}
	
	public void runServer() throws IOException {	
		serverSocket = new ServerSocket(serverPort);
		while (true) {
			try {
				waitForConnection();
				getStream();
				processConnection();
			}
			catch (IOException e) {
				System.err.println("Server ended connection to client " + count);
			}
			finally 
			{
				closeConnection();
			}
		}

	}
	
	private void waitForConnection() throws IOException {
			System.out.println("Establishing connection...");
			socket = serverSocket.accept();
	}
	
	private void getStream() throws IOException {
			output = new DataOutputStream(socket.getOutputStream());
			input = new DataInputStream(socket.getInputStream());
			output.flush();
	}
	
	private void processConnection() throws IOException {
		count++;
		System.out.println("connected to client " + count);
		System.out.println("waiting for client message...");
		output.write(count);
		String clientMessage = null;
		String serverMessage = null;
		do {
			clientMessage = input.readUTF();
			System.out.println("CLIENT " + count + ": " + clientMessage);
			if (!clientMessage.equalsIgnoreCase("exit")) {
				System.out.print("SERVER: ");
				serverMessage = scanner.nextLine();
				output.writeUTF(serverMessage);
				output.flush();
			}
		}
		while (!clientMessage.equalsIgnoreCase("exit"));
		System.out.println("Ending connection to CLIENT " + count);
	}
	
	private void closeConnection() {
		try
		{
			input.close();
			output.close();
			socket.close();
		}
		catch (IOException e)
		{
			System.err.print("Error closing connection.");
		}
	}

}
