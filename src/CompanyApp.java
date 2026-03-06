public class CompanyApp {
    public static void main(String[] args) {
        Manager boss = new Manager("Umarbek", "MGR-001", 95000);
        Developer dev = new Developer("Aziz", "DEV-404", 2800);
        Intern trainee = new Intern("Laziz", "INT-999", 300);

        boss.displayInfo();
        dev.displayInfo();
        trainee.displayInfo();

        System.out.println("\n--- Daily Operations ---");

        boss.assignTask("Making Java problems", dev.name);
        dev.writeCode();
        dev.fixBug("IntelliJ IDEA is not working");

        trainee.attendTraining();
        trainee.submitReport();
    }
}
