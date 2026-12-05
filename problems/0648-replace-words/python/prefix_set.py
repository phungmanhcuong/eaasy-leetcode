class Solution:
    def replaceWords(self, dictionary: List[str], sentence: str) -> str:
        roots = set(dictionary)
        longest = max(map(len, dictionary))

        def shorten(word: str) -> str:
            for length in range(1, min(longest, len(word)) + 1):  # shortest prefix first
                if word[:length] in roots:
                    return word[:length]
            return word

        return " ".join(shorten(w) for w in sentence.split(" "))
