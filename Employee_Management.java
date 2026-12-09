import java.util.*;
import java.util.function.*;


public class Employee_Management {

    static class Employee{
        String name;
        int age;
        double salary;
        Employee(String name, int age, double salary){
           this.name = name;
           this.age = age;
           this.salary = salary;
        }

        void display(){
            System.out.println("Name : " + this.name +  " Age : " +  this.age + "Salary: " + this.salary);
        }
    }


    public static void main(String[] args) {
        List<Employee> empList = new ArrayList<>();
// 1
        empList.add(new Employee("Rohit", 20, 30000));
        empList.add(new Employee("Rishi", 22, 45000));
        empList.add(new Employee("Raunak", 25, 25000));
        empList.add(new Employee("Rahul", 26, 55000));
        empList.add(new Employee("ROCKY", 19, 15000));

//2 ============================================================================
        Predicate<Employee> filterEmp = e -> e.salary > 40000;
      System.out.println("Employees with salary greater than 40000 : ");
        empList.stream().filter(filterEmp).map(e -> e.name).forEach(System.out::println);

 //3=====================================================================
      //  Function<Employee, String> upperCase = e -> e.name.toUpperCase();
           System.out.println("Employee Names in Uppercase : ");
      //  empList.stream().map(upperCase).forEach(System.out::println);
                             // OR
        // if dont want to create a function then we can use lamda expression in map
      empList.stream().map(e -> e.name.toUpperCase()).forEach(System.out::println);

 // 4 display all employee details=======================================================
       // Consumer<Employee> displayDetails = e -> e.display();
       System.out.println("All Employee Details: ");
        empList.forEach(System.out::println);

   //5================================================================================= 
        Supplier<String> defaultName =  () -> "Unknown Employee";
 
        System.out.println("Default Name : " + defaultName.get());

  // 6===============================================================================

        System.out.println("All Employees: ");
     //   empList.stream().forEach(e -> System.out.println("Name : " + e.name + " Age : " + e.age + " Salary : " + e.salary));
       //or
       empList.stream().map(e -> e.name).forEach(System.out::println);
    }



    // questions : 1) why we need stram if same can be done using forEach() method of list
    // 2) how can i set default name of employee now using my defaultName supplier
}
