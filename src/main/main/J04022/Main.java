package J04022;

import java.util.Scanner;
import java.util.TreeSet;
import java.util.stream.Collectors;

class WordSet {
    private TreeSet<String> words = new TreeSet<>();

    private WordSet() {
    }

    public WordSet(String line) {
        for (String w : line.toLowerCase().trim().split("\\s+")) {
            if (!w.isEmpty()) {
                words.add(w);
            }
        }
    }

    public WordSet union(WordSet other) {
        WordSet result = new WordSet();
        result.words.addAll(words);
        result.words.addAll(other.words);
        return result;
    }

    public WordSet intersection(WordSet other) {
        WordSet result = new WordSet();
        for (String w : words) {
            if (other.words.contains(w)) {
                result.words.add(w);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return words.stream().collect(Collectors.joining(" "));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        WordSet s1 = new WordSet(in.nextLine());
        WordSet s2 = new WordSet(in.nextLine());
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}
