import java.util.*;

public class ListQ1 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(Arrays.asList("Ravi", "Ananya", "Zoya", "Virat", "Shanaya"));

        
        int  x = 5;
        System.out.println(x);
        System.out.println(names);
        //add
         names.add("Sara");
        System.out.println(names);
        //get
        System.out.println(names.get(4));

        //set
        names.set(5, "Mohini");
        System.out.println(names);

        //remove
        names.remove(0);
        System.out.println(names);

        //contains
        System.out.println(names.contains("ravi"));

        //size()
        System.out.println(names.size());
    }
}
