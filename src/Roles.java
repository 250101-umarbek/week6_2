class Librarian extends Person {
    public Librarian(String name, String id, int age) {
        super(name, id, age);
    }

    public void addBook(String bookName) {
        System.out.println("Librarian " + name + " is adding: " + bookName);
    }

    public void removeBook(String bookName) {
        System.out.println("Librarian " + name + " is removing: " + bookName);
    }

    public void issueBook(String bookName, String memberId) {
        System.out.println("Librarian " + name + " issued " + bookName + " to Member " + memberId);
    }
}

class Member extends Person {
    public Member(String name, String id, int age) {
        super(name, id, age);
    }

    public void borrowBook(String bookName) {
        System.out.println("Member " + name + " is borrowing: " + bookName);
    }

    public void returnBook(String bookName) {
        System.out.println("Member " + name + " is returning: " + bookName);
    }

    public void viewBorrowedBooks() {
        System.out.println("Member " + name + " is viewing their borrowed history.");
    }
}

class Guest extends Person {
    public Guest(String name, String id, int age) {
        super(name, id, age);
    }

    public void viewCatalog() {
        System.out.println("Guest " + name + " is browsing the public catalog.");
    }
}
