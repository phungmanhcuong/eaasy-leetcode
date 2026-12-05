class Solution:
    def minFlipsMonoIncr(self, s: str) -> int:
        ones_left, zeros_right = 0, s.count("0")
        best = zeros_right  # split before the first character: everything becomes 1
        for c in s:
            if c == "1":
                ones_left += 1
            else:
                zeros_right -= 1
            best = min(best, ones_left + zeros_right)  # zeros up to here, ones after
        return best
