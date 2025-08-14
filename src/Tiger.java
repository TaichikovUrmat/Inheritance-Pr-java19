public class Tiger extends Animals {

    private int number;

    public Tiger(String name, String gender, int age,int number) {
        super(name, gender, age);
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "Tiger{" +
                "number=" + number +
                "} " + super.toString();
    }
}
