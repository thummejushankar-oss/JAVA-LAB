
class book {
    String name;
    String author;
    int price;

    // Default Constructor
    book() {
        name = "AMARAVATI KATHALU";
        author = "Shankar";
        price = 499;
    }

    // Parameterized Constructor
    book(String a, String b, int c) {
        name = a;
        author = b;
        price = c;
    }

    // Constructor Overloading
    book(String a, String b) {
        name = a;
        author = b;
        price = 499;
    }

    // Display Method
    void display() {
        System.out.println("Book Name: " + name);
        System.out.println("Book Author: " + author);
        System.out.println("Book Price: " + price);
    }
}

// Driver Class
class bookTest {
    public static void main(String[] args) {

        // Object using Default Constructor
        book b1 = new book();

        // Object using Parameterized Constructor
        book b2 = new book("The Great Gatsby", "Neil Gaiman", 300);

        // Object using Overloaded Constructor
        book b3 = new book("A Wrinkle in Time", "Madeleine L'Engle", 299);

        System.out.println("Book 1 Details:");
        b1.display();

        System.out.println("\nBook 2 Details:");
        b2.display();

        System.out.println("\nBook 3 Details:");
        b3.display();
    }
}
