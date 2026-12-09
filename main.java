// Parent Class
class Person {
    int id;
    String name;

    // Parent Constructor
    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name);
    }
}

// Child Class inheriting from Person
class Employee extends Person {
    String role;

    // Child Constructor
    Employee(int id, String name, String role) {
        // super() passes id and name to the Person constructor
        super(id, name); 
        this.role = role;
    }

    void displayRole() {
        System.out.println("Role: " + role);
    }
}

// Main Class to run the program
public class main {
    public static void main(String[] args) {
        Employee emp = new Employee(101, "Aarav", "Software Developer");
        emp.displayInfo(); // Inherited method
        emp.displayRole(); // Child class method
    }
}
