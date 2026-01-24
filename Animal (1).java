// Enum ประกาศบรรทัดเดียวจบ
enum Color { BLACK, WHITE, GREY, BROWN, DARK_BROWN, BLACK_STRIPES, WHITE_STRIPES }
enum Size { SMALL, MEDIUM, LARGE, HUGE }

// --- 1. Interfaces ---
interface AnimalBehavior {
    void sound();
    void eat();
    Color getColor();
    Size getSize();

    default void printInfo() {
        System.out.println("Info [Color: " + getColor() + ", Size: " + getSize() + "]");
    }
}

interface Runinterface { void run(); }
interface Flyinterface { void fly(); }
interface Swiminterface { void swimming(); }

// --- 2. Abstract Class ---
abstract class Animal implements AnimalBehavior {
    protected Color color;
    protected Size size;

    public Animal(Color color, Size size) {
        this.color = color;
        this.size = size;
    }

    public Color getColor() { return color; }
    public Size getSize() { return size; }

    public String toString() {
        return getClass().getSimpleName() + " (Color=" + color + ", Size=" + size + ")";
    }

    // equals แบบง่ายสุดๆ เช็คแค่สีกับขนาด
    public boolean equals(Object obj) {
        Animal other = (Animal) obj; // แปลงร่าง obj เป็น Animal ก่อน
        return this.color == other.color && this.size == other.size;
    }
}

// --- 3. Class Level 1 ---
class Mammalia extends Animal implements Runinterface {
    protected int numberBabies;
    public Mammalia(Color color, Size size, int numberBabies) {
        super(color, size);
        this.numberBabies = numberBabies;
    }
    public void sound() { System.out.println("Mammal sound"); }
    public void eat() { System.out.println("Mammal eats"); }
    public void run() { System.out.println("Action: Running"); }
}

class Aves extends Animal implements Flyinterface {
    public Aves(Color color, Size size) { super(color, size); }
    public void sound() { System.out.println("Bird sound"); }
    public void eat() { System.out.println("Bird eats"); }
    public void fly() { System.out.println("Action: Flying"); }
}

class Osteichthyes extends Animal implements Swiminterface {
    public Osteichthyes(Color color, Size size) { super(color, size); }
    public void sound() { System.out.println("Fish sound"); }
    public void eat() { System.out.println("Fish eats"); }
    public void swimming() { System.out.println("Action: Swimming"); }
}

// --- 4. Class Level 2 ---
class Dog extends Mammalia {
    protected boolean fierce;
    public Dog(Color color, Size size, int numberBabies, boolean fierce) {
        super(color, size, numberBabies);
        this.fierce = fierce;
    }
    public void bark() { System.out.println("Dog Barks!"); }
    public void bite() { System.out.println("Dog Bites!"); }
    public void sound() { System.out.println("Wolf wolf"); }
    public void eat() { System.out.println("Eating Bones"); }
}

class Bird extends Aves {
    protected String egg;
    public Bird(Color color, Size size, String egg) {
        super(color, size);
        this.egg = egg;
    }
    public void sound() { System.out.println("Chip chip"); }
    public void eat() { System.out.println("Eating Worms"); }
}

class Fish extends Osteichthyes {
    protected String waterGroup;
    public Fish(Color color, Size size, String waterGroup) {
        super(color, size);
        this.waterGroup = waterGroup;
    }
    public void sound() { System.out.println("Pop pop"); }
    public void eat() { System.out.println("Eating Small Fish"); }
}

// --- 5. Class Level 3 (Specie Specific) ---
class ThaiRidgeBack extends Dog {
    protected String origin;

    public ThaiRidgeBack(Color color, Size size, int numberBabies, boolean fierce, String origin) {
        super(color, size, numberBabies, fierce);
        this.origin = origin;
    }

    public String toString() {
        return "ThaiRidgeBack (Origin=" + origin + ", Color=" + color + ")";
    }
    
    // Override equals แบบง่ายที่สุด ตามสั่ง: ไม่ใช้ if ไม่ใช้ super
    public boolean equals(Object obj) {
        // 1. แปลง object ที่รับมาเป็น ThaiRidgeBack
        ThaiRidgeBack other = (ThaiRidgeBack) obj; 
        
        // 2. เปรียบเทียบ origin และ color ตรงๆ จบ
        return this.origin.equals(other.origin) && this.color == other.color;
    }
}

class HummingBird extends Bird {
    public HummingBird(Color color, Size size, String egg) { super(color, size, egg); }
}

class AngelFish extends Fish {
    protected String location;
    public AngelFish(Color color, Size size, String waterGroup, String location) {
        super(color, size, waterGroup);
        this.location = location;
    }
    public String toString() {
        return "AngelFish (Location=" + location + ", Water=" + waterGroup + ")";
    }
}

// --- 6. Main Class ---
public class Main {
    public static void main(String[] args) {
        ThaiRidgeBack dog1 = new ThaiRidgeBack(Color.BROWN, Size.MEDIUM, 5, true, "Thailand");
        ThaiRidgeBack dog2 = new ThaiRidgeBack(Color.BROWN, Size.MEDIUM, 5, true, "Thailand");
        HummingBird bird = new HummingBird(Color.WHITE, Size.SMALL, "Tiny Egg");
        AngelFish fish = new AngelFish(Color.GREY, Size.SMALL, "Saltwater", "Pacific Ocean");

        System.out.println("--- 1.2 Info & Actions ---");
        dog1.printInfo();
        dog1.run();
        dog1.bark();
        bird.fly();
        fish.swimming();

        System.out.println("\n--- 1.3 toString ---");
        System.out.println(dog1);
        System.out.println(bird);
        System.out.println(fish);

        System.out.println("\n--- 1.6 Equality & InstanceOf (Result: true/false) ---");
        
        // เปรียบเทียบความเท่ากัน (Equals)
        System.out.println(dog1.equals(dog2)); // true

        // ตรวจสอบ Type (Instance Of)
        System.out.println(dog1 instanceof Animal);        // true
        System.out.println(bird instanceof Flyinterface);  // true
    }
}

