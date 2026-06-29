
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class LiteracyComparison {

    public static void main(String[] args) {
        try {
            Files.lines(Paths.get("literacy.csv")).map(parts -> parts.split(",")).filter(parts -> parts.length >= 5)
                    .map(parts ->{
                        String countryName = parts[3];
                        int year = Integer.valueOf(parts[4]);
                        String sex = parts[2].split(" ")[1];
                        String literacy = parts[5];
                        return new Literacy(countryName, year, sex, literacy);
                    })
                    .sorted((p1, p2) -> {
                        return p1.getRate().compareTo(p2.getRate());
                    }).forEach(row -> System.out.println(row));

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}
