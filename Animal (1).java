import java.util.Objects;

// ====================== ENUMS ======================
enum Color {
    BLACK, WHITE, GREY, BROWN, DARK_BROWN, BLACK_STRIPES, WHITE_STRIPES
}

enum Size {
    SMALL, MEDIUM, LARGE, HUGE
}

// ====================== INTERFACES (ข้อ 1.1, 1.2) ======================

// 1.1 ปรับ method พื้นฐาน sound, eat ให้อยู่ใน Interface
interface AnimalBehavior {
    void sound();
    void eat();
    
    // Getter เพื่อใช้ใน default method
    Color getColor();
    Size getSize();

    // 1.2 กำหนด printInfo เป็น default method
    default void printInfo() {
        System.out.println("--- Info (Default Method) ---");
        System.out.println("Color: " + getColor());
        System.out.println("Size: " + getSize());
    }
}

// แยก Interface ตามการเคลื่อนที่ (ตาม Method ใน Diagram)
interface RunnableBehavior {
    void run();
}

interface FlyableBehavior {
    void fly(); // ตาม PDF ใช้ fly()
}

interface SwimmableBehavior {
    void swimming(); // ตาม PDF ใช้ swimming()
}

// ====================== PARENT CLASS ======================

[cite_start]// ** Abstract แค่ Animal ตามคำสั่ง ** [cite: 11]
abstract class Animal implements AnimalBehavior {
    protected Color color;
    protected Size size;

    public Animal(Color color, Size size) {
        this.color = color;
        this.size = size;
    }

    // Implement getter เพื่อให้ Interface เรียกใช้ได้
    @Override public Color getColor() { return color; }
    @Override public Size getSize() { return size; }

    // 1.3 Override toString
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " [Color=" + color + ", Size=" + size + "]";
    }

    // 1.6 Override equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Animal other = (Animal) obj;
        return this.color == other.color && this.size == other.size;
    }
}

// ====================== LEVEL 1: MAMMALIA, AVES, OSTEICHTHYES ======================

[cite_start]// Mammalia ไม่เป็น Abstract (ตามคำสั่ง Abstract แค่ Animal) [cite: 7]
class Mammalia extends Animal implements RunnableBehavior {
    protected int numberBabies; [cite_start]// [cite: 8]

    public Mammalia(Color color, Size size, int numberBabies) {
        super(color, size);
        this.numberBabies = numberBabies;
    }

    @Override
    public void sound() { System.out.println("Mammal sound"); } // ต้อง implement เพราะคลาสไม่ abstract
    @Override
    public void eat() { System.out.println("Mammal eats"); }

    @Override
    [cite_start]public void run() { // [cite: 9]
        System.out.println("Action: Running");
    }
}

[cite_start]// Aves ไม่เป็น Abstract [cite: 19]
class Aves extends Animal implements FlyableBehavior {
    public Aves(Color color, Size size) {
        super(color, size);
    }

    @Override
    public void sound() { System.out.println("Bird sound"); }
    @Override
    public void eat() { System.out.println("Bird eats"); }

    @Override
    [cite_start]public void fly() { // [cite: 18]
        System.out.println("Action: Flying");
    }
}

[cite_start]// Osteichthyes ไม่เป็น Abstract [cite: 22]
class Osteichthyes extends Animal implements SwimmableBehavior {
    public Osteichthyes(Color color, Size size) {
        super(color, size);
    }

    @Override
    public void sound() { System.out.println("Fish sound"); }
    @Override
    public void eat() { System.out.println("Fish eats"); }

    @Override
    [cite_start]public void swimming() { // [cite: 25]
        System.out.println("Action: Swimming");
    }
}

// ====================== LEVEL 2: DOG, BIRD, FISH ======================

[cite_start]class Dog extends Mammalia { // [cite: 40]
    protected boolean fierce; [cite_start]// [cite: 42]

    public Dog(Color color, Size size, int numberBabies, boolean fierce) {
        super(color, size, numberBabies);
        this.fierce = fierce;
    }

    [cite_start]// operations ของ Dog [cite: 44, 45]
    public void bark() { System.out.println("Dog Barks!"); }
    public void bite() { System.out.println("Dog Bites!"); }

    @Override
    public void sound() { System.out.println("Wolf wolf"); }
    @Override
    public void eat() { System.out.println("Eating Bones"); }
}

[cite_start]class Bird extends Aves { // [cite: 46]
    protected String egg; [cite_start]// [cite: 49]

    public Bird(Color color, Size size, String egg) {
        super(color, size);
        this.egg = egg;
    }
    
    @Override public void sound() { System.out.println("Chip chip"); }
    @Override public void eat() { System.out.println("Eating Worms"); }
}

[cite_start]class Fish extends Osteichthyes { // [cite: 47]
    protected String waterGroup; [cite_start]// [cite: 51]

    public Fish(Color color, Size size, String waterGroup) {
        super(color, size);
        this.waterGroup = waterGroup;
    }

    @Override public void sound() { System.out.println("Pop pop"); }
    @Override public void eat() { System.out.println("Eating Small Fish"); }
}

// ====================== LEVEL 3: SPECIFIC SPECIES ======================

[cite_start]class ThaiRidgeBack extends Dog { // [cite: 52]
    protected String origin; [cite_start]// [cite: 58]

    public ThaiRidgeBack(Color color, Size size, int numberBabies, boolean fierce, String origin) {
        super(color, size, numberBabies, fierce);
        this.origin = origin;
    }

    @Override
    [cite_start]public String toString() { // [cite: 65]
        return "ThaiRidgeBack [Origin=" + origin + ", Fierce=" + fierce + ", Color=" + color + "]";
    }
    
    // Override Equals ให้เช็คถึง origin (1.6)
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        ThaiRidgeBack other = (ThaiRidgeBack) obj;
        return Objects.equals(this.origin, other.origin);
    }
}

[cite_start]class HummingBird extends Bird { // [cite: 53]
    // ไม่มี attribute เพิ่มเติมใน diagram แต่สืบทอด Bird
    public HummingBird(Color color, Size size, String egg) {
        super(color, size, egg);
    }
}

[cite_start]class AngelFish extends Fish { // [cite: 54]
    protected String location; [cite_start]// [cite: 59]

    public AngelFish(Color color, Size size, String waterGroup, String location) {
        super(color, size, waterGroup);
        this.location = location;
    }

    @Override
    public String toString() {
        return "AngelFish [Location=" + location + ", Water=" + waterGroup + "]";
    }
}

// ====================== MAIN CLASS ======================

public class Main {
    public static void main(String[] args) {
        // 1.4 สร้าง Instance
        ThaiRidgeBack dog1 = new ThaiRidgeBack(Color.BROWN, Size.MEDIUM, 5, true, "Thailand");
        ThaiRidgeBack dog2 = new ThaiRidgeBack(Color.BROWN, Size.MEDIUM, 5, true, "Thailand");
        HummingBird bird = new HummingBird(Color.WHITE, Size.SMALL, "Tiny Egg");
        AngelFish fish = new AngelFish(Color.GREY, Size.SMALL, "Saltwater", "Pacific Ocean");

        System.out.println("=== 1.2 Default Method & Interfaces ===");
        dog1.printInfo();
        dog1.run();      // เรียกผ่าน Interface RunnableBehavior -> Mammalia
        dog1.bark();     // เรียก method ของ Dog
        
        bird.printInfo();
        bird.fly();      // เรียกผ่าน Interface FlyableBehavior -> Aves

        fish.swimming(); // เรียกผ่าน Interface SwimmableBehavior -> Osteichthyes

        System.out.println("\n=== 1.3 toString Output ===");
        System.out.println(dog1.toString());
        System.out.println(bird.toString());
        System.out.println(fish.toString());

        System.out.println("\n=== 1.6 Equality & InstanceOf ===");
        System.out.println("dog1 equals dog2? : " + dog1.equals(dog2)); // true

        // ตรวจสอบ InstanceOf
        System.out.println("dog1 is instance of Animal? : " + (dog1 instanceof Animal));
        System.out.println("bird is instance of FlyableBehavior? : " + (bird instanceof FlyableBehavior));
        System.out.println("fish is instance of Mammalia? : " + (fish instanceof Mammalia)); // false
    }
}
