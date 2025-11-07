
    // StringStack.java
    public class TEster {
        private String[] stackArray;
        private int top;
        private int capacity;

        // Constructor to initialize stack
        public TEster(int size) {
            stackArray = new String[size];
            capacity = size;
            top = -1;
        }

        // Push method - add element to the top
        public void push(String value) {
            if (top == capacity - 1) {
                expandCapacity();
            }
            stackArray[++top] = value;
            System.out.println(value + " pushed into the stack.");
        }

        // Pop method - remove and return top element
        public String pop() {
            if (isEmpty()) {
                System.out.println("Stack Underflow! Cannot pop.");
                return null;
            }
            String value = stackArray[top--];
            System.out.println(value + " popped from the stack.");
            return value;
        }

        // Peek method - return top element without removing
        public String peek() {
            if (isEmpty()) {
                System.out.println("Stack is empty!");
                return null;
            }
            return stackArray[top];
        }

        // Check if the stack is empty
        public boolean isEmpty() {
            return top == -1;
        }

        // Return number of elements in stack
        public int size() {
            return top + 1;
        }

        // Display all elements in stack
        public void display() {
            if (isEmpty()) {
                System.out.println("Stack is empty!");
                return;
            }
            System.out.println("Stack elements:");
            for (int i = top; i >= 0; i--) {
                System.out.println(stackArray[i]);
            }
        }

        // Automatically expand capacity when full
        private void expandCapacity() {
            int newCapacity = capacity * 2;
            String[] newArray = new String[newCapacity];
            for (int i = 0; i < capacity; i++) {
                newArray[i] = stackArray[i];
            }
            stackArray = newArray;
            capacity = newCapacity;
            System.out.println("Stack capacity doubled to " + newCapacity);
        }
    }


