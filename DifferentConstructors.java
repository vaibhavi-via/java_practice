 class  Complex {
    int real;
    int imag;

    // Default Constructor
    Complex() {
        real = 0;
        imag = 0;
        System.out.println("Default constructor called");
    }

    // Parameterized Constructor
    Complex(int r, int i) {
        real = r;
        imag = i;
        System.out.println("Parameterized constructor called");
    }

    // Copy Constructor
    Complex(Complex c) {
        real = c.real;
        imag = c.imag;
        System.out.println("Copy constructor called");
    }

    // Method to add two complex numbers
    Complex add(Complex c) {
        Complex result = new Complex(); // uses default constructor
        result.real = this.real + c.real;
        result.imag = this.imag + c.imag;
        return result;
    }

    // Method to display complex number
    void display() {
        System.out.println(real + " + " + imag + "i");
    }
}

public class  DifferentConstructors  {
    public static void main(String[] args) {
        // Using parameterized constructor
        Complex c1 = new Complex(2, 3);   // 2 + 3i
        Complex c2 = new Complex(4, 5);   // 4 + 5i

        // Using copy constructor

        Complex c3 = new Complex(c1);

        // Addition
        Complex sum = c1.add(c2);

        // Display results
        System.out.print("First Complex Number: ");
        c1.display();

        System.out.print("Second Complex Number: ");
        c2.display();

        System.out.print("Copy of First Complex Number: ");
        c3.display();

        System.out.print("Sum of Complex Numbers: ");
        sum.display();
    }
}