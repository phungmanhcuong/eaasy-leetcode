class Solution:
    def generateString(self, str1: str, str2: str) -> str:
        n, m = len(str1), len(str2)
        word = ["a"] * (n + m - 1)
        fixed = [False] * (n + m - 1)  # set by a 'T' rule
        for i, rule in enumerate(str1):
            if rule == "T":
                for t, ch in enumerate(str2):
                    if fixed[i + t] and word[i + t] != ch:
                        return ""  # two 'T' rules disagree
                    word[i + t], fixed[i + t] = ch, True
        for i, rule in enumerate(str1):
            if rule == "F" and "".join(word[i:i + m]) == str2:
                j = i + m - 1
                while j >= i and fixed[j]:
                    j -= 1  # the last letter we are free to change
                if j < i:
                    return ""  # every letter is forced by a 'T' rule
                word[j] = "b"  # the smallest change, as far right as possible
        return "".join(word)
