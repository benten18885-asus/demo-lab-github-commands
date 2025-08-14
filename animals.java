// Base class (Parent class)
class Animal {
    // Field
    private String name;
    
    // Constructor
    public Animal(String name) {
        this.name = name;
    }
    
    // Method
    public void eat() {
        System.out.println(name + " is eating.");
    }
    
    // Method
    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
    
    // Getter
    public String getName() {
        return name;
    }
}

// Derived class (Child class) inheriting from Animal
class Dog extends Animal {
    // Additional field specific to Dog
    private String breed;
    
    // Constructor
    public Dog(String name, String breed) {
        super(name); // Call to parent class constructor
        this.breed = breed;
    }
    
    // Additional method specific to Dog
    public void bark() {
        System.out.println(getName() + " (a " + breed + ") is barking: Woof! Woof!");
    }
    
    // Overriding parent class method
    @Override
    public void eat() {
        System.out.println(getName() + " the dog is eating dog food.");
    }
}

// Another derived class inheriting from Animal
class Cat extends Animal {
    // Constructor
    public Cat(String name) {
        super(name);
    }
    
    // Additional method specific to Cat
    public void meow() {
        System.out.println(getName() + " is meowing: Meow! Meow!");
    }
    
    // Overriding parent class method
    @Override
    public void sleep() {
        System.out.println(getName() + " the cat is sleeping curled up.");
    }
}

// Main class to test the inheritance
public class InheritanceDemo {
    public static void main(String[] args) {
        // Create a Dog object
        Dog myDog = new Dog("Buddy", "Golden Retriever");
        
        // Create a Cat object
        Cat myCat = new Cat("Whiskers");
        
        // Using inherited methods
        myDog.eat();
        myDog.sleep();
        
        // Using Dog-specific method
        myDog.bark();
        
        System.out.println(); // Blank line for separation
        
        // Using inherited methods
        myCat.eat();
        myCat.sleep();
        
        // Using Cat-specific method
        myCat.meow();
        
        System.out.println("\nDemonstrating polymorphism:");
        Animal animal1 = new Dog("Max", "Labrador");
        Animal animal2 = new Cat("Mittens");
        
        // Polymorphic method calls
        animal1.eat();  // Calls Dog's eat()
        animal2.eat();  // Calls Animal's eat() (not overridden in Cat)
        
        animal1.sleep(); // Calls Animal's sleep() (not overridden in Dog)
        animal2.sleep(); // Calls Cat's sleep()
    }
}