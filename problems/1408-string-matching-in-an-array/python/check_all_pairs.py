class Solution:
    def stringMatching(self, words: List[str]) -> List[str]:
        return [w for i, w in enumerate(words) if any(i != j and w in other for j, other in enumerate(words))]
