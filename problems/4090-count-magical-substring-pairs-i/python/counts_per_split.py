class Solution:
    def countMagicalPairs(self, s: str) -> int:
        n, total = len(s), 0
        for j in range(n - 1):  # s1 ends at j, s2 starts at j + 1
            left = [0] * 27  # left substrings by number of different letters
            seen = set()
            for i in range(j, -1, -1):
                seen.add(s[i])
                left[len(seen)] += 1
            seen = set()
            for k in range(j + 1, n):
                seen.add(s[k])
                total += left[len(seen)]  # pairs with the same number of different letters
        return total
