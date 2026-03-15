package substring_search;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class Main {
    public static void main(String[] args) {
        KnuthMorrisPrattAlgorithm knuthMorrisPrattAlgorithm = new KnuthMorrisPrattAlgorithm();
        TestStringsCreator creator = new TestStringsCreator();
        creator.create();
        String subText = "PwL"; // это пример, тут может быть любая подстрока
        try (BufferedReader reader = new BufferedReader(new FileReader("test.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                long startTime = System.nanoTime(); // начало вычисления времени работы
                int index = knuthMorrisPrattAlgorithm.substringSearchAlgorithm(line, subText);
                long endTime = System.nanoTime(); // завершение вычисления времени работы
                System.out.println("Индекс вхождения подстроки: " + index + ", время работы алгоритма: " + (endTime - startTime) + ", количество итераций: " + knuthMorrisPrattAlgorithm.getIterations());
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
