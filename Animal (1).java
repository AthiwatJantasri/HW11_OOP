import java.util.Objects;

// Enum
enum Color {
    BLACK, WHITE, GREY, BROWN, DARK_BROWN, BLACK_STRIPES, WHITE_STRIPES
}

enum Size {
    SMALL, MEDIUM, LARGE, HUGE
}

// 1.1 สร้าง Interface สำหรับพฤติกรรมพื้นฐาน และ 1.2 กำหนด default method printInfo
interface AnimalBehavior {
    void sound();
    void eat();
    
    // Getter จำเป็นต้องมีเพื่อให้ default method เข้าถึงข้อมูลได้
    Color getColor();
    Size getSize();

    // 1.2 Default Method
    default void printInfo() {
        System.out.println("--- Animal Info (from Interface) ---");
        System.out.println("Color: " + getColor());
        System.out.println("Size: " + getSize());
    }
}

// Interface แยกสำหรับการเคลื่อนที่ (Segregation)
interface RunBehavior {
    void run();
}

interface FlyBehavior {
    void fly();
}

interface SwimBehavior {
    void swim();
}

// Abstract Class หลัก (Implement AnimalBehavior)
abstract class Animal implements AnimalBehavior {
    protected Color color;
    protected Size size;

    public Animal(Color color, Size size) {
        this.color = color;
        this.size = size;
    }

    // Implement methods from Interface to expose fields
    @Override
    public Color getColor() { return this.color; }
    
    @Override
    public Size getSize() { return this.size; }

    // 1.3 Override toString (Java style)
    @Override
    public String toString() {
        return "Animal{color=" + color + ", size=" + size + "}";
    }
    
    // 1.6 Helper for Equality check (Base implementation)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Animal other = (Animal) obj;
        return this.color == other.color && this.size == other.size;
    }
}

// ======================

// Mammalia implement RunBehavior
abstract class Mammalia extends Animal implements RunBehavior {
    protected int numberBabies;

    public Mammalia(Color color, Size size, int numberBabies) {
        super(color, size);
        this.numberBabies = numberBabies;
    }

    @Override
    public void run() {
        System.out.println("Moving: Running on the ground");
    }
}

// Aves implement FlyBehavior
abstract class Aves extends Animal implements FlyBehavior {
    public Aves(Color color, Size size) {
        super(color, size);
    }

    @Override
    public void fly() {
        System.out.println("Moving: Flying in the sky");
    }
}

// Osteichthyes implement SwimBehavior
abstract class Osteichthyes extends Animal implements SwimBehavior {
    public Osteichthyes(Color color, Size size) {
        super(color, size);
    }

    @Override
    public void swim() {
        System.out.println("Moving: Swimming in the sea");
    }
}

// ======================
// Sealed Class Dog
sealed class Dog extends Mammalia permits ThaiRidgeBack {
    protected boolean fierce;

    public Dog(Color color, Size size, int numberBabies, boolean fierce) {
        super(color, size, numberBabies);
        this.fierce = fierce;
    }

    @Override
    public void sound() { System.out.println("Sound: Wolf wolf"); }

    @Override
    public void eat() { System.out.println("Food: Bones"); }

    public void bark() { System.out.println("Action: Barking loud!"); }
}

non-sealed class ThaiRidgeBack extends Dog {
    private String origin;

    public ThaiRidgeBack(Color color, Size size, int numberBabies, boolean fierce, String origin) {
        super(color, size, numberBabies, fierce);
        this.origin = origin;
    }

    // Override toString เพื่อแสดงข้อมูลเฉพาะ
    @Override
    public String toString() {
        return "ThaiRidgeBack{color=" + color + ", origin='" + origin + "'}";
    }
    
    // Override equals เพื่อเช็คความเท่ากันของ Object (1.6)
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false; // เช็คพ่อแม่ก่อน
        ThaiRidgeBack that = (ThaiRidgeBack) o;
        return Objects.equals(origin, that.origin);
    }
}

final class BullDog extends ThaiRidgeBack {
    public BullDog(Color color, Size size, int numberBabies, boolean fierce, String origin) {
        super(color, size, numberBabies, fierce, origin);
    }
}

// ======================
final class HummingBird extends Aves {
    protected String egg;

    public HummingBird(Color color, Size size, String egg) {
        super(color, size);
        this.egg = egg;
    }

    @Override
    public void sound() { System.out.println("Sound: Chip chip"); }

    @Override
    public void eat() { System.out.println("Food: Worms"); }
}

class AngleFish extends Osteichthyes {
    protected String waterGroup;
    protected String location;

    public AngleFish(Color color, Size size, String waterGroup, String location) {
        super(color, size);
        this.waterGroup = waterGroup;
        this.location = location;
    }

    @Override
    public void sound() { System.out.println("Sound: Pop pop"); }

    @Override
    public void eat() { System.out.println("Food: Small Fish"); }
}

// ======================

public class Main {
    public static void main(String[] args) {
        // 1.4 สร้าง Instance
        ThaiRidgeBack dog1 = new ThaiRidgeBack(Color.BROWN, Size.MEDIUM, 5, true, "Thailand");
        ThaiRidgeBack dog2 = new ThaiRidgeBack(Color.BROWN, Size.MEDIUM, 5, true, "Thailand");
        HummingBird bird = new HummingBird(Color.WHITE, Size.SMALL, "Small egg");
        AngleFish fish = new AngleFish(Color.GREY, Size.SMALL, "Salt Water", "Pacific");
        BullDog bullDog = new BullDog(Color.BROWN, Size.MEDIUM, 4, true, "England");

        System.out.println("=== Behavior Test ===");
        dog1.printInfo(); 
        dog1.run();      
        
        bird.printInfo();
        bird.fly();      

        System.out.println("\n=== 1.3 toString Implementation (Java) ===");
        System.out.println("Dog1: " + dog1.toString());
        System.out.println("Bird: " + bird.toString());

        System.out.println("\n=== 1.6 Equality & Instance Of ===");
        
        System.out.println("dog1 equals dog2? : " + dog1.equals(dog2)); 
        System.out.println("dog1 equals bullDog? : " + dog1.equals(bullDog)); 

        System.out.println("dog1 is instance of Dog? : " + (dog1 instanceof Dog));
        System.out.println("bullDog is instance of ThaiRidgeBack? : " + (bullDog instanceof ThaiRidgeBack));
        
        // ** จุดที่แก้ไข: เพิ่ม (Object) เพื่อแก้ Compile Error **
        System.out.println("bird is instance of RunBehavior? : " + ((Object)bird instanceof RunBehavior)); // จะได้ False
    }
}
