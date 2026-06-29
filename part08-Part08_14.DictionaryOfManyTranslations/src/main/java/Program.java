
public class Program {

    public static void main(String[] args) {
        DictionaryOfManyTranslations dictionary = new DictionaryOfManyTranslations();

        dictionary.add("voda", "water");
        dictionary.add("voda", "wasser");

        dictionary.add("kola", "car");
        dictionary.add("kola", "Vaggen");

        System.out.println(dictionary.translate("voda"));
        dictionary.remove("kola");
        System.out.println(dictionary.translate("kola"));
        

    }
}
