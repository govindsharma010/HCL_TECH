import java.util.Arrays;
import java.util.List;

public class GenericClass {
    static class A{
        int a ;
        A(int a){
            this.a = a;

        }
        int result(){
            return a;
        }
    }
    static class B <T>{
        T a;
        B(T a){
            this.a =a ;
        }
        T  result(){
                return  a;
        }

    }
    public static void main(String[] args) {
      
        A a = new A(10);
        System.out.println(a.result());

        B<Integer> b = new B<>(20);
        System.out.println(b.result());

        B<String> b1 = new B<>("Hello");
        System.out.println(b1.result());

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);
        System.out.println("Numbers: " + numbers);
    }
}
