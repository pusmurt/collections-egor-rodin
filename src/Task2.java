//Напишите метод, который добавляет по 1 000 000 элементов в ArrayList и LinkedList.
//Напишите еще один метод, который выбирает по индексу рандомные элементы 100 000 раз.
//Замерьте время, которое потрачено на это. Сравните результаты и предположите, почему они именно такие.
//Время и ответ в комментарии в конце метода.

import java.util.*;

public class Task2 {
    static void main() {
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new LinkedList<>();

        addElements(list1,10,1000000);
        addElements(list2,10,1000000);

        selectRandomElements(list1,100000);
        selectRandomElements(list2,100000);
    }

    public static <T> void addElements (List<T> list, T value, int count) {
        for (int i = 0; i < count; i++) {
            list.add(value);
        }
    }

    public static <T> void selectRandomElements (List<T> list, int count) {
        Random randomNumber = new Random();

        for (int i = 0; i < count; i++) {
            int randomIndex = randomNumber.nextInt(list.size());
            list.get(randomIndex);
        }
    }
    // Для Аррей листа метод отработал почти мгновенно (1-2 секунды), для Линкед листа метод отрабатывает примерно 20 секунд.
    // Так понимаю, это связано с тем, что у элементов Аррей листа есть индекс, у Линкед листа же нет такого свойства
    // Как индекс, есть только ссылки на предыдущий и следующий элементы, поэтому каждый раз при попытке найти
    // Элемент по индексу, компилятору пришлось его вычислять, тогда как у элементов Аррей листа уже есть индекс,
    // Остаётся только получить значение. Наглядный пример сложности O(1) vs O(n).
}
