package src.com.barclays;

import java.util.HashMap;
import java.util.Map;

public class LongestString2 {

    public static String longestSubstring(String str) {
//abcabcbb
        Map<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLength = 0;
        int startIndex = 0;

        for (int right = 0; right < str.length(); right++) {

            char ch = str.charAt(right);

            // Check if character already exists
            if (map.containsKey(ch) && map.get(ch) >= left) {
                left = map.get(ch) + 1;
                System.out.println(left);
            }

            // Store latest character index
            map.put(ch, right);

            // Calculate window length
            int currentLength = right - left + 1;

            if (currentLength > maxLength) {
                maxLength = currentLength;
                startIndex = left;
            }
        }

        return str.substring(startIndex, startIndex + maxLength);
    }

    public static void main(String[] args) {

        String str = "abcabcbb";

        String result = longestSubstring(str);

        System.out.println("Longest Substring: " + result);
        System.out.println("Length: " + result.length());
    }
}