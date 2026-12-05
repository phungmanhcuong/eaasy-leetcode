class Solution:
    def beautySum(self, s: str) -> int:
        total = 0
        for i in range(len(s)):
            count = Counter()
            for j in range(i, len(s)):  # the substring s[i..j], one letter longer each time
                count[s[j]] += 1
                total += max(count.values()) - min(count.values())
        return total
