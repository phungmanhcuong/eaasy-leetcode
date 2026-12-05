class Solution:
    def canBeTypedWords(self, text: str, brokenLetters: str) -> int:
        broken = set(brokenLetters)
        return sum(1 for word in text.split() if not broken & set(word))  # no broken letter in the word
