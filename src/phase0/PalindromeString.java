package phase0;

public class PalindromeString {

    public static boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length() - 1;          // ✅ length() not length

        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) {   // ✅ the comparison in the if block
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("madam")); // true
        System.out.println(isPalindrome("hello")); // false
        System.out.println(isPalindrome(""));      // true
        System.out.println(isPalindrome("a"));     // true
    }
}