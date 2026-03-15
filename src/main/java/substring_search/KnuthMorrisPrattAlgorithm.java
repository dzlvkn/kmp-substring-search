package substring_search;

public class KnuthMorrisPrattAlgorithm {

//    счётчик количества итераций
    private int iterations = 0;

    public int getIterations() {return iterations;}

//    метод для нахождения префикс функции подстроки
    public int[] prefixFunction(String text) {
        int[] prefix = new int[text.length()];
//        i начинается с 1, т.к. префикс 1-го элемента всегда 0
        for (int i = 1; i < prefix.length; i++) {
//            j - значение(длина) префикса предыдущего элемента
            int j = prefix[i - 1];
            while (j > 0 && text.charAt(j) != text.charAt(i)) { // если символы не совпали, то делается "откат"
                j = prefix[j - 1];
                iterations++;
            }
            if (text.charAt(i) == text.charAt(j)) { // при совпадении длина префикса увеличивается
                j += 1;
                iterations++;
            }
            prefix[i] = j;
        }
        return prefix;
    }


    public int substringSearchAlgorithm(String text, String subText) {
        iterations = 0;
        int[] prefix = prefixFunction(subText);
        int j = 0;  // j - с какого индекса подстроки мы начинаем
        for (int i = 0; i < text.length(); i++) { // i - индекс строки
//            если символы не совпадают и j != 0, то делаем шаг назад
            while (j > 0 && text.charAt(i) != subText.charAt(j)) {
                iterations++;
                j = prefix[j - 1];
            }
//            при совпадении, идём дальше по подстроке
            if (text.charAt(i) == subText.charAt(j)) {
                iterations++;
                j += 1;
            }
            if (j >= subText.length()) { // если j достигло длины подстроки, то алгоритм прекращает свою работу
                return i - j + 1; // индекс первого вхождения подстроки
            }
        }
        return -1; // если такой подстроки нет в строке
    }
}