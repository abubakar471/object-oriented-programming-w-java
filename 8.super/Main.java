class Abbu {
	public Abbu(){
		System.out.println("abbu initialized");
	}
}

class Pola extends Abbu{
	public Pola(){
		super();
		System.out.println("pola created");
	}
}

public class Main{
	public static void main(String[] args){
		Pola bacca = new Pola();	
	}
}
