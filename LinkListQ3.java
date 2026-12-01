
import java.util.*;

public class LinkListQ3 {
    public static void main(String[] args) {

        // Creating LinkedList with 5 integers
        LinkedList<Integer> list = new LinkedList<>(
            List.of(10, 20, 30, 40, 50)
        );

        System.out.println("Original List: " + list);

        // Adding elements
        list.addFirst(5);
        list.addLast(60);

        System.out.println("After adding: " + list);

        // Getting first and last elements
        System.out.println("First Element: " + list.getFirst());
        System.out.println("Last Element: " + list.getLast());

        // Removing elements
        list.removeFirst();
        list.removeLast();

        System.out.println("After removing: " + list);
    }
}
