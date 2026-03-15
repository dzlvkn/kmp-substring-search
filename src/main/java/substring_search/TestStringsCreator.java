package substring_search;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class TestStringsCreator {

    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final Random RANDOM = new Random();

    public void create() {
        int capacity = RANDOM.nextInt(50, 100);
        ArrayList<String> test = new ArrayList<>(capacity);
        for (int i = 0; i < capacity; i++) {
            test.add(generateString(RANDOM.nextInt(100, 10_000)));
        }
        try (BufferedWriter file = new BufferedWriter(new FileWriter("test.txt"))) {
            for (String st: test) {
                file.write(st);
                file.newLine();
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public String generateString(int length) {
        StringBuilder str = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            str.append(CHARS.charAt(RANDOM.nextInt(CHARS.length())));
        }
        return str.toString();
    }
}
