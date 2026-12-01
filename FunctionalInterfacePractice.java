import java.util.function.*;
import java.util.*;
public class FunctionalInterfacePractice {
    public static void main(String[] args) {
        Predicate<Integer> isEven = n-> n%2 == 0;
        System.out.println(isEven.test(5));
        System.out.println(isEven.test(10));

        Predicate<Double> eligible = percentage -> percentage >= 60;
        System.out.println(eligible.test(70d));
     
        // Merge 2 condition
         Predicate<Integer> p1 = n-> n%2 == 0;
         Predicate<Integer> p2 = n-> n > 10;
        Predicate<Integer> result = p1.and(p2);
        System.out.println(result.test(12));

        //reverse condition p1.negate()
      Predicate<Integer> isOdd = isEven.negate();
      System.out.println(isOdd.test(25));

        // stream () -> filter(condition)-> forEach(System.out::println)
        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30);
        Predicate<Integer> isEven2 = n -> n % 2 == 0;
        numbers.stream().filter(isEven).forEach(System.out::println); // type 2 of method reference i.e object::methodName


        //=================================================================
        //Function Interface -> methods : apply(), andThen() -> current execution first, compose() - > supplied function execution first , identity()
        Function<Integer, Integer> square = n -> n*n;
           System.out.println(square.apply(4));
        Function<Integer, Integer> multiply = n -> n*2;
        Function<Integer,Integer> add = n-> n+5;
        Function<Integer, Integer >  result2 = square.andThen(multiply).andThen(add);
        System.out.println(result2.apply(4));

         //compose 
        Function<Integer, Integer >  result3 = square.compose(multiply);
        System.out.println(result3.apply(4));

        //==================================================================
        //Consumer Interface -> methods : accept(), andThen()-> execute another consumer after the current consumer
        Consumer<Student> display = s -> {
            System.out.println("Name : " + s.name);
            System.out.println("Age : " + s.age);
            
        };

        Student s = new Student("Amit ", 25);
        display.accept(s);

        Consumer<String> c1 = name -> System.out.println("Hello " + name);
        Consumer<String> c2 = name -> System.out.println("Welcome to java " + name);
        c1.andThen(c2).accept("Amit");
    // or
    
        Consumer<String> c3 =  c1.andThen(c2);
        c3.accept("Amit");

        //==============================================
        //SUPPLIER Interface -> methods : get() -> return value
        //random number
        Supplier<Integer> random  = () -> new Random().nextInt(100);
        System.out.println(random.get());

        //current 
        Supplier<Date> currentDate =  () -> new Date();
        System.out.println(currentDate.get());
       

        // ==========================================================
        // Methoda Reference  :: ClassName::methodName(if method is static) or object::methodName(if method is non-static)

        // 4 types of method reference

        // 1> Static method reference
        // convert string to integer
        Function<String, Integer> convert = Integer :: parseInt; // or Function<String, Integer> convert = s-> Integer.parseInt(s);
        System.out.println(convert.apply("100"));


        //3







        //4






        //sort Strings
        List<String> name = Arrays.asList("Rahul", "Amit", "Priya", "Vikas");
        name.sort(String::compareToIgnoreCase);
         // or name.sort((s1, s2) -> s1.compareToIgnoreCase(s2));
         


        







    }

     
    static class Student{
        String name;
         int age;

         Student(String name, int age){
            this.name = name;
            this.age = age;
         }
    }
}
