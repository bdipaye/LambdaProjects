public class Employee {
    private String name;
    private double salary;
    private boolean isManager;

    public Employee(String name,double salary,boolean isManager){
        this.name=name;
        this.salary=salary;
        this.isManager=isManager;
    }
    public String getName(){
        return name;
    }
    public double getSalary(){return salary;}
    public boolean isManager(){return isManager;}
    @Override
    public String toString() {
        return name + " (Salary: " + salary + ", Manager: " + isManager + ")";
    }

}
