class Solution:
    def maxScore(self, s: str) -> int:
        ones = s.count("1")  # all ones start on the right
        zeros = best = 0
        for c in s[:-1]:  # the split is after this character; both parts non-empty
            if c == "0":
                zeros += 1
            else:
                ones -= 1
            best = max(best, zeros + ones)
        return best
