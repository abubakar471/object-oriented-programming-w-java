interface Student{	
	public void poke();
}

class CollegeStudent implements Student{
	public String name = "college student";

	public void poke(){
		System.out.println(this.name + " says " + "yamete kudasai ahh");
	}

}

class UniversityStudent implements Student{
	public String name = "university student";

	public void poke(){
		System.out.println(this.name + " says " + "yamete kudasai ahh");
	}
	
}

public class Main{
	public static void main(String[] args){
		CollegeStudent colStd = new CollegeStudent();
	System.out.println(colStd.name);
	colStd.poke();

	UniversityStudent uniStd = new UniversityStudent();
	System.out.println(uniStd.name);
	uniStd.poke();
	}
}
