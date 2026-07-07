package application;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class Dictionary {
    private HashMap<String,String> dictionary;
    private ArrayList<String> words;

    public Dictionary(){
        this.dictionary = new HashMap<>();
        this.words = new ArrayList<>();
        this.add("voda", "water");
    }

    public void add(String word, String translation){
        
        if (!this.dictionary.containsKey(word)){
            this.words.add(word);
        }
        
        this.dictionary.put(word, translation);
    }

    public String get(String word){
        return this.dictionary.get(word);
    }

    public String getRandomWord(){

        Random random = new Random();

        return this.words.get(random.nextInt(this.words.size()));
    }
}
