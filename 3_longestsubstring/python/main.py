from typing import Dict


class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        max_length: int = 0
        last_index: Dict[str, int] = {}
        left: int = 0

        for right, char in enumerate(s):
            if char in last_index and last_index[char] >= left:
                left = last_index[char] + 1
            last_index[char] = right
            max_length = max(max_length, right - left + 1)

        return max_length


