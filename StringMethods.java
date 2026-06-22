public class StringMethods {
    public static void main(String[] args) {
        String s1 = "Hello";
        // 1. Length & Emptiness Checking
        /*
         * s1 = "";
         * System.out.println("s1.length() : " + s1.length());
         * System.out.println("s1.isEmpty() : " + s1.isEmpty());
         * System.out.println("s1.isBlank() :" + s1.isBlank());
         */

        // 2. Character Access
        /*
         * System.out.println("s1.charAt(0) :" + s1.charAt(0));
         * char[] carr = s1.toCharArray();
         * System.out.println(carr);
         */

        // 3. Comparision
        System.out.println("Hello.equals(\"Hello\") : " + s1.equals("Hello"));
        System.out.println("Hello.equalsIgnoreCase(\"hellO\") :" + s1.equalsIgnoreCase("hellO"));
        System.out.println(s1.compareTo("Hell"));
    }
}
