public class NestedClass {

    // Private inner class
    private class InnerPrivate {
        private void showMessage() {
            System.out.println("This is a message from the private inner class.");
        }
    }

    // Static nested class
    public static class StaticNested {
        public void display() {
            System.out.println("This is a message from the static nested class.");
        }
    }

    // Method demonstrating anonymous class
    public void demonstrateAnonymousClass() {
        Greeting greeting = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello from the anonymous class!");
            }
        };
        greeting.sayHello();
    }

    // Interface for anonymous class
    interface Greeting {
        void sayHello();
    }

    // Main method
    public static void main(String[] args) {
        NestedClass outer = new NestedClass();

        // Access private inner class through outer class method
        InnerPrivate inner = outer.new InnerPrivate();
        inner.showMessage();

        // Access static nested class
        StaticNested staticNested = new StaticNested();
        staticNested.display();

        // Demonstrate anonymous class
        outer.demonstrateAnonymousClass();
    }
}
