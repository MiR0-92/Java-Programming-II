package application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;


public class Data {
    private HashMap<String, HashMap<Integer, Double>> map;

    public Data() {
        this.map = new HashMap<String,HashMap<Integer,Double>>();
    }

    public HashMap<String,HashMap<Integer,Double>>  readData() {
        
        try (BufferedReader reader = new BufferedReader(new FileReader("partiesdata.tsv"))) {
            String lines;

            String[] line1 = reader.readLine().split("\t");
            Integer[] years = new Integer[line1.length-1];

            for (int i = 1; i < line1.length; i++) {
                int year = Integer.valueOf(line1[i]);
                years[i-1] = year;
            }

            while ((lines = reader.readLine()) != null) {
                String[] parts = lines.split("\t");
                String partyName = parts[0];
                this.map.put(partyName, new HashMap<Integer,Double>());

                for (int i = 0; i < years.length; i++) {
                    if (parts[i+1].equals("-")){
                        continue;
                    }
                    Double rating = Double.parseDouble(parts[i+1]);
                  
                    this.map.get(partyName).putIfAbsent(years[i], rating);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


        return this.map;
    }

}
