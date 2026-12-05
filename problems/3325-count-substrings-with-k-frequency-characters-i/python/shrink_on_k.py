class Solution:
    def numberOfSubstrings(self, s: str, k: int) -> int:
        count = Counter()
        left = total = 0
        for c in s:
            count[c] += 1
            while count[c] >= k:  # only this letter can have reached k
                count[s[left]] -= 1
                left += 1
            total += left  # starts 0..left-1 all give a letter with k copies
        return total
