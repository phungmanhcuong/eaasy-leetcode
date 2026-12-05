class Solution:
    def minimumLength(self, s: str) -> int:
        left, right = 0, len(s) - 1
        while left < right and s[left] == s[right]:
            c = s[left]
            while left <= right and s[left] == c:
                left += 1  # remove the whole run from the front
            while right >= left and s[right] == c:
                right -= 1  # and from the back
        return right - left + 1
