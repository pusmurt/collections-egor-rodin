//Даны два списка целых чисел.
//Найди элементы, которые присутствуют в обоих списках одновременно (пересечение множеств).
//Пример: [1, 2, 3, 4, 5] и [3, 4, 5, 6, 7] → [3, 4, 5]

import java.util.*;

public class Task3 {
    static void main() {
        List<Integer> list1 = new ArrayList<>(List.of(1,3,5,7,9,11,12));
        List<Integer> list2 = new ArrayList<>(List.of(1,9,12,13));
        Set<Integer> intersection = new HashSet<>(list1);

        intersection.retainAll(list2);
        System.out.println("Задача #3\n"
                +"\nПервая коллекция:\n"
                +list1
                +"\nВторая коллекция:\n"
                +list2
                +"\nОбщие элементы:\n"
                +intersection
        );
    }
}
