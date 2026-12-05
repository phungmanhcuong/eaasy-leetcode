class Solution:
    def findAndReplacePattern(self, words: List[str], pattern: str) -> List[str]:
        def matches(word: str) -> bool:
            to_word, to_pattern = {}, {}  # pattern letter -> word letter, and back
            for p, w in zip(pattern, word):
                if to_word.setdefault(p, w) != w or to_pattern.setdefault(w, p) != p:
                    return False  # one of the two directions disagrees
            return True

        return [w for w in words if matches(w)]
