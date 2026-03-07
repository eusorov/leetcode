
import pytest

from main import Solution

@pytest.mark.parametrize(
    "s,expected",
    [
        ("abcabcbb", 3),
        ("bbbbb", 1),
        ("pwwkew", 3),
        ("", 0),
        ("a", 1),
    ],
)
def test_length_of_longest_substring(s: str, expected: int) -> None:
    sol = Solution()
    assert sol.lengthOfLongestSubstring(s) == expected