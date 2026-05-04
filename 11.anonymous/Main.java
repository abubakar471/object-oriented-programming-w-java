interface User{
	public void showInfo();
}

public class Main{
	public static void main(String[] args){
		User newUser = new User(){
			public void showInfo() {
				System.out.println("new user initiated");
			}
		};

		newUser.showInfo();
	}
}
