import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Scanner;
import java.net.SocketException;

/**
 * Client Class
 * 
 * Functionality:
 * - establishes and maintains a connection with server
 * - can send and receives messages to and from the server
 * - 
 */
public class SimpleClient {
	private int serverPort;
	private String hostServer;
	private Socket socket;
	private DataInputStream input;
	private DataOutputStream output;
	private Scanner scanner = new Scanner(System.in);
	private int id;
	
	public SimpleClient (String host) {
		this.hostServer = host;
		serverPort = 1254;
	}
	
	public SimpleClient (String host, int serverPort) {
		this.hostServer = host;
		this.serverPort = serverPort;
	}
	
	public void runClient() {
		try {
			connectToServer();
			getStream();
			processConnection();
		}
		
		catch (UnknownHostException e) {
			System.err.println("host exception");
		}
		catch (IOException e) {
			
			System.err.println("Server not available. Message not sent.");
		}
		finally {
			closeConnection();
		}
	}
	
	
	private void connectToServer() throws UnknownHostException, IOException, SocketException{
		try {
			System.out.println("connecting...");
			socket = new Socket(InetAddress.getByName(hostServer), serverPort);
		}
		catch (UnknownHostException e) {
			System.err.println("Host not found while connecting to server");
			throw e;
		}
		catch (IOException e) {
			System.err.println("Host not found while connecting to server");
			throw e;
		}
	}
	
	private void getStream() throws IOException{
		input = new DataInputStream(socket.getInputStream());
		output = new DataOutputStream(socket.getOutputStream());
		output.flush();
	}
	
	private void processConnection() throws IOException{
		System.out.println("connected.");
		id = input.read();
		System.out.println("You are client " + id);
		String message;
		do 
		{
			System.out.print("CLIENT " + id + ": ");
			message = scanner.nextLine();
			output.writeUTF(message);
			System.out.println("SERVER: " + input.readUTF());
			output.flush();
		}
		while (!message.equalsIgnoreCase("exit"));
		closeConnection();
	}
	
	private void closeConnection() {
		try
		{
			if (input != null) {input.close();}
			if (output != null) {output.close();}
			if (socket != null) {socket.close();}
		}
		catch (IOException e)
		{
			System.err.print("Error closing connection.");
		}
	}
}
