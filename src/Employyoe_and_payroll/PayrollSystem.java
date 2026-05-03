package Employyoe_and_payroll;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PayrollSystem {

    private ArrayList<Employee> e_list;

    public PayrollSystem(){
        e_list = new ArrayList<>();
    }

    public void addEmplpoyee(Employee newEmployee){
        e_list.add(newEmployee);
    }



    public void removeEmplpoyee(String id_to_remove){
        Employee emp_to_remove = null;
        for(int i=0;i<e_list.size();i++){
            if(e_list.get(i).getId().equals(id_to_remove)){
                emp_to_remove=e_list.get(i);
                break;
            }
        }
        if(emp_to_remove!=null){
            e_list.remove(emp_to_remove);
            System.out.println("Employee: "+emp_to_remove.getName()+" with id: "+emp_to_remove.getId()
                    +" has been removed successfully");
        } else{
            System.out.println("Employee: "+id_to_remove+" does not exist");
        }

    }



    public void searchEmployyeById(String id_to_search){
        boolean found=false;
        for(int i=0;i< e_list.size();i++) {
            if (e_list.get(i).getId().equals(id_to_search)) {
                displayInfo(e_list.get(i));
                found=true;
                break;
            }
        }
        if (found==false){
            System.out.println("No employee with that id exists");
        }
    }




    public void displayEmployee(){
        System.out.println("Displaying employee details below:");
        for(int i=0;i<e_list.size();i++){
            displayInfo(e_list.get(i));
        }
    }








    @Override
    public String toString() {
        return "PayrollSystem{" +
                "e_list=" + e_list +
                '}';
    }

    public void updateSalary(String id_to_update) {
        Employee emp_to_update = null;
        boolean found=false;

        for(int i=0;i<e_list.size();i++){
            if(e_list.get(i).getId().equals(id_to_update)){
                emp_to_update=e_list.get(i);
                found=true;
                break;
            }
        }
        if(found==false){
            System.out.println("No employee with that id exists");
            return;
        }

        Scanner sc = new Scanner(System.in);

        if(emp_to_update instanceof FullTimeEmployee){
            System.out.print("Enter new salary: ");
            double new_salary = sc.nextDouble();
            ((FullTimeEmployee)emp_to_update).setMonthlySalary(new_salary);
        } else if(emp_to_update instanceof PartTimeEmployee){
            System.out.print("Enter new hourly rate: ");
            double hourlyRates = sc.nextDouble();

            System.out.print("Enter new hour to work: ");
            int hour_to_work = sc.nextInt();

            ((PartTimeEmployee)emp_to_update).setHourlyRate(hourlyRates);
            ((PartTimeEmployee)emp_to_update).setHours(hour_to_work);
        }
    }

    public double calculateTotalPayroll() {
        double totalSalary=0;
        for(int i=0;i<e_list.size();i++){
            totalSalary=totalSalary+e_list.get(i).getAndCalculateSalary();
        }
        return totalSalary;
    }

    public void searchEmployyeByName(String name_to_search) {
        boolean found=false;
        for(int i=0;i< e_list.size();i++){
            if(e_list.get(i).getName().equals(name_to_search)){
                displayInfo(e_list.get(i));
                found=true;
                break;
            }
        }
        if(!found)
            System.out.println("No employee with that name exists");
    }


    void displayInfo(Employee emp_to_display){
        System.out.println("Name of the employee: " + emp_to_display.getName());
        System.out.println("Id of the employee: " + emp_to_display.getId());
        System.out.println("Salary of the employee: " + emp_to_display.getAndCalculateSalary());
        System.out.println("Year of joining of the employee: " + emp_to_display.getYearOfJoining());
    }


}
