public class AddRamDecorator extends ComputerDecorator{

    private int ramSize;

    public AddRamDecorator(Computer computer, int ramSize){
        super(computer);
        this.ramSize = ramSize;
    }

    public double price(){
        double ramPrice = 0;
        switch (ramSize) {
            case 8:
                ramPrice = 4500;
                break;
            case 16:
                ramPrice = 9000;
                break;
            default:
                ramPrice = 0;
        }
        return super.price() + ramPrice;
    }

    public String description() {
        return super.description() + ", " + ramSize + "GB ram added";
    }
}
