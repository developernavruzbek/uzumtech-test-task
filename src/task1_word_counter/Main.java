package task1_word_counter;

public class Main {
    public static void main(String[] args) {
        String text = "hello world qwerty world";
        int n = 2;
        System.out.println(findWordsByCount(text, n));

    }
    public static String findWordsByCount(String text, int n) {
        String[] words = text.split("\\s+");
        for (int i = 0; i < words.length; i++) {
            String current = words[i];
            if (current.equals("")) continue;

            int count = 1;
            for (int j = i + 1; j < words.length; j++) {
                if (current.equals(words[j])) {
                    count++;
                    words[j] = "";
                }
            }
            if (count == n) {
                return current;
            }
        }
        return "Not found";
    }

}
