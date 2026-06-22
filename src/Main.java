import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Random random = new Random();

        int sumList = 0;

        for (int i = 0; i < 400; i++) {
            int number = random.nextInt(21);
            list.add(number);
            sumList += number;
        }

        System.out.println("List:");
        for (Integer num : list) {
            System.out.print(num + " ");
        }

        System.out.println("\nList суммасы = " + sumList);

        HashSet<Integer> set = new HashSet<>(list);

        System.out.println("HashSet:");
        for (Integer num : set) {
            System.out.print(num + " ");
        }

        int sumSet = 0;
        for (Integer num : set) {
            sumSet += num;
        }

        System.out.println("\nHashSet суммасы = " + sumSet);

    }
}