class Solution:
    def countPrefixSuffixPairs(self, words: List[str]) -> int:
        return sum(1 for i, a in enumerate(words) for b in words[i + 1:] if b.startswith(a) and b.endswith(a))
