//Напишите метод, который на вход получает коллекцию объектов(List), а возвращает коллекцию уже без дубликатов.

import java.util.*;

public class Task1 {
     void main() {
        List<Object> list1 = new ArrayList<>(List.of(1,3,5,1,3,5,10,11,12,13,14,10));
         List<Object> list2 = new ArrayList<>(List.of("Кот","Заяц","Лиса","Волк","Кот","Корова","Свинья", "Заяц"));
        System.out.println("Задание #1\n\n"
                +"Коллекции до удаления дубликатов:\n"
                +list1
                +"\n"
                +list2
                +"\n\nКоллекции после удаления дубликатов:\n"
                +removeDuplicates(list1)
                +"\n"
                +removeDuplicates(list2)
        );
    }

    public static <T> List<T> removeDuplicates (List<T> list) {
         Set <T> set = new HashSet<>(list);
         return new ArrayList<>(set);
    }
}
