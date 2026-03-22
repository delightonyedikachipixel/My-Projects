public class ReverseAlphabets {
    public static void main(String[] args) {

        String input = "abc";
        String reversedOutput = "";

        for (int count = input.length() - 1; count >= 0; count--) {
            reversedOutput = reversedOutput + input.charAt(count);
        }

        System.out.println(reversedOutput);
    }
}
