class Solution:
    def topKFrequent(self, words: List[str], k: int) -> List[str]:
        count = Counter(words)
        # more frequent first (negated count), then alphabetical
        return sorted(count, key=lambda w: (-count[w], w))[:k]
