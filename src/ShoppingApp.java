public class ShoppingApp {
    public static void main(String[] args) {
        Electronics laptop = new Electronics("E-101", "MacBook Air", 999.99, "Apple", 12);
        Clothing shirt = new Clothing("C-502", "Gucci", 45.00, "Large", "Black");
        Book novel = new Book("B-99", "Intro to algorithms", 14.99, "Thomas", "978-0261102217");

        System.out.println("--- Catalog Items ---");

        laptop.displayProductDetails();
        laptop.getWarrantyDetails();

        System.out.println();

        shirt.displayProductDetails();
        shirt.checkSizeAvailability();

        System.out.println();

        novel.displayProductDetails();
        novel.getAuthorInfo();
    }
}
