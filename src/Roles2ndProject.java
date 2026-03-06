class Manager extends Employee {
    public Manager(String name, String employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void assignTask(String task, String developerName) {
        System.out.println("Manager " + name + " assigned '" + task + "' to " + developerName);
    }

    public void approveLeave() {
        System.out.println("Manager " + name + " approved a leave request.");
    }
}

class Developer extends Employee {
    public Developer(String name, String employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void writeCode() {
        System.out.println("Developer " + name + " is turning coffee into code...");
    }

    public void fixBug(String bugName) {
        System.out.println("Developer " + name + " just squashed the bug: " + bugName);
    }
}

class Intern extends Employee {
    public Intern(String name, String employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void attendTraining() {
        System.out.println("Intern " + name + " is attending the 'OOP' workshop.");
    }

    public void submitReport() {
        System.out.println("Intern " + name + " submitted their weekly progress report.");
    }
}
