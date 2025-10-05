package co;


import java.util.HashSet;
import java.util.Scanner;

public class EmployeeService {
    HashSet<Employee> empset = new HashSet<Employee>();

    Employee emp1 = new Employee(101, "Shital", 24, "IT", "Developer", 25000);
    Employee emp2 = new Employee(102, "Meena", 26, "co", "Tester", 57000);
    Employee emp3 = new Employee(103, "Bop", 20, "Admin", "Devops Eng", 5000);
    Employee emp4 = new Employee(104, "Max", 27, "CO", "System Eng", 70000);

    Scanner sc = new Scanner(System.in);
    boolean found = false;
    int id;
    String name;
    int age;
    String department;
    String designation;
    double sal;

    public EmployeeService() {
        empset.add(emp1);
        empset.add(emp2);
        empset.add(emp3);
        empset.add(emp4);
    }

    // view all employees
    public void viewAllEmps() {
        for (Employee emp : empset) {
            System.out.println(emp);
        }
    }

    //view emp based on there id
    public void viewEmp() {
        System.out.println("Enter id: ");
        id = sc.nextInt();
        for (Employee emp : empset) {
            if (emp.getId() == id) {
                System.out.println(emp);
                found = true;
            }
        }
        if (!found) {
            System.out.println("employee with this id is not present");
        }
    }

    //update the employee
    public void updateEmployee() {
        System.out.println("Enter id: ");
        id = sc.nextInt();

        for (Employee emp : empset) {
            if (emp.getId() == id) {
                System.out.println("Enter name: ");
                name = sc.next();
                System.out.println("Enter new Salary: ");
                sal = sc.nextDouble();
                emp.setName(name);
                emp.setSalary(sal);
                System.out.println("Update Details of employee are: ");
                found = true;
            }
        }
        if (!found){
            System.out.println("Employee is not present");
        }
        else{
            System.out.println(" Employee details updated successfully!!");
        }
    }
    //delete emp
    public void deleteEmployee(){
        System.out.println("Enter id: ");
        id= sc.nextInt();
        boolean found=false;
    Employee empdelete=null;
        for (Employee emp:empset){
            if (emp.getId()==id){
                empdelete=emp;
                found=true;
            }
        }
        if (!found){
            System.out.println(" Employee is not present");
        }
        else {
            empset.remove(empdelete);
            System.out.println("Employee deleted succesfully");
        }
    }
    ///add employee
    public void addEmp(){
        System.out.println("Enter id");
        id= sc.nextInt();
        System.out.println("Enter name");
        name= sc.next();
        System.out.println("Enter age");
        age= sc.nextInt();
        System.out.println("enter designation");
        designation= sc.next();
        System.out.println("enter department");
        department= sc.next();
        System.out.println("enter sal");
        sc.nextDouble();

        Employee emp=new Employee(id, name, age, designation, department, sal);

        empset.add(emp);
        System.out.println(emp);
        System.out.println("Employee added succesfully");
    }
}








