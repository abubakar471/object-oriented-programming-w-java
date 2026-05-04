public class Main {
    String modelName;
    int modelYear;

    public Main(String name, int year) {
        modelName = name;
        modelYear = year;
    }

    public Main(String name) {
        // Note: The call to this() must be the first statement inside the constructor.
        // When a constructor or method has a parameter with the same name as a class
        // variable, use this to update the class variable correctly.
        // To call another constructor in the same class and reuse code.
        this(name, 2020);
    }

    public Main(int modelYear) {
        modelName = "xxx";
        this.modelYear = modelYear;
    }

    public static void main(String[] args) {
        Main toyota = new Main("Toyota");
        Main audi = new Main("Audi", 2022);
        Main newModel = new Main(2024);

        System.out.println(toyota.modelName);
        System.out.println(toyota.modelYear);
        System.out.println(audi.modelName);
        System.out.println(audi.modelYear);
        System.out.println(newModel.modelYear + " " + newModel.modelName);
    }
}
