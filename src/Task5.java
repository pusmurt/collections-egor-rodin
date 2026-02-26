//Дан список целых чисел, в котором числа повторяются разное количество раз.
// Найди три числа, которые встречаются чаще всего, и выведи их в порядке убывания частоты.
// Если частота одинакова — порядок между ними не важен.
// Пример: [1, 2, 2, 3, 3, 3, 4, 4, 4, 4] → 4 (4 раза), 3 (3 раза), 2 (2 раза)

import java.util.*;

public class Task5 {
    static void main() {
        List<Integer> list1 = new ArrayList<>(List.of(1,3,4,2,1,7,5,4,2,1,1,3,4,3,2,1,2,3,3,3));
        System.out.println("Задача #5\n");
        topThreeNumbers(list1);
    }

    public static void topThreeNumbers (List<Integer> list) {
        List<Integer> unique = new ArrayList<>(new HashSet<>(list));
        unique.sort((a, b) -> Collections.frequency(list, b) - Collections.frequency(list, a));

        System.out.println("В коллекции:\n"
                + list
                + "\n\nЧаще всего встречаются числа:"
                );

        for (int i = 0; i < 3; i++) {
            int num = unique.get(i);
            System.out.println("Число "
                    + num
                    + " встречается "
                    + Collections.frequency(list, num)
                    + " раз"
            );
        }
    }
}
