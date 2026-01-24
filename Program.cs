using System;

// Enum
enum Color { BLACK, WHITE, GREY, BROWN, DARK_BROWN, BLACK_STRIPES, WHITE_STRIPES }
enum Size { SMALL, MEDIUM, LARGE, HUGE }

// --- 1. Interfaces ---
interface IAnimalBehavior
{
    void Sound();
    void Eat();
    Color GetColor();
    Size GetSize();

    // default method (C# 8+)
    void PrintInfo()
    {
        Console.WriteLine($"Info [Color: {GetColor()}, Size: {GetSize()}]");
    }
}

interface IRun { void Run(); }
interface IFly { void Fly(); }
interface ISwim { void Swimming(); }

// --- 2. Abstract Class ---
abstract class Animal : IAnimalBehavior
{
    protected Color color;
    protected Size size;

    protected Animal(Color color, Size size)
    {
        this.color = color;
        this.size = size;
    }

    public Color GetColor() => color;
    public Size GetSize() => size;

    public override string ToString()
    {
        return $"{GetType().Name} (Color={color}, Size={size})";
    }

    // equals แบบง่าย เช็คแค่ color + size
    public override bool Equals(object obj)
    {
        Animal other = (Animal)obj;
        return color == other.color && size == other.size;
    }

    public override int GetHashCode()
    {
        return HashCode.Combine(color, size);
    }

    public abstract void Sound();
    public abstract void Eat();
}

// --- 3. Class Level 1 ---
class Mammalia : Animal, IRun
{
    protected int numberBabies;

    public Mammalia(Color color, Size size, int numberBabies)
        : base(color, size)
    {
        this.numberBabies = numberBabies;
    }

    public override void Sound() => Console.WriteLine("Mammal sound");
    public override void Eat() => Console.WriteLine("Mammal eats");
    public void Run() => Console.WriteLine("Action: Running");
}

class Aves : Animal, IFly
{
    public Aves(Color color, Size size) : base(color, size) { }

    public override void Sound() => Console.WriteLine("Bird sound");
    public override void Eat() => Console.WriteLine("Bird eats");
    public void Fly() => Console.WriteLine("Action: Flying");
}

class Osteichthyes : Animal, ISwim
{
    public Osteichthyes(Color color, Size size) : base(color, size) { }

    public override void Sound() => Console.WriteLine("Fish sound");
    public override void Eat() => Console.WriteLine("Fish eats");
    public void Swimming() => Console.WriteLine("Action: Swimming");
}

// --- 4. Class Level 2 ---
class Dog : Mammalia
{
    protected bool fierce;

    public Dog(Color color, Size size, int numberBabies, bool fierce)
        : base(color, size, numberBabies)
    {
        this.fierce = fierce;
    }

    public void Bark() => Console.WriteLine("Dog Barks!");
    public void Bite() => Console.WriteLine("Dog Bites!");

    public override void Sound() => Console.WriteLine("Wolf wolf");
    public override void Eat() => Console.WriteLine("Eating Bones");
}

class Bird : Aves
{
    protected string egg;

    public Bird(Color color, Size size, string egg)
        : base(color, size)
    {
        this.egg = egg;
    }

    public override void Sound() => Console.WriteLine("Chip chip");
    public override void Eat() => Console.WriteLine("Eating Worms");
}

class Fish : Osteichthyes
{
    protected string waterGroup;

    public Fish(Color color, Size size, string waterGroup)
        : base(color, size)
    {
        this.waterGroup = waterGroup;
    }

    public override void Sound() => Console.WriteLine("Pop pop");
    public override void Eat() => Console.WriteLine("Eating Small Fish");
}

// --- 5. Class Level 3 ---
class ThaiRidgeBack : Dog
{
    protected string origin;

    public ThaiRidgeBack(Color color, Size size, int numberBabies, bool fierce, string origin)
        : base(color, size, numberBabies, fierce)
    {
        this.origin = origin;
    }

    public override string ToString()
    {
        return $"ThaiRidgeBack (Origin={origin}, Color={color})";
    }

    // Override Equals แบบง่าย (ไม่ใช้ if ไม่เรียก base)
    public override bool Equals(object obj)
    {
        ThaiRidgeBack other = (ThaiRidgeBack)obj;
        return origin.Equals(other.origin) && color == other.color;
    }

    public override int GetHashCode()
    {
        return HashCode.Combine(origin, color);
    }
}

class HummingBird : Bird
{
    public HummingBird(Color color, Size size, string egg)
        : base(color, size, egg) { }
}

class AngelFish : Fish
{
    protected string location;

    public AngelFish(Color color, Size size, string waterGroup, string location)
        : base(color, size, waterGroup)
    {
        this.location = location;
    }

    public override string ToString()
    {
        return $"AngelFish (Location={location}, Water={waterGroup})";
    }
}

// --- 6. Main ---
class Program
{
    static void Main()
    {
        ThaiRidgeBack dog1 = new ThaiRidgeBack(Color.BROWN, Size.MEDIUM, 5, true, "Thailand");
        ThaiRidgeBack dog2 = new ThaiRidgeBack(Color.BROWN, Size.MEDIUM, 5, true, "Thailand");
        HummingBird bird = new HummingBird(Color.WHITE, Size.SMALL, "Tiny Egg");
        AngelFish fish = new AngelFish(Color.GREY, Size.SMALL, "Saltwater", "Pacific Ocean");

        Console.WriteLine("--- 1.2 Info & Actions ---");
        dog1.PrintInfo();
        dog1.Run();
        dog1.Bark();
        bird.Fly();
        fish.Swimming();

        Console.WriteLine("\n--- 1.3 ToString ---");
        Console.WriteLine(dog1);
        Console.WriteLine(bird);
        Console.WriteLine(fish);

        Console.WriteLine("\n--- 1.6 Equality & is ---");
        Console.WriteLine(dog1.Equals(dog2));     // true
        Console.WriteLine(dog1 is Animal);        // true
        Console.WriteLine(bird is IFly);          // true
    }
}
