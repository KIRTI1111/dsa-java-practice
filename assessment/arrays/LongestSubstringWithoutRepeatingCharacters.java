package arrays;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        String s = "abcdefgg";
        int left = 0;
        int maxLength = 0;

        Set<Character> uniqueChars = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);

            while (uniqueChars.contains(currentChar)) {
                uniqueChars.remove(s.charAt(left));
                left++;
            }
            uniqueChars.add(currentChar);
            maxLength = Math.max(maxLength, uniqueChars.size());
        }
        System.out.println(maxLength);
    }
}
