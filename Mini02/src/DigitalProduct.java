public class DigitalProduct extends Product {
    private double sizeMB;

    public DigitalProduct(String id, String name, double price, double sizeMB) {
        super(id, name, price);
        this.sizeMB = sizeMB;
    }

    public double getSizeMB() {
        return sizeMB;
    }

    public void setSizeMB(double sizeMB) {
        this.sizeMB = sizeMB;
    }

    @Override
    public void displayInfo() {
        System.out.printf("[Digital] id=%s, name=%s, price=%.2f, size=%.2fMB\n", id, name, price, sizeMB);
    }
}