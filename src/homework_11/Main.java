package homework_11;

import java.util.Scanner;

/**
 * 1. Ввести 3 строки с консоли, найти самую короткую и самую длинную строки. Вывести
 * найденные строки и их длину.
 * 2. Ввести 3 строки с консоли. Упорядочить и вывести строки в порядке возрастания
 * значений их длины.
 * 3. Ввести 3 строки с консоли. Вывести на консоль те строки, длина которых меньше
 * средней, а также их длину.
 * 4. Ввести 3 строки с консоли. Найти слово, состоящее только из различных символов.
 * Если таких слов несколько, найти первое из них.
 * 5. Вывести на консоль новую строку, которой задублирована каждая буква из
 * начальной строки. Например, "Hello" -> "HHeelllloo"
 *
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Task 1:
        task1(scanner);
        //Task 2:
        task2(scanner);
        //Task 3:
        task3(scanner);
        //Task 4:
        task4(scanner);
        //Task 5:
        task5(scanner);

    }

    public static void task1(Scanner scanner) {
        System.out.println("_____Task1_____");
        System.out.println("Введите 3 строки: ");
        String str1 = scanner.nextLine();
        String str2 = scanner.nextLine();
        String str3 = scanner.nextLine();

        String shortStr = str1;
        String longStr = str1;

        if (str2.length() < shortStr.length()) shortStr = str2;
        if (str3.length() < shortStr.length()) shortStr = str3;
        if (str2.length() > longStr.length()) longStr = str2;
        if (str3.length() > longStr.length()) longStr = str3;

        System.out.println("Самая короткая: \"" + shortStr + "\" (длина: " + shortStr.length() + ")");
        System.out.println("Самая длинная: \"" + longStr + "\" (длина: " + longStr.length() + ")");
    }

    public static void task2(Scanner scanner) {
        System.out.println("_____Task2_____");
        System.out.println("Введите 3 строки: ");
        String str1 = scanner.nextLine();
        String str2 = scanner.nextLine();
        String str3 = scanner.nextLine();

        String temp;
        if (str1.length() > str2.length()) {
            temp = str1;
            str1 = str2;
            str2 = temp;
        }
        if (str2.length() > str3.length()) {
            temp = str2;
            str2 = str3;
            str3 = temp;
        }
        if (str1.length() > str2.length()) {
            temp = str1;
            str1 = str2;
            str2 = temp;
        }

        System.out.println("Строки по возрастанию длины:");
        System.out.println(str1 + " (" + str1.length() + ")");
        System.out.println(str2 + " (" + str2.length() + ")");
        System.out.println(str3 + " (" + str3.length() + ")");
    }

    public static void task3(Scanner scanner) {
        System.out.println("_____Task3_____");
        System.out.println("Введите 3 строки: ");
        String str1 = scanner.nextLine();
        String str2 = scanner.nextLine();
        String str3 = scanner.nextLine();

        double average = (str1.length() + str2.length() + str3.length()) / 3.0;
        System.out.println("Средняя длина: " + average);
        System.out.println("Строки короче средней:");

        if (str1.length() < average) System.out.println("\"" + str1 + "\" (" + str1.length() + ")");
        if (str2.length() < average) System.out.println("\"" + str2 + "\" (" + str2.length() + ")");
        if (str3.length() < average) System.out.println("\"" + str3 + "\" (" + str3.length() + ")");
    }

    public static void task4(Scanner scanner) {
        System.out.println("_____Task4_____");
        System.out.println("Введите 3 строки: ");
        String str1 = scanner.nextLine();
        String str2 = scanner.nextLine();
        String str3 = scanner.nextLine();

        String oneText = str1 + " " + str2 + " " + " " + str3;
        String[] words = oneText.split("\\s+");
        for (String word : words) {
            if (!word.isEmpty() && hasUniqueChars(word)) {
                System.out.println("Первое слово из уникальных символов: " + word);
                return;
            }
        }
        System.out.println("Такого слова не найдено.");
    }

    private static boolean hasUniqueChars(String word) {
        for (int i = 0; i < word.length(); i++) {
            for (int j = i + 1; j < word.length(); j++) {
                if (word.charAt(i) == word.charAt(j)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void task5(Scanner scanner) {
        System.out.println("_____Task4_____");
        System.out.println("Введите строку: ");
        String str = scanner.nextLine();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            result.append(ch).append(ch);
        }
        System.out.println("Результат: " + result);
    }
}
