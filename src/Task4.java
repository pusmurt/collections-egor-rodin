//Пользователь вводит слово. Проверь, все ли символы в этом слове уникальны
// (то есть ни один символ не повторяется). Регистр не учитывай — 'A' и 'a' считай одинаковыми символами.
// Выведи результат и, если есть повторы, укажи какой символ встретился первым повторно.
//Пример: "programming" → первый повтор символа 'r'

import java.util.*;

public class Task4 {
    static void main() {
        System.out.println("Задача #4\n");

        String item1 = "Стул";
        System.out.println(checkUniqueCharacters(item1));

        String item2 = "Сстул";
        System.out.println(checkUniqueCharacters(item2));

        String item3 = "Table";
        System.out.println(checkUniqueCharacters(item3));

        String item4 = "TablEe";
        System.out.println(checkUniqueCharacters(item4));
    }

    static String checkUniqueCharacters (String string) {
     String lowerCase = string.toLowerCase();

     HashSet<Character> set1 = new HashSet<>();

     for (int i = 0; i < lowerCase.length(); i++) {
         char c = lowerCase.charAt(i);

         if (set1.contains(c)) {
             return "В слове '" + string + "' есть повторы, первым встретился символ " + c;
         }
         set1.add(c);
     }

     return "В слове '" + string + "' все символы уникальны";
    }
}
