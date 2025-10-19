public class Main {

    public static void main(String[] args) {
        String[] names = {"Adi", "Budi", "Cahyo", "Diana", "Eva"};
        String longestNames = findLongestNames(names); // Sekarang return String
        System.out.println("The longest name(s): " + longestNames);
    }

    public static String findLongestNames(String[] array) {
        String maxName = array[0];
        String result = array[0];

        for (String name : array) {
            if (name.length() > maxName.length()) {
                maxName = name;
                result = name;
            } else if (name.length() == maxName.length()) {

                if (!result.contains(name)) {
                    result += ", " + name;
                }
            }
        }
        return result;
    }
}