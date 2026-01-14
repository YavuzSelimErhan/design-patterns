public class ComputerDecorator implements Computer{

    protected Computer computer;

    public ComputerDecorator(Computer computer){
        this.computer = computer;
    }

    @Override
    public double price() {
        return computer.price();
    }

    @Override
    public String description() {
        return computer.description();
    }
}
