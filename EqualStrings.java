class EqualStrings {

    public static String checkStrings(String str1, String str2) {

        if (str1.compareToIgnoreCase(str2) == 0) {
            System.out.println("The strings are equal.");
        } else {
            System.out.println("The strings are not equal.");
        }
        return str1; // or return str2; depending on your requirement
    }
}