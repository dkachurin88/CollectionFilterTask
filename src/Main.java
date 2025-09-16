public class Main {
    public static void main(String[] args) {
        String[] words = {"Hello", "World", "Java"};

        Filter<String> toUpperCaseFilter = new Filter<String>() {
            public String apply(String o) {
                return o.toUpperCase();
            }
        };

        String[] filteredWords = FilterUtils.filter(words, toUpperCaseFilter);

        for (String word : filteredWords) {
            System.out.println(word);
        }
    }
}