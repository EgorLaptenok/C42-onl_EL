package tz;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;

public class Converter {

    public static void main(String[] args) {
        int chose;
        int number;
        boolean flagA = true;
        Scanner scanner = new Scanner(System.in);
        while (flagA) {
            System.out.println("Выберите способ: \nМассив: 1\nРекурсия: 2");
            chose = readInt(scanner);
            System.out.println("Введите десятичное число");
            number = readInt(scanner);
            String readF = "";
            if (chose == 1) {
                try (FileReader fr = new FileReader("src/tz/count")) {
                    int i;
                    while ((i = fr.read()) != -1) {
                        readF += (char) i;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                System.out.println();
                System.out.println("Способ перевода: Массив");
                try (FileWriter fw = new FileWriter("src/tz/count")) {
                    fw.write(readF + "\nРезультат: " + convertArr(number));
                    fw.flush();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (chose == 2) {
                try (FileReader fr = new FileReader("src/tz/count")) {
                    int i;
                    while ((i = fr.read()) != -1) {
                        readF += (char) i;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                System.out.println();
                System.out.println("Способ перевода: Рекурсия");
                String result = stepRecursion(number);
                System.out.println(result);
                try (FileWriter fw = new FileWriter("src/tz/count")) {
                    fw.write(readF + "\nРезультат: " + result);
                    fw.flush();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Некорректный выбор");
                continue;
            }

            boolean answered = false;
            while (!answered) {
                System.out.println("Хотите ввести другое десятичное число?\n1.да\n2.нет");
                int repeat = readInt(scanner);
                if (repeat == 1) {
                    answered = true;
                } else if (repeat == 2) {
                    answered = true;
                    flagA = false;
                } else {
                    System.out.println("Некорректный выбор");
                }
            }
        }
        System.out.println();
        System.out.println("Все результаты сохранены в файле: \"count\"");
        System.out.println("Работа программы завершена");
    }

    public static int readInt(Scanner scanner) {
        while (true) {
            String input = scanner.next();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введено не целое число. Повторите ввод:");
            }
        }
    }

    public static String convertArr(int number) {
        if (number % 2 != 0) {
            System.out.println("Введите число повторно: ");
        }
        int size = 0;
        int flag = number;
        while (flag > 0) {
            size++;
            flag /= 2;
        }
        int[] convertArr = new int[size];
        int numberAfDivision;
        for (int i = 0; i < size; i++) {
            numberAfDivision = number / 2;
            int remainder = number % 2;
            System.out.println(number + " / " + 2 + " = " + numberAfDivision + " остаток " + remainder);
            number = numberAfDivision;
            convertArr[i] = remainder;

        }
        String trueConvertArr = "";
        for (int i = convertArr.length - 1, y = 0; i >= 0; i--, y++) {
            trueConvertArr += convertArr[i];
        }
        System.out.println("Результат: " + trueConvertArr);

        return trueConvertArr;
    }

    public static String stepRecursion(int number){
        if(number == 0){
            return "";
        }
        int count = number / 2;
        int temp = number % 2;
        System.out.println(number + " / " + 2 + " = " + count + " остаток " + temp);
        return stepRecursion(count) + temp;
    }
}
