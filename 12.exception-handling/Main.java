public class Main{
	public static void main(String[] args){
		try{
			int arr[] = {1,2,3,4};
			System.out.println(arr[9]);
		
		} catch(ArithmeticException | ArrayIndexOutOfBoundsException e){
			System.out.println("error : OUT_OF_BOUNDS or Vulbal math korsos bolod");
		} finally {
			System.out.println("try catch block is finished finally");
		}
	}
}
