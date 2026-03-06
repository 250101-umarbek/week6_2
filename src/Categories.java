class Electronics extends Product {
    private String brand;
    private int warrantyMonths;

    public Electronics(String productID, String name, double price, String brand, int warrantyMonths) {
        super(productID, name, price);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    public void getWarrantyDetails() {
        System.out.println("Warranty: " + warrantyMonths + " months by " + brand);
    }
}

class Clothing extends Product {
    private String size;
    private String color;

    public Clothing(String productID, String name, double price, String size, String color) {
        super(productID, name, price);
        this.size = size;
        this.color = color;
    }

    public void checkSizeAvailability() {
        System.out.println("Checking availability for Size: " + size + ", Color: " + color + "...");
    }
}

class Book extends Product {
    private String author;
    private String isbn;

    public Book(String productID, String name, double price, String author, String isbn) {
        super(productID, name, price);
        this.author = author;
        this.isbn = isbn;
    }

    public void getAuthorInfo() {
        System.out.println("Author: " + author + " | ISBN: " + isbn);
    }
}
