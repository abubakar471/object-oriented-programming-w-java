public class Main{
    String name = "abdevs";

    public static void main(String[] args){
        Main myObj = new Main();
        myObj.name = "fuck you";

        System.out.println("printing from the main function " + myObj.name);
        show();
 
    }

    public static void show(){
        Main txt = new Main();

        System.out.println("printing from the show function " + txt.name);
    }
};