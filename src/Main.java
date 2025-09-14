public class Main {
    public static void main(String[] args) {
        ComputerBuilder builder = new ComputerBuilder();
        ComputerDirector director = new ComputerDirector(builder);

        Computer officePC = director.constructOfficePC();
        Computer serverPC = director.constructServerPC();
        Computer laptopPC = director.constructLaptopPC();

        System.out.println(officePC);
        System.out.println(serverPC);
        System.out.println(laptopPC);
    }
}
