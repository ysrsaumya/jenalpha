import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String word = "madam";

        // 1. Palindrome Check (Two-Pointer Approach)
        boolean isPalindrome = true;
        int left = 0, right = word.length() - 1;
        while (left < right) {
            if (word.charAt(left++) != word.charAt(right--)) {
                isPalindrome = false;
                break;
            }
        }
        System.out.println("Is '" + word + "' a palindrome? " + isPalindrome);

        // 2. Character Frequency Count (HashMap)
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : word.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        System.out.println("Character counts: " + freqMap);
    }
}
