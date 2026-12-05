class Solution:
    def vowelStrings(self, words: List[str], queries: List[List[int]]) -> List[int]:
        good = (w[0] in "aeiou" and w[-1] in "aeiou" for w in words)
        prefix = list(accumulate(good, initial=0))  # prefix[i]: good words among the first i
        return [prefix[r + 1] - prefix[l] for l, r in queries]
