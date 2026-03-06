class Employee {
    protected String name;
    protected String employeeID;
    protected double salary;

    public Employee(String name, String employeeID, double salary) {
        this.name = name;
        this.employeeID = employeeID;
        this.salary = salary;
    }

    public void displayInfo() {
        System.out.println("--- Employee Record ---");
        System.out.println("ID: " + employeeID + " | Name: " + name + " | Salary: $" + salary);
    }
}
