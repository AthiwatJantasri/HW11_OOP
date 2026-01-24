using System;

// Enum
enum Color { BLACK, WHITE, GREY, BROWN, DARK_BROWN, BLACK_STRIPES, WHITE_STRIPES }
enum Size { SMALL, MEDIUM, LARGE, HUGE }

// ---------- Interfaces ----------
interface IAnimalBehavior
{
    void Sound();
    void Eat();
    Color GetColor();
    Size GetSize();

    void PrintInfo()
        => Console.WriteLine($"Info [Color: {GetColor()}, Size: {GetSize()}]");
}

interface IRun { void Run(); }
interface IFly { void Fly(); }
interface ISwim { void Swimming(); }

// ---------- Abstract Class ----------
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
        => $"{GetType().Name} (Color={color}, Size={size})";

    public override bool Equals(object? obj)
        => obj is Animal a && color == a.color && size == a.size;

    public override int GetHashCode()
        => HashCode.Combine(color, size);

    public abstract void Sound();
    public abstract void Eat();
}

// ---------- Class Level 1 ----------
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

// ---------- Class Level 2 ----------
class Dog : Mammalia
{
    protected bool fierce;

    public Dog(Color color, Size size, int numberBabies, bool fierce)
        : base(color, size, numberBabies)
    {
        this.fierce = fierce;
    }

    public override void Sound() => Console.WriteLine("Wolf wolf");
    public override void Eat() => Console.WriteLine("Eating Bones");

    public void Bark() => Console.WriteLine("Dog Barks!");
    public void Bite() => Console.WriteLine("Dog Bites!");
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

// ---------- Class Level 3 ----------
class ThaiRidgeBack : Dog
{
    string origin;

    public ThaiRidgeBack(Color color, Size size, int numberBabies, bool fierce, string origin)
        : base(color, size, numberBabies, fierce)
    {
        this.origin = origin;
    }

    public override string ToString()
        => $"ThaiRidgeBack (Origin={origin}, Color={color})";

    public override bool Equals(object? obj)
        => obj is ThaiRidgeBack t && origin == t.origin && color == t.color;

    public override int GetHashCode()
        => HashCode.Combine(origin, color);
}

class HummingBird : Bird
{
    public HummingBird(Color color, Size size, string egg)
        : base(color, size, egg) { }
}

class AngelFish : Fish
{
    string location;

    public AngelFish(Color color, Size size, string waterGroup, string location)
        : base(color, size, waterGroup)
    {
        this.location = location;
    }

    public override string ToString()
        => $"AngelFish (Location={location}, Water={waterGroup})";
}

// ---------- Main ----------
class Program
{
    static void Main()
    {
        ThaiRidgeBack dog1 = new(Color.BROWN, Size.MEDIUM, 5, true, "Thailand");
        ThaiRidgeBack dog2 = new(Color.BROWN, Size.MEDIUM, 5, true, "Thailand");

        ((IAnimalBehavior)dog1).PrintInfo(); // ✔ ถูกต้องตาม C#
        dog1.Run();
        dog1.Bark();

        Console.WriteLine(dog1);
        Console.WriteLine(dog1.Equals(dog2));
        Console.WriteLine(dog1 is Animal);
    }
}
