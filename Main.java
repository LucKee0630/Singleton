package sandbox;

public class Main {

	public static void main(String[] args) throws Exception {
		
		SingletonBase singleton = SingletonBase.getInstance();
		
		singleton.print("Hello, Singleton!");
	}
}
