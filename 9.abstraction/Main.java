abstract class Student{
	public abstract void maraKha();
	public void examData(){
		System.out.println("Exam Ashi Gelo! Mabud rokkha koro");
	}
}

class SecondSem extends Student{
	public void maraKha(){
		System.out.println("areh, vai eee 2, math-2, sesh abar, RETAKE MUST");
	}
}

class ThirdSem extends Student{
	public void maraKha() {
		System.out.println("ThirdSem toh ez, no mara khaoa");
	}
}

public class Main{
	public static void main(String[] args){
		SecondSem secSem = new SecondSem();
		ThirdSem thSem = new ThirdSem();

		secSem.examData();
		secSem.maraKha();

		thSem.examData();
		thSem.maraKha();

	}
}


