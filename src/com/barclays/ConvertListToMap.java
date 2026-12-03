package src.com.barclays;

import src.com.java8.Employee;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ConvertListToMap {
   public static void main(String[] args){
       System.out.println("HI");
       List<Employee>  employeeList = new ArrayList<>();
       employeeList.add(new Employee("srinivas"));
       Map<String, Employee> employeeMap =
               employeeList.stream()
                       .collect(Collectors.toMap(
                               Employee::getName,
                               employee -> employee
                       ));

       employeeMap.forEach((name, employee) ->
               System.out.println(name + " : " + employee)
       );
   }
}
