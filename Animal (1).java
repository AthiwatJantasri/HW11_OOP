// ======================
// ENUM
// ======================

enum Color {
    BLACK, WHITE, GREY, BROWN, DARK_BROWN, BLACK_STRIPES, WHITE_STRIPES
}

enum Size {
    SMALL, MEDIUM, LARGE, HUGE
}

// ======================
// INTERFACES
// ======================

interface Soundable {
    void sound();
}

interface Eatable {
    void eat();
}

interface RunnableAnimal {
    void run();
}

interface Flyable {
    void fly();
}

interface Swimmable {
    void swim();
}

// 1.2 default method
interface Printable {
    default void printInfo() {
        System.out.println(this.toString());
    }
}

// ======================
// ABSTRACT CLASS (เหลือแค่ Animal)
// ======================

abstract class Animal {
    protected Color color;
    protected Size size;

    public Animal(Color color, Size size) {
        this.color = color;
        this.size = size;
    }
}

// ======================
// DOG (SEALED CLASS)
// ======================

sealed class Dog extends Animal
        implements Soundable, Eatable, RunnableAnimal, Printable
        permits ThaiRidgeBack {

    protected int numberBabies;
    protected boolean fierce;

    public Dog(Color color, Size size, int numberBabies, boolean fierce) {
        super(color, size);
        this.numberBabies = numberBabies;
        this.fierce = fierce;
    }

    @Override
    public void sound() {
        System.out.println("Sound: Wolf wolf");
    }

    @Override
    public void eat() {
        System.out.println("Food: Bones");
    }

    @Override
    public void run() {
        System.out.println("Moving: Running on the ground");
    }

    // 1.3 override toString (Java)
    @Override
    public String toString() {
        return "Dog [color=" + color +
                ", size=" + size +
                ", babies=" + numberBabies +
                ", fierce=" + fierce + "]";
    }
}

// ======================
// THAI RIDGEBACK
// ======================

non-sealed class ThaiRidgeBack extends Dog {

    private String origin;

    public ThaiRidgeBack(Color color, Size size, int numberBabies, boolean fierce, String origin) {
        super(color, size, numberBabies, fierce);
        this.origin = origin;
    }

    @Override
    public String toString() {
        return "ThaiRidgeBack [color=" + color +
                ", size=" + size +
                ", babies=" + numberBabies +
                ", fierce=" + fierce +
                ", origin=" + origin + "]";
    }
}

// ======================
// HUMMING BIRD
// ======================

final class HummingBird extends Animal
        implements Soundable, Eatable, Flyable, Printable {

    private String egg;

    public HummingBird(Color color, Size size, String egg) {
        super(color, size);
        this.egg = egg;
    }

    @Override
    public void sound() {
        System.out.println("Sound: Chip chip");
    }

    @Override
    public void eat() {
        System.out.println("Food: Worms");
    }

    @Override
    public void fly() {
        System.out.println("Moving: Flying in the sky");
    }

    @Override
    public String toString() {
        return "HummingBird [color=" + color +
                ", size=" + size +
                ", egg=" + egg + "]";
    }
}

// ======================
// ANGLE FISH
// ======================

class AngleFish extends Animal
        implements Soundable, Eatable, Swimmable, Printable {

    private String waterGroup;

    public AngleFish(Color color, Size size, String waterGroup) {
        super(color, size);
        this.waterGroup = waterGroup;
    }

    @Override
    public void sound() {
        System.out.println("Sound: Pop pop");
    }

    @Override
    public void eat() {
        System.out.println("Food: Small Fish");
    }

    @Override
    public void swim() {
        System.out.println("Moving: Swimming in the sea");
    }

    @Override
    public String toString() {
        return "AngleFish [color=" + color +
                ", size=" + size +
                ", water=" + waterGroup + "]";
    }
}

// ======================
// MAIN CLASS (1.4, 1.6)
// ======================

public class App {
    public static void main(String[] args) {

        // 1.4 Create instances
        ThaiRidgeBack dog1 = new ThaiRidgeBack(
                Color.BROWN, Size.MEDIUM, 5, true, "Thailand"
        );

        ThaiRidgeBack dog2 = new ThaiRidgeBack(
                Color.BROWN, Size.MEDIUM, 5, true, "Thailand"
        );

        HummingBird bird = new HummingBird(
                Color.WHITE, Size.SMALL, "Small Egg"
        );

        AngleFish fish = new AngleFish(
                Color.GREY, Size.SMALL, "Salt Water"
        );

        // ใช้ default method จาก interface
        dog1.printInfo();
        dog1.sound();
        dog1.eat();
        dog1.run();

        System.out.println("----------------");

        bird.printInfo();
        bird.fly();
        bird.sound();

        System.out.println("----------------");

        fish.printInfo();
        fish.swim();
        fish.eat();

        System.out.println("----------------");

        // 1.6 Compare object
        System.out.println("dog1 == dog2 : " + (dog1 == dog2)); // false

        // instanceof
        System.out.println("dog1 instanceof Dog : " + (dog1 instanceof Dog));
        System.out.println("dog1 instanceof Animal : " + (dog1 instanceof Animal));
        System.out.println("dog1 instanceof Printable : " + (dog1 instanceof Printable));
    }
}
