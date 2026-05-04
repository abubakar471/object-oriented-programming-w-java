class Main{
	protected int wheels = 4;
	public void honk() {
		System.out.println("honking...");
	}
}

class Car extends Main{
	private String brand = "ford";

	public static void main(String[] args){
		Car car = new Car();
		car.honk();

		System.out.println(car.wheels + " " + car.brand);
	}
}



