
import java.util.*;

public class WordFrequencyLabStarter {

    // Tokenizer function to split paragraph into words
    public static String[] tokenize(String paragraph) {
        return paragraph.toLowerCase().replaceAll("[^a-z ]", "").split("\s+");
    }

    // Function to count word frequencies
    public static void countWords(String[] words, HashMap<String, Integer> map) {
        // Implement word counting using put and getOrDefault
        for (String word: words){
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
    }

    // Function to print word frequencies
    public static void printFrequencies(HashMap<String, Integer> map) {
        // Print each word and its frequency
        System.out.println("Word Frequencies: ");
        for (Map.Entry<String, Integer> entry : map.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println("\n\n");
    }

    // Function to answer questions about the map
    public static void answerQuestions(HashMap<String, Integer> map) {
        // TODO: Use get, containsValue, remove, size, isEmpty, etc.

        System.out.println("Answers: ");

        // Does the paragraph contain the word "java"?
        if (map.get("java") != null){
            System.out.println("Contains java");
        }
        else{
            System.out.println("Does not contain java");
        }
        
        // Frequency of "java"
        System.out.printf("Java is present %d times\n", map.getOrDefault("java", 0));
        
        // Is there any word with frequency 3?
        if (map.containsValue(3)){
            System.out.println("The value 3 is present.");
        }
        else{
            System.out.println("The value 3 is not present.");
        }

        // Is there any word with frequency 5?
        if (map.containsValue(5)){
            System.out.println("The value 5 is present.");
        }
        else{
            System.out.println("The value 5 is not present.");
        }
        // Remove the word "performance"
        map.remove("performance");
        System.out.println("Preformance Removed");
        
        // Remove "java" only if its frequency is 3
        if (map.get("java") != null && map.get("java") == 3){
            map.remove("java");
            System.out.println("Java Removed");
        }
        
        // Number of unique words
        int count = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                count++;
            }
        }
        System.out.printf("Number of unique words: %d\n", count);

        // Is the map empty?
        if (map.isEmpty()) {
            System.out.println("The map is empty.");
        } else {
            System.out.println("The map is not empty.");
        }
        System.out.println("\n\n");
    }

    public static void main(String[] args) {
        String paragraph1 = "Java is a versatile language. Java is used in web development, mobile apps, and enterprise systems. Many developers love Java for its portability and performance.";
        String paragraph2 = "HashTables are powerful. They allow fast access to data. Java's HashMap is a popular implementation. Developers use HashTables to store and retrieve information efficiently.";

        HashMap<String, Integer> wordFreq = new HashMap<>();

        // Process paragraph 1
        String[] words1 = tokenize(paragraph1);
        countWords(words1, wordFreq);
        printFrequencies(wordFreq);
        answerQuestions(wordFreq);

        // Clear map and process paragraph 2
        wordFreq.clear();
        String[] words2 = tokenize(paragraph2);
        countWords(words2, wordFreq);
        printFrequencies(wordFreq);
        answerQuestions(wordFreq);
    }
}
