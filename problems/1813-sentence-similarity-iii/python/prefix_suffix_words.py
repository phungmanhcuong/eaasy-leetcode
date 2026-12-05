class Solution:
    def areSentencesSimilar(self, sentence1: str, sentence2: str) -> bool:
        a, b = sentence1.split(), sentence2.split()
        if len(a) > len(b):
            a, b = b, a  # let a be the shorter one
        front = 0
        while front < len(a) and a[front] == b[front]:
            front += 1  # words matching at the start
        back = 0
        while back < len(a) - front and a[-1 - back] == b[-1 - back]:
            back += 1  # words matching at the end (not reusing the front matches)
        return front + back == len(a)  # the rest of b is the inserted part
