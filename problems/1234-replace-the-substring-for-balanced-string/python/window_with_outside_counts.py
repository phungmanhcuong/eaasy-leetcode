class Solution:
    def balancedString(self, s: str) -> int:
        n = len(s)
        quota = n // 4
        outside = Counter(s)  # occurrences of each letter outside the current window

        def fits() -> bool:
            return all(outside[c] <= quota for c in "QWER")

        if fits():
            return 0
        best = n
        left = 0
        for right, c in enumerate(s):
            outside[c] -= 1  # the window swallows s[right]
            while left <= right and fits():
                best = min(best, right - left + 1)
                outside[s[left]] += 1  # try a shorter window
                left += 1
        return best
