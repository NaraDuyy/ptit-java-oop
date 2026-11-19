package J07014;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}

class WordSet {
    private java.util.TreeSet<String> words = new java.util.TreeSet<>();

    public WordSet(String fileName) throws IOException {
        try (Scanner sc = new Scanner(new File(fileName))) {
            while (sc.hasNext()) {
                words.add(sc.next());
            }
        }
    }

    public java.util.TreeSet<String> getWords() {
        return words;
    }

    public String union(WordSet other) {
        java.util.TreeSet<String> result = new java.util.TreeSet<>(words);
        result.addAll(other.words);
        return String.join(" ", result);
    }

    public String intersection(WordSet other) {
        java.util.TreeSet<String> result = new java.util.TreeSet<>(words);
        result.retainAll(other.words);
        return String.join(" ", result);
    }
}
