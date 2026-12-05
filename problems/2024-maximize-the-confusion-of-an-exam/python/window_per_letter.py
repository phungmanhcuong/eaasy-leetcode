class Solution:
    def maxConsecutiveAnswers(self, answerKey: str, k: int) -> int:
        def longest(keep: str) -> int:
            """Longest window with at most k letters different from `keep`."""
            left = other = best = 0
            for right, c in enumerate(answerKey):
                other += c != keep
                while other > k:
                    other -= answerKey[left] != keep
                    left += 1
                best = max(best, right - left + 1)
            return best

        return max(longest("T"), longest("F"))
