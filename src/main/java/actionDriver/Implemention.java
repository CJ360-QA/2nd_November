package actionDriver;

public class Implemention implements Unimplimented{

	@Override
	public void pin(String name, int num) {

		System.out.println("static method");
	}
	
	public static void main(String[] args) {
		
	
		Unimplimented ump=new Implemention();

		ump.pin("chinmaya", a);
		 ump.pin3("kabi");
		 Unimplimented.pin2("kabi", a);
}
}