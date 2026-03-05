package org.example

class Solution {

    fun lengthOfLongestSubstring2(s: String): Int{
        var maxLength = 0;
        val lastIndex: MutableMap<Char, Int> = HashMap()

        var left = 0;
        val chars = s.toCharArray()
        for (right in 0..chars.size - 1) {
            val c = chars[right];
            val prev: Int? = lastIndex[c]
            if (prev != null && prev >= left) {
                // move left just past the previous occurrence
                left = prev + 1;
            }
            lastIndex[c] = right
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength
    }
}