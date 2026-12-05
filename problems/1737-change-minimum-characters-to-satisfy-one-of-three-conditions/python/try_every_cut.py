class Solution:
    def minCharacters(self, a: str, b: str) -> int:
        ca, cb = Counter(a), Counter(b)
        letters = "abcdefghijklmnopqrstuvwxyz"
        best = min(len(a) - ca[x] + len(b) - cb[x] for x in letters)  # both strings become one letter
        a_up_to = b_up_to = 0  # letters of a (and b) that are <= the cut
        for cut in letters[:-1]:  # a uses letters <= cut, b uses letters > cut (or the reverse)
            a_up_to += ca[cut]
            b_up_to += cb[cut]
            best = min(best,
                       (len(a) - a_up_to) + b_up_to,  # everything in a below everything in b
                       a_up_to + (len(b) - b_up_to))  # everything in b below everything in a
        return best
