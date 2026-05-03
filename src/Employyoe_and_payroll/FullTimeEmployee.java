package Employyoe_and_payroll;

public class FullTimeEmployee extends Employee{

    private double monthlySalary;

    public FullTimeEmployee(String name,double monthlySalary,int yearOfJoining){
        super(name,yearOfJoining);
        this.monthlySalary=monthlySalary;
    }


    public void setMonthlySalary(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    public double getAndCalculateSalary(){
        return this.monthlySalary;
    }



}
