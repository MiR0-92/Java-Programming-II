package dictionary;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

import java.util.HashMap;

public class SaveableDictionary {
    private HashMap<String, String> dictionary;
    private HashMap<String, String> reverseDictionary;
    private String file;


    public SaveableDictionary() {
        this.dictionary = new HashMap<>();
        this.reverseDictionary = new HashMap<>();
    }

    public void add(String words, String translation) {
        if (this.dictionary.containsKey(words) || this.reverseDictionary.containsKey(words)) {
            return;
        }
        this.dictionary.put(words, translation);
        this.reverseDictionary.put(translation, words);

    }

    public String translate(String word) {
        if (this.dictionary.containsKey(word)) {
            return this.dictionary.get(word);
        }

        if (this.reverseDictionary.containsKey(word)) {
            return this.reverseDictionary.get(word);
        }
        return null;
    }

    public void delete(String word) {


        if (this.dictionary.containsKey(word)) {
            String match = this.dictionary.get(word);
            this.reverseDictionary.remove(match);
            this.dictionary.remove(word);

        }

        if (this.reverseDictionary.containsKey(word)) {
            String match = this.reverseDictionary.get(word);
            this.dictionary.remove(match);
            this.reverseDictionary.remove(word);

        }

    }

    public SaveableDictionary(String file) {
        this.file = file;
        this.dictionary = new HashMap<>();
        this.reverseDictionary = new HashMap<>();

    }

    public boolean load() {

        try (BufferedReader reader = new BufferedReader(new FileReader(this.file))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                this.dictionary.put(parts[0], parts[1]);
                this.reverseDictionary.put(parts[1], parts[0]);

            }

            return true;

        } catch (Exception e) {
            System.out.println("Could not read from file.");
            e.printStackTrace();
        }

        return false;
    }

    public boolean save() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(this.file))) {
            for (String word: this.dictionary.keySet()){
                writer.write(word + ":" + this.dictionary.get(word));
                writer.newLine();
            }
        } catch (Exception e) {
            System.out.println("Could not save the file.");
            e.printStackTrace();
            return false;
        }

        return true;
    }
}
