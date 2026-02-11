package db;

import model.entities.Employee;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDb {
    private final List <Employee> employeeList;
    public EmployeeDb(){
        employeeList = new ArrayList<>(){{
            add(new Employee(
                    "Thoun Chamroeun",2000.00, LocalDate.now()
            ));
            add(new Employee(
                    "Sovannreach",3000.00, LocalDate.now().minusDays(7)
            ));
            add(new Employee(
                    "Sambsth Ousa",5000.00, LocalDate.now().minusMonths(2)
            ));
            add(new Employee(
                    "Vath",5000.00, LocalDate.now()
            ));
            add(new Employee(
                    "Philip",4500.00, LocalDate.now().minusDays(7)
            ));
            add(new Employee(
                    "Lyheng",1400.00, LocalDate.now().minusMonths(2)
            ));
            add(new Employee(
                    "Ratanak",200.00, LocalDate.now().minusDays(7)
            ));
            add(new Employee(
                    "Kimhour",1400.00, LocalDate.now().minusMonths(2)
            ));
        }};
    }



    public List<Employee> getEmployeeList(){
        return employeeList;
    }
}
