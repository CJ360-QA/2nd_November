package actionDriver;

public interface Unimplimented {

	
	int a=100;
	
	public void pin(String name, int num);
	public static void pin2(String name, int n) {
		System.out.println(name +" "+ n);
	}
	
	public default void pin3(String name) {
		System.out.println(name);
	}
}
