public class AddSSDDecorator extends AddRamDecorator{

    private int SSD;

    public AddSSDDecorator(Computer computer, int ramSize, int SSD) {
        super(computer, ramSize);
        this.SSD = SSD;
    }

    public double price(){
        double ssdPrice = 0;

        if (SSD == 1) {
            ssdPrice = 4000;
        } else if (SSD == 2) {
            ssdPrice = 8000;
        } else if (SSD == 4) {
            ssdPrice = 12000;
        } else ssdPrice = 0;

        return super.price() + ssdPrice;
    }

    public String description(){
        return super.description() + ", " + SSD + " TB SSD added.";
    }
}
