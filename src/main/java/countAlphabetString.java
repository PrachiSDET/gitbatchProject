public class countAlphabetString {
    public static int countAlphabets(String str) {
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            if (Character.isLetter(str.charAt(i))) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String input = "Iam@#$good%^at^java";

        System.out.println("Alphabetic characters: " + countAlphabets(input));
    }
}

