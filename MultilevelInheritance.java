 

// Parent class
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Child class (inherits from Animal)
class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}

// Grandchild class (inherits from Dog)
class Puppy extends Dog {
    void weep() {
        System.out.println("The puppy weeps.");
    }
}

// Main class
public class MultilevelInheritance {
    public static void main(String[] args) {
        // Create object of Puppy
        Puppy p = new Puppy();

        // Access Animal class method
        p.eat();

        // Access Dog class method
        p.bark();

        // Access Puppy class method
        p.weep();
    }
}
