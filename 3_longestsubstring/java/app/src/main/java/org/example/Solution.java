package org.example;

import java.util.Iterator;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.HashMap;

public class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLength = 0;
        Set<Character> map = new LinkedHashSet<Character>();

        for (char c : s.toCharArray()) {
            if (map.contains(c)) {
                Iterator<Character> it = map.iterator();
                while (it.hasNext() && it.next()!=c) {
                    it.remove();
                }
                it.remove();
            }

            map.add(c);
            maxLength = Math.max(maxLength, map.size());
        }

        return maxLength;
    }

    public int lengthOfLongestSubstring2(String s) {
        Map<Character, Integer> lastIndex = new HashMap<>();
        int maxLength = 0;
        int left = 0; // start of current window
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            Integer prev = lastIndex.get(c);
            if (prev != null && prev >= left) {
                // move left just past the previous occurrence
                left = prev + 1;
            }
            lastIndex.put(c, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}
