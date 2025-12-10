 public abstract class Employee {
    protected String name;
    protected String id;
    
    public Employee(String name, String id) {
        this.name = name;
        this.id = id;
    }
    
    public void displayInfo() {
        System.out.println("Employee Info:");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }
    
    public abstract double calculateSalary();
}