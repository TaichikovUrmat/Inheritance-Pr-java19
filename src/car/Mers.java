package car;

public class Mers extends Avto_Salon {

    private String model;
    private int price;
    private String color;
    private int ear;


    public Mers() {
    }

    public Mers(String name, String address, String country, int numberCar, String model, int price, String color, int ear) {
        super(name, address, country, numberCar);
        this.model = model;
        this.price = price;
        this.color = color;
        this.ear = ear;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getEar() {
        return ear;
    }

    public void setEar(int ear) {
        this.ear = ear;
    }

    @Override
    public String toString() {
        return "Mers{" +
                "model='" + model + '\'' +
                ", price=" + price +
                ", color='" + color + '\'' +
                ", ear=" + ear +
                "} " + super.toString();
    }
}
