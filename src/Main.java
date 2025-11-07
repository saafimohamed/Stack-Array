// StackTester.java
public class Main {
    public static void main(String[] args) {
        TEster stack = new TEster(3);

        System.out.println("\n--- Pushing elements ---");
        stack.push("Apple");
        stack.push("Banana");
        stack.push("Cherry");
        stack.push("Date");  // triggers automatic expansion

        System.out.println("\n--- Display Stack ---");
        stack.display();

        System.out.println("\nTop element (peek): " + stack.peek());
        System.out.println("Current size: " + stack.size());

        System.out.println("\n--- Popping elements ---");
        stack.pop();
        stack.pop();

        System.out.println("\n--- Display Stack ---");
        stack.display();

        System.out.println("\nIs stack empty? " + stack.isEmpty());
    }
}
