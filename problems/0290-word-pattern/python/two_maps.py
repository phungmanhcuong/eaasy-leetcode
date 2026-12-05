class Solution:
    def wordPattern(self, pattern: str, s: str) -> bool:
        words = s.split()
        if len(words) != len(pattern):
            return False
        to_word = {}
        to_letter = {}
        for letter, word in zip(pattern, words):
            # setdefault records a new pair and returns the existing partner otherwise
            if to_word.setdefault(letter, word) != word or to_letter.setdefault(word, letter) != letter:
                return False
        return True
