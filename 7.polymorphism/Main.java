class Animal {
	protected String animalName = "";

	public String getAnimalName(){
		return animalName;
	}

	protected void sound() {
		System.out.println("animals sound");
	}
}

class Cat extends Animal {
	public Cat(String name){
		this.animalName = name;
	}

	@Override
	public void sound(){
		System.out.println(this.animalName + " is meowing...");
	}
}

class Dog extends Animal {
	public Dog(String name){
		this.animalName = name;
	} 
	
	@Override
	public void sound(){
		System.out.println(this.animalName + " is barking...");
	}
}

class Main{
	public static void main(String[] args){
		Animal cat = new Cat("Pussy");
		Animal dog = new Dog("Rottweiler");
		
		System.out.println(cat.getAnimalName());
		System.out.println(dog.getAnimalName());

		cat.sound();
		dog.sound();
	}
}
