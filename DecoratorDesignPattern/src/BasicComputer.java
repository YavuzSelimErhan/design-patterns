public class BasicComputer implements Computer{
    @Override
    public double price() {
        return 20000;
    }

    @Override
    public String description() {
        return "Basic computer";
    }
}
