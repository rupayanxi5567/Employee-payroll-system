package Employyoe_and_payroll;

public abstract class Employee {
    private String name;
    private String id;
    private int yearOfJoining;

    public Employee(String name,int yearOfJoining) {
        this.name = name;
        this.yearOfJoining = yearOfJoining;
        this.id = autoGenerateId();
    }

    public int getYearOfJoining() {
        return yearOfJoining;
    }

    public void setYearOfJoining(int yearOfJoining) {
        this.yearOfJoining = yearOfJoining;
    }

    public void setName(String name){
        this.name=name;
    }

    public String getName(){
        return this.name;
    }

    public String getId() {
        return id;
    }

    private static int conut=1;


    private String autoGenerateId(){
        return String.format("EMP%03d",conut++);
    }

    public abstract double getAndCalculateSalary();






















    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", id='" + id + '\'' +
                '}';
    }
}
