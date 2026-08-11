public class ClientMain {

	public static void main(String[] args) {
		try {
			SimpleClient client = new SimpleClient("localhost");
			client.runClient();
		}
		catch (Exception e) {
			System.err.println("Client unexpectedly terminated");
		}
	}

}
