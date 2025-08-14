import car.Avto_Salon;
import car.Mers;

public class Main {
    public static void main(String[] args) {

//        Avto_Salon salon = new Avto_Salon();
//        salon.setName("Sultan_Avto");
//        salon.setAddress("chyi 119");
//        salon.setCountry("Bishkek");
//        salon.setNumberCar(50);
//        System.out.println(salon);
//        System.out.println("--------------------------------");

        Mers mers = new Mers();
        mers.setName("Sultan_Avto");
        mers.setAddress("chyi 119");
        mers.setCountry("Bishkek");
        mers.setNumberCar(3);

        mers.setModel("S class");
        mers.setPrice(40000);
        mers.setColor("kara");
        mers.setEar(2000);

        System.out.println(mers);
        System.out.println( "------------------------------");


        Mers mers1 = new Mers();
        mers1.setName("Ernis_Avto");
        mers1.setAddress("chyi 10");
        mers1.setCountry("Bishkek");
        mers1.setNumberCar(10);

        mers1.setModel("S class");
        mers1.setPrice(10000);
        mers1.setColor("Ak");
        mers1.setEar(2005);

        System.out.println(mers1);

//         // инкапцулясия
//        Animals animals = new Animals();
//        animals.setName("puma");
//        animals.setGender("Female");
//        animals.setAge(10);
//        System.out.println(animals);
//        System.out.println("-------------------------");
//        // инкапцулясия
//        Sheep sheep = new Sheep();
//        sheep.setName("baran");
//        sheep.setGender("Male");
//        sheep.setAge(4);
//        sheep.setColor("Ak");
//        System.out.println(sheep);
//        System.out.println("-------------------------");
//        // constructor
//        Tiger tiger = new Tiger("Sherxan","Male",20,101);
//        System.out.println(tiger);
//

    }
}