class Solution:
    def findAllConcatenatedWordsInADict(self, words: List[str]) -> List[str]:
        dictionary = set(words)

        def is_concatenated(w: str) -> bool:
            @cache
            def rest(start: int) -> bool:
                """Can w[start:] (start > 0) be split into dictionary words?"""
                if start == len(w):
                    return True
                return any(w[start:end] in dictionary and rest(end) for end in range(start + 1, len(w) + 1))

            # the first piece must be a proper prefix, so that the whole word is not used as its own piece
            return any(w[:end] in dictionary and rest(end) for end in range(1, len(w)))

        return [w for w in words if w and is_concatenated(w)]
