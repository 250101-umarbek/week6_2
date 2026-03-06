public class LibrarySystem {
    public static void main(String[] args) {
        Librarian admin = new Librarian("Feruza", "L001", 35);

        Member student = new Member("Abbos", "M021", 12);

        Guest visitor = new Guest("Anonymous", "G-00", 0);

        System.out.println("--- Library Roles ---");

        admin.displayInfo();
        admin.addBook("Bygone days");

        System.out.println();

        student.displayInfo();
        student.borrowBook("Bygone days");

        System.out.println();

        visitor.displayInfo();
        visitor.viewCatalog();
    }
}
