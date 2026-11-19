package J07024;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) throws IOException {
        WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");
        System.out.println(s1.difference(s2));
        System.out.println(s2.difference(s1));
    }
}

class WordSet {
    private TreeSet<String> words = new TreeSet<>();

    public WordSet(String fileName) throws IOException {
        try (Scanner sc = new Scanner(new File(fileName))) {
            while (sc.hasNext()) {
                words.add(sc.next().toLowerCase());
            }
        }
    }

    public TreeSet<String> getWords() {
        return words;
    }

    public String difference(WordSet other) {
        TreeSet<String> result = new TreeSet<>(words);
        result.removeAll(other.words);
        return String.join(" ", result);
    }
}
