package Employyoe_and_payroll;

import java.util.Scanner;

public class Runner {
    public static void main(String[] args) {
        String name;
        double salary,hourlyRate;
        int yearOfJoining,hoursToWork;
        Scanner sc = new Scanner(System.in);

        PayrollSystem prs = new PayrollSystem();

        //*************craeting object for a full time employee************
        System.out.print("Enter employee name: ");
        name=sc.nextLine();

        System.out.print("Enter employee salary: ");
        salary=sc.nextDouble();

        System.out.print("Enter year of joining: ");
        yearOfJoining=sc.nextInt();

        FullTimeEmployee Anushka = new FullTimeEmployee(name,salary,yearOfJoining);
        prs.addEmplpoyee(Anushka);


        System.out.println("Employee id of Anushka: "+Anushka.getId());;

        prs.updateSalary(Anushka.getId());

        System.out.println("Total payroll=" + prs.calculateTotalPayroll());

        System.out.print("Enter employee's name to search: ");
        name=sc.nextLine();
        prs.searchEmployyeByName(name);

        System.out.println("\n--- Display All Employees ---");
        prs.displayEmployee();

        // 🔹 Search by ID
        System.out.println("\n--- Search by ID ---");
        prs.searchEmployyeById(Anushka.getId());

        // 🔹 Search by Name
        System.out.println("\n--- Search by Name ---");
        prs.searchEmployyeByName("Anushka");

        // 🔹 Update Salary (manual input লাগবে)
        System.out.println("\n--- Update Salary ---");
        prs.updateSalary(Anushka.getId());

        // 🔹 Display after update
        System.out.println("\n--- After Salary Update ---");
        prs.displayEmployee();

        // 🔹 Total Payroll
        System.out.println("\n--- Total Payroll ---");
        System.out.println("Total Salary = " + prs.calculateTotalPayroll());

        // 🔹 Remove employee
        System.out.println("\n--- Remove Employee ---");
        prs.removeEmplpoyee(Anushka.getId());

        // 🔹 Final list
        System.out.println("\n--- Final Employee List ---");
        prs.displayEmployee();









        //*************craeting object for a part time employee************

//        System.out.print("Enter employee name: ");
//        name=sc.nextLine();
//
//        System.out.print("Enter temporary employee id: ");
//        temp_id=sc.nextLine();
//
//        System.out.print("Enter total hours to work: ");
//        hoursToWork=sc.nextInt();
//
//        System.out.print("Enter hourly rate: ");
//        hourlyRate=sc.nextDouble();
//
//        System.out.print("Enter year of joining: ");
//        yearOfJoining=sc.nextInt();
//
//        PartTimeEmployee Rupayan = new PartTimeEmployee(name,temp_id,hoursToWork,hourlyRate,yearOfJoining);
//        Rupayan.setPermanentId();
//        prs.addEmplpoyee(Rupayan);


    }



}
