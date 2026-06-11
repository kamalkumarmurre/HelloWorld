
import java.util.*;
public class Main{
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
      Scanner sc = new Scanner(System.in);
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        System.out.println(fruits.size());
    }
}