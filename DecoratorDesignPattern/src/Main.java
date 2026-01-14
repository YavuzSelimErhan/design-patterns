public class Main {
    public static void main(String[] args) {

        //Basic computer
        Computer computer = new BasicComputer();
        System.out.println("Description: " + computer.description());
        System.out.println("Price: " + computer.price() + " TL");

        //Ram added computer
        Computer ramComputer = new AddRamDecorator(new BasicComputer(), 16);
        System.out.println("Description: " + ramComputer.description());
        System.out.println("Price: " + ramComputer.price() + " TL");

        //SSD added computer
        Computer ssdComputer = new AddSSDDecorator(new BasicComputer(), 16, 2);
        System.out.println("Description: " + ssdComputer.description());
        System.out.println("Price: " + ssdComputer.price() + " TL");
    }
}