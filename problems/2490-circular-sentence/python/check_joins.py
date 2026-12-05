class Solution:
    def isCircularSentence(self, sentence: str) -> bool:
        words = sentence.split()
        # each word's last letter must match the next word's first letter, wrapping around
        return all(a[-1] == b[0] for a, b in zip(words, words[1:] + words[:1]))
