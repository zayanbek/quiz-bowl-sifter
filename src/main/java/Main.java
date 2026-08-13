import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;

import dao.AccessQuestions;
import model.WordFrequencyCounter;

public class Main {

    public static void main(String[] args) throws SQLException, IOException {

        AccessQuestions obj = new AccessQuestions();

        // Get the questions once
        String[] questions = obj.select("isaac newton");

        WordFrequencyCounter wfc = new WordFrequencyCounter(questions);

        int numberOfTests = 437;
        long totalTime = 0;

        for (int i = 0; i < numberOfTests; i++) {

            long startTime = System.nanoTime();

            HashMap<String, Integer> uniqueWords = wfc.count();

            long endTime = System.nanoTime();

            totalTime += (endTime - startTime);
        }

        double totalMilliseconds = totalTime / 1_000_000.0;
        double averageMilliseconds = totalMilliseconds / numberOfTests;

        int totalWords = wfc.getTotalWordsProcessed();

        System.out.println("number questions processed: " + questions.length);
        System.out.println("number words processed: " + totalWords);
        System.out.println("number of tests: " + numberOfTests);

        System.out.println();

        System.out.println("total time: " + totalMilliseconds + " ms");
        System.out.println("average processing time: " + averageMilliseconds + " ms");
        System.out.println("average time per word: "
                + (averageMilliseconds / totalWords) + " ms/word");
    }

    public static void printHashMap(HashMap<String, Integer> uniqueWords) {
        uniqueWords
                .entrySet()
                .stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));

        return;
    }
}