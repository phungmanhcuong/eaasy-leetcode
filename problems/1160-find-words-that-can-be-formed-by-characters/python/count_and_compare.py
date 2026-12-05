class Solution:
    def countCharacters(self, words: List[str], chars: str) -> int:
        available = Counter(chars)
        # a word is good if nothing is left after removing the available letters from its needs
        return sum(len(word) for word in words if not Counter(word) - available)
