package homework14;

import java.io.*;

/**
 * В задании приложен файл Ромео и Джульетта на английском, вычитать его в приложении.
 * Проанализировать и записать в другой файл самое длинное слово
 */
public class Main {
    public static void main(String[] args) {
        String inputPath = "src/homework14/R&J";
        String output = "src/homework14/ForrRecord";
        findAndWriteWord(inputPath, output);

    }

    public static void findAndWriteWord(String input, String output) {
        String longWord = "";

        try (BufferedReader reader = new BufferedReader(new FileReader(input));
             BufferedWriter writer = new BufferedWriter(new FileWriter(output))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] words = line.split("[^a-zA-Z]+");
                for (String word : words) {
                    if (word.length() > longWord.length()) {
                        longWord = word;
                    }
                }
            }
            if (!longWord.isEmpty()) {
                writer.write("Самое длинное слово в тексте: " + longWord + " (длина: " + longWord.length() + ")");
                System.out.println("Cамое длинное слово записано в файл: " + longWord);
            } else {
                writer.write("В исходном файле не найдено слов");
                System.out.println("Файл пуст или не содержит слов");
            }
        } catch (IOException e) {
            System.err.println("Произошла ошибка при работе с файлами: " + e.getMessage());
        }
    }
}
