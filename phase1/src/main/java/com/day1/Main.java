package com.day1;




import com.day1.model.Employee;
import com.day1.service.EmployeeService;


public class Main {


    public static void main(String[] args) {


        EmployeeService service = new EmployeeService();




        Employee emp1 = new Employee(
                1L,
                "Leo",
                "Backend",
                50000,
                "leo@gmail.com"
        );


        Employee emp2 = new Employee(
                2L,
                "Arun",
                "Frontend",
                45000,
                "arun@gmail.com"
        );


        Employee emp3 = new Employee(
                3L,
                "Praveen",
                "Backend",
                60000,
                "praveen@gmail.com"
        );




        service.addEmployee(emp1);
        service.addEmployee(emp2);
        service.addEmployee(emp3);



        System.out.println("\n---- ALL EMPLOYEES ----");


        service.getAllEmployees()
                .forEach(System.out::println);



        // UPDATE EMPLOYEE

        System.out.println("\n---- UPDATE EMPLOYEE ----");


        boolean updated = service.updateEmployee(
                2L,
                "Arun Kumar",
                "Backend",
                55000,
                "arun.kumar@gmail.com"
        );


        if(updated){

            System.out.println("Employee updated");

        }
        else{

            System.out.println("Employee not found");

        }



        service.getAllEmployees()
                .forEach(System.out::println);





        System.out.println("\n---- SEARCH BY NAME ----");


        service.searchByName("Leo")
                .forEach(System.out::println);



        System.out.println("\n---- SEARCH BY DEPARTMENT ----");


        service.searchByDepartment("Backend")
                .forEach(System.out::println);





        System.out.println("\n---- SEARCH BY SALARY ----");


        service.searchBySalary(50000)
                .forEach(System.out::println);





        System.out.println("\n---- DELETE EMPLOYEE ----");


        boolean deleted = service.deleteEmployee(1L);


        if(deleted){

            System.out.println("Employee deleted");

        }
        else{

            System.out.println("Employee not found");

        }



        System.out.println("\n---- FINAL EMPLOYEE LIST ----");


        service.getAllEmployees()
                .forEach(System.out::println);


    }

}