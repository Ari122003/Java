package OOPS;

// PARENT CLASS / SUPERCLASS
class Employee {

    String id;
    String company;

    Employee(String id, String company) {

        this.id = id;
        this.company = company;
    }

    // A method defined in the superclass.
    void displayCompany() {
        System.out.println("Parent Company: " + company);
    }
}

// CHILD CLASS / SUBCLASS
// JavaDeveloper inherits the properties and methods of Employee.
class JavaDeveloper extends Employee {

    String name;
    String language;

    JavaDeveloper(String id, String company, String name, String language) {

        // SUPER KEYWORD (1): CALLING SUPERCLASS CONSTRUCTOR
        // 'super()' calls the constructor of the immediate parent class.
        // It must be the FIRST statement inside a constructor.
        // It is used to initialize the inherited instance variables.
        super(id, company);

        this.name = name;
        this.language = language;
    }

    void displayDetails() {

        // SUPER KEYWORD (2): ACCESSING SUPERCLASS VARIABLES
        // 'super.company' explicitly accesses the company variable
        // inherited from the Employee superclass.
        System.out.println("Company: " + super.company);

        // Accessing inherited variables directly is also possible
        // when they are accessible (not private).
        System.out.println("ID: " + id);

        System.out.println("Name: " + name);
        System.out.println("Language: " + language);

        // SUPER KEYWORD (3): CALLING SUPERCLASS METHODS
        // 'super.displayCompany()' calls the method defined in
        // the immediate parent class (Employee).
        super.displayCompany();
    }
}

public class Super_KeyWord {

    public static void main(String[] args) {

        // Creating an object of the child class.
        JavaDeveloper developer = new JavaDeveloper(
                "123",
                "TechCorp",
                "Alice",
                "Java");

        developer.displayDetails();
    }
}