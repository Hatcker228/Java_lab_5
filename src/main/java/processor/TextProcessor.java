package processor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TextProcessor {

    /**
     * Вариант 8: Сортировка букв.
     * Удаляет все небуквенные символы (пробелы, знаки препинания),
     * затем сортирует оставшиеся буквы в алфавитном порядке.
     * Пример: "программист" → "агиммноррпст"
     */
    public static String sortLetters(String input) {
        // Оставляем только буквы
        List<Character> letters = new ArrayList<>();
        for (char ch : input.toCharArray()) {
            if (Character.isLetter(ch)) {
                letters.add(ch);
            }
        }

        // Сортируем буквы по алфавиту
        Collections.sort(letters);

        // Собираем результат
        StringBuilder result = new StringBuilder();
        for (char ch : letters) {
            result.append(ch);
        }

        return result.toString();
    }
}
