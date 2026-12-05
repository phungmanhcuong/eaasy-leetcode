class Solution:
    def makeEqual(self, words: List[str]) -> bool:
        count = Counter("".join(words))
        return all(c % len(words) == 0 for c in count.values())  # every letter shared out evenly
