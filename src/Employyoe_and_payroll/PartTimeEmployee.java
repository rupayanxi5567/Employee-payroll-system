package Employyoe_and_payroll;

public class PartTimeEmployee extends Employee {

    private int hours;
    private double hourlyRate;

    public PartTimeEmployee(String name,int hours,double hourlyRate,int yearOfJoining){
        super(name,yearOfJoining);
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }

    public double getAndCalculateSalary(){
        return getHours()*getHourlyRate();
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }



    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }
}
