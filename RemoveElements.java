import java.util.ArrayList;

public class RemoveElements {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        System.out.println("Original list: " + list);

        // Remove element at index 2
        list.remove(2);

        System.out.println("After removing: " + list);
    }
}