import java.util.Vector;

public class VectorEx{
    public static void main(String [] args)
    {
        Vector<String> fruits = new Vector<>();
        fruits.add("cherry");
        fruits.add("banana");
        fruits.add("apple");
            System.out.println("Fruits in Vector =" +  fruits);

            // Step 3: Insert element at specific index
        fruits.add(1, "Mango");
        System.out.println("After inserting Mango at index 1: " + fruits);

        // Step 4: Get element at index
        System.out.println("Element at index 2: " + fruits.get(2));

        // Step 5: Update element at index
        fruits.set(2, "Orange");
        System.out.println("After updating index 2 to Orange: " + fruits);
        
        // Step 6: Remove element at index
        fruits.remove(3);
        System.out.println("After removing element at index 3: " + fruits);

        // Step 7: Check size
        System.out.println("Size of Vector: " + fruits.size());

        // Step 8: Check if contains element
        System.out.println("Does Vector contain 'Apple'? " + fruits.contains("Apple"));

        // Step 9: Check if empty
        System.out.println("Is Vector empty? " + fruits.isEmpty());

        // Step 10: Clear all elements
        fruits.clear();
        System.out.println("After clearing Vector: " + fruits);

    }
}