public class ServerMain {

	public static void main(String[] args) {
		try {
			SimpleServer server = new SimpleServer();
			server.runServer();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
