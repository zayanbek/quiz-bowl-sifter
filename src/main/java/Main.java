import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;

import dao.AccessQuestions;
import model.WordFrequencyCounter;

public class Main {

    public static void main(String[] args) throws SQLException, IOException {

        AccessQuestions obj = new AccessQuestions();

        String[] questions = obj.select("isaac newton");

        WordFrequencyCounter wfc = new WordFrequencyCounter(questions);

        HashMap<String, Integer> uniqueWords = wfc.count();

        System.out.println("number words processed: " + wfc.getTotalWordsProcessed() + "\n");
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